package tweb.progtweb_be.persistence;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "chatmessages")
public class ChatMessages {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int mexid;

        @Column(name = "StringId")
        private String stringId;

        @Column(name = "mittenteId")
        private String mittenteId;

        @Column(name = "destinatarioId")
        private String destinatarioId;

        @Column(name = "content")
        private String content;

        @Column(name = "timestamp")
        private Date timestamp;

        @ManyToOne
        @JoinColumn(name = "chat_id")
        private Chat chat;



        public ChatMessages(){};

        public ChatMessages(int mexid, String mittenteId, String destinatarioId, String content, Date timestamp) {
            this.mexid = mexid;
            this.mittenteId = mittenteId;
            this.destinatarioId = destinatarioId;
            this.content = content;
            this.timestamp = timestamp;
        }


        public int getChatMexId() {

            return mexid;
        }
        public void setChatMexId(String chatId) {
            this.stringId = chatId;
        }

        public String getMittenteId() {
            return mittenteId;
        }

        public void setMittenteId(String mittenteId) {
            this.mittenteId = mittenteId;
        }

        public String getDestinatarioId() {
            return destinatarioId;
        }

        public void setDestinatarioId(String destinatarioId) {
            this.destinatarioId = destinatarioId;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public Date getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(Date timestamp) {
            this.timestamp = timestamp;
        }

        public Chat getChat() {
            return chat;
        }

        public void setChat(Chat chat) {
            this.chat = chat;
        }


}

