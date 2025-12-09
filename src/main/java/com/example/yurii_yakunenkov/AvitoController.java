package com.example.yurii_yakunenkov;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;


@RestController
@RequestMapping("/posts")
@CrossOrigin
public class AvitoController {

    private final List<Avito> messageList = new ArrayList<>();

    @PostMapping("")
    public ResponseEntity<Avito> createMessage(@RequestBody Avito message) {
        message.setId(messageList.size());
        message.setCreatedAt(LocalDateTime.from(LocalDateTime.now()));
        messageList.add(message);
        return ResponseEntity.ok(message);
    }

    @GetMapping("")
    public ResponseEntity getAllMessages() {
        List<Avito> reversed=new ArrayList<>(messageList);
        Collections.reverse(messageList);
        return ResponseEntity.ok(reversed);
    }

    @GetMapping("/{messageId}")
    public ResponseEntity<Avito> getMessageById(@PathVariable int messageId) {
        return ResponseEntity.ok(messageList.get(messageId));
    }

    @PutMapping("/{messageId}")
    public ResponseEntity<Avito> updateMessage(@PathVariable int messageId, @RequestBody Avito message) {
        message.setId(messageId);
        messageList.set(messageId, message);
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/{messageId}")
    public ResponseEntity<Void> deleteMessageById(@PathVariable int messageId) {
        messageList.remove(messageId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("")
    public ResponseEntity<Void> deleteAllMessages() {
        messageList.clear();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count")
    public ResponseEntity<Integer> countMessagesLength() {
        return ResponseEntity.ok(messageList.size());
    }

    @GetMapping("/author/{author}")
    public ResponseEntity<List<Avito>> getAllAuthorMessages(@PathVariable String author) {
        List<Avito> authorMessages = new ArrayList<>();
        for (Avito message : messageList) {
            if (message.getAuthor().equals(author)) {
                authorMessages.add(message);
            }
        }
        return ResponseEntity.ok(authorMessages);
    }

    @GetMapping("/latest")
    public ResponseEntity<List<Avito>> getLastTwentyMessages() {
        int endIndex = 20;
        if (messageList.size() < 20) {
            endIndex = messageList.size();
        }
        List<Avito> messagesSortedByCreateTime = (List<Avito>) messageList.stream().sorted(Comparator.comparing(Avito::getCreatedAt));
        List<Avito> reversed=new ArrayList<>(messagesSortedByCreateTime);
        Collections.reverse(messagesSortedByCreateTime);
        return ResponseEntity.ok(reversed.subList(0, endIndex));
    }

    @GetMapping("/cheapest")
    public ResponseEntity<List<Avito>> getCheapest() {
        List<Avito> cheapest = (List<Avito>) messageList.stream().sorted(Comparator.comparing(Avito::getPrice));
        return ResponseEntity.ok(cheapest);
    }

    @GetMapping("/expensive")
    public ResponseEntity<List<Avito>> getExpensive() {
        List<Avito> expensiveMessages = (List<Avito>) messageList.stream().sorted(Comparator.comparing(Avito::getPrice));
        List<Avito> reversed=new ArrayList<>(expensiveMessages);
        Collections.reverse(expensiveMessages);
        return ResponseEntity.ok(reversed);
    }

    @GetMapping("/today")
    public ResponseEntity<List<Avito>> getTodayMessages() {
        LocalDateTime now = LocalDateTime.now();
        List<Avito> todayMessages = new ArrayList<>((Collection) messageList.stream().filter(message -> Duration.between(message.getCreatedAt(), now).toHours() < 24));
        return ResponseEntity.ok(todayMessages);
    }

    @GetMapping("/search/{word}")
    public ResponseEntity<List<Avito>> searchMessagesByWord(@PathVariable String word) {
        List<Avito> foundedMessages = new ArrayList<>();
        for (Avito message:messageList){
            if(message.getMessage().contains(word) || message.getTitle().contains(word)){
                foundedMessages.add(message);
            }
        }
        return ResponseEntity.ok(foundedMessages);
    }
}
