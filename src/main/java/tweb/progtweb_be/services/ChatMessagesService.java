package tweb.progtweb_be.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tweb.progtweb_be.persistence.Chat;
import tweb.progtweb_be.persistence.ChatMessagesRepository;
import tweb.progtweb_be.persistence.ChatMessages;
import tweb.progtweb_be.persistence.ChatRepository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@Service
public class ChatMessagesService {

    private final ChatMessagesRepository repository;
    private final ChatService chatService;
    private final ChatRepository chatRepository;

    @Autowired
    public ChatMessagesService(ChatMessagesRepository repository, ChatService chatService, ChatRepository chatRepository) {
        this.repository = repository;
        this.chatService = chatService;
        this.chatRepository = chatRepository;
    }


    public ChatMessages save(ChatMessages chatMessages) {
        String[] users = {chatMessages.getMittenteId(), chatMessages.getDestinatarioId()};
        Arrays.sort(users);
        String mittente = users[0];
        String destinatario = users[1];

        Optional<Chat> optionalChat = chatRepository.findByMittenteAndDestinatario(mittente, destinatario);

        Chat chat = optionalChat.orElseGet(() -> {
            Chat newChat = new Chat();
            newChat.setMittente(mittente);
            newChat.setDestinatario(destinatario);
            newChat.setChatMittDest(mittente + "_" + destinatario);
            return chatRepository.save(newChat);
        });

        chatMessages.setChat(chat);

        return repository.save(chatMessages);
    }




    public List<ChatMessages> findChatMessages(
            String mittenteId, String destinatarioId){
        var chatId = chatService.getChatId(mittenteId,
                destinatarioId,
                false);

        return chatId.map(repository::findByStringId).orElse(new ArrayList<>());
    }



}
