package main;

import config.DB;

public class Main {
    public static void main(String[] args) {
        DB db = new DB();
        db.connect();
    }
}