package tweb.progtweb_be.session;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import tweb.progtweb_be.dto.ChatMessagesDTO;
import tweb.progtweb_be.persistence.ChatMessages;
import tweb.progtweb_be.services.ChatMessagesService;


    @RestController
    @RequestMapping("/messages")
    public class ChatMessagesController {

        private final ChatMessagesService chatMessagesService;
        private SimpMessagingTemplate messagingTemplate;


        public ChatMessagesController(ChatMessagesService chatMessagesService, SimpMessagingTemplate messagingTemplate) {
            this.chatMessagesService = chatMessagesService;
            this.messagingTemplate = messagingTemplate;
        }


        @GetMapping("/{mittenteId}/{destinatarioId}")
        public ResponseEntity<List<ChatMessagesDTO>> getChatMessages(
                @PathVariable("mittenteId") String mittenteId,
                @PathVariable("destinatarioId") String destinatarioId,
                HttpSession session) {

            List<ChatMessages> entities = chatMessagesService.findChatMessages(mittenteId, destinatarioId);

            List<ChatMessagesDTO> dtos = entities.stream().map(m -> new ChatMessagesDTO(
                    m.getMittenteId(),
                    m.getDestinatarioId(),
                    m.getContent(),
                    m.getTimestamp()
            )).collect(Collectors.toList());

            return ResponseEntity.ok(dtos);
        }
}


