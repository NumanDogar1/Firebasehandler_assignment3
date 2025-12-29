package com.example.firebasehandlerassignment;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class FirestoreHandler {

    private final FirebaseFirestore db;
    private final CollectionReference booksRef;

    public FirestoreHandler() {
        db = FirebaseFirestore.getInstance();
        booksRef = db.collection("books");
    }

    public interface ResultCallback {
        void onResult(boolean ok, String msg);
    }

    public interface ListCallback {
        void onResult(List<Book> list, String error);
    }

    public void addBook(Book book, ResultCallback cb) {
        DocumentReference doc = booksRef.document();
        book.id = doc.getId();

        doc.set(book).addOnCompleteListener(t -> {
            if (t.isSuccessful()) {
                cb.onResult(true, "Book added");
            } else {
                cb.onResult(false, t.getException() != null
                        ? t.getException().getMessage()
                        : "Unknown error");
            }
        });
    }

    public void getBooksByUser(String uid, ListCallback cb) {
        booksRef.whereEqualTo("userId", uid)
                .get()
                .addOnCompleteListener(t -> {
                    if (!t.isSuccessful()) {
                        cb.onResult(null,
                                t.getException() != null
                                        ? t.getException().getMessage()
                                        : "Error fetching books");
                        return;
                    }

                    List<Book> list = new ArrayList<>();
                    for (QueryDocumentSnapshot snap : t.getResult()) {
                        list.add(snap.toObject(Book.class));
                    }
                    cb.onResult(list, null);
                });
    }
}
