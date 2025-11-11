package tweb.progtweb_be.services;

import org.springframework.stereotype.Service;
import tweb.progtweb_be.dto.UsersDTOStatus;
import tweb.progtweb_be.persistence.Chat;
import tweb.progtweb_be.persistence.ChatRepository;
import tweb.progtweb_be.persistence.Users;
import tweb.progtweb_be.persistence.UsersRepository;


import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ChatService {

    private final ChatRepository chatRepository;
    private final UsersRepository usersRepository;


    public ChatService(ChatRepository chatRepository, UsersRepository usersRepository) {

        this.chatRepository = chatRepository;
        this.usersRepository = usersRepository;
    }

    public Optional<String> getChatId(
            String mittente,
            String destinatario,
            boolean createNewRoomIfNotExist) {

        return chatRepository.findByMittenteAndDestinatario(mittente, destinatario)
                .map(Chat::getChatMittDest) // i due punti servono per non trattare get come metodo statico
                .or(()->{
                    if (createNewRoomIfNotExist){
                        var chatMittDest = createChatIdfromMittDest(mittente, destinatario);
                        return Optional.of(chatMittDest);
                    }
                    return Optional.empty();
                });

    }

   public String createChatIdfromMittDest(String mittente, String destinatario) {
        if (mittente == null || destinatario == null) {
            throw new IllegalArgumentException("Mittente o destinatario è null");
        }

        String[] utenti = {mittente, destinatario};
        Arrays.sort(utenti);

        String mittDest = utenti[0] + "_" + utenti[1];

        if (!chatRepository.existsByMittDest(mittDest)) {
            Chat newChat = new Chat();
            newChat.setChatMittDest(mittDest);
            newChat.setMittente(utenti[0]);
            newChat.setDestinatario(utenti[1]);
            chatRepository.save(newChat);
        }

        return mittDest;
    }



    public List<UsersDTOStatus> findConnectedUsers() {
        LocalDateTime agg = LocalDateTime.now().minusSeconds(30);

        List<Users> onlineUsers = usersRepository.findByLastSeenAfter(agg);
        return onlineUsers.stream()
                .map(users -> new UsersDTOStatus(users.getName(),
                        users.getLastSeen()))
                .collect(Collectors.toList());
    }

}
