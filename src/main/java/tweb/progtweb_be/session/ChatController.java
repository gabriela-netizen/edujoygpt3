package tweb.progtweb_be.session;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import tweb.progtweb_be.dto.ChatMessagesDTO;
import tweb.progtweb_be.dto.UsersDTOStatus;
import tweb.progtweb_be.persistence.*;
import tweb.progtweb_be.services.ChatMessagesService;
import tweb.progtweb_be.services.ChatService;
import tweb.progtweb_be.services.UsersService;

import java.util.List;



@Controller
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;
    private final ChatMessagesService chatMessagesService;
    private final UsersService usersService;
    private final UsersRepository usersRepository;
    private final ChatService chatService;
    private final ChatMessagesRepository chatMessagesRepository;


    public ChatController(SimpMessagingTemplate messagingTemplate, ChatMessagesService chatMessagesService, UsersService usersService, UsersRepository usersRepository, ChatService chatService, ChatMessagesRepository chatMessagesRepository) {
        this.messagingTemplate = messagingTemplate;
        this.chatMessagesService = chatMessagesService;
        this.usersService = usersService;
        this.usersRepository = usersRepository;
        this.chatService = chatService;
        this.chatMessagesRepository = chatMessagesRepository;
    }


    @GetMapping("/chat/{mittenteId}/{destinatarioId}")
    @ResponseBody
    public ResponseEntity<List<ChatMessages>> findChatMessages(
            @PathVariable("mittenteId") String mittenteId,
            @PathVariable("destinatarioId") String destinatarioId){
        return ResponseEntity.ok(chatMessagesService.findChatMessages(mittenteId, destinatarioId));
    }

    @GetMapping("chat/onlineusers")
    @ResponseBody
    public ResponseEntity<List<UsersDTOStatus>> getOnlineUsers() {
        return ResponseEntity.ok(chatService.findConnectedUsers());
    }

    @PostMapping("chat/ping")
    @ResponseBody
    public ResponseEntity<UsersDTOStatus> pingUser(HttpSession session) {
        String username = (String) session.getAttribute("username");

        if (username == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(null);
        }


        UsersDTOStatus updatedUser = usersService.updateLastSeen(username);
        if (updatedUser == null) {
            System.out.println("Utente non trovato.");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        System.out.println("Ultimo accesso aggiornato per utente: " + username);
        return ResponseEntity.ok(updatedUser);
    }

    @MessageMapping("/chat")
    public void processMessage(@Payload ChatMessages chatMessages) {
        ChatMessages savedMsg = chatMessagesService.save(chatMessages);


        ChatMessagesDTO dto = new ChatMessagesDTO(
                savedMsg.getMittenteId(),
                savedMsg.getDestinatarioId(),
                savedMsg.getContent(),
                savedMsg.getTimestamp()
        );

        messagingTemplate.convertAndSend(
                "/user/" + dto.getDestinatarioId() + "/queue/messages",
                dto
        );

        }


    @MessageMapping("chat/user.addUser")
    @SendTo("user/topic")
    public Users addUser(@Payload Users user) {
        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            throw new IllegalArgumentException("Username is required");
        }

        usersService.saveUser(user);
        return user;
    }


    @MessageMapping("/chat/messages")
    public void sendPrivateMessage(ChatMessages message) {
        ChatMessagesDTO dto = new ChatMessagesDTO(
                message.getMittenteId(),
                message.getDestinatarioId(),
                message.getContent(),
                message.getTimestamp()
        );

        messagingTemplate.convertAndSend(
                "/user/" + dto.getDestinatarioId() + "/queue/messages",
                dto
        );
    }


}
