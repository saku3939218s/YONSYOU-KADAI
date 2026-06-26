package com.example.yonsyou;

public class User {
    private String mail;
    private String name;



    public User(String name, String mail) {
        this.mail = mail;
        this.name = name;

    }

    // --- ゲッターメソッド（Assertでの検証に使用します） ---


    public String getMail() {
        return mail;
    }


    public String getName() {
        return name;
    }



}
