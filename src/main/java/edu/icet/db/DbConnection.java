package edu.icet.db;

public class DbConnection {

    private static DbConnection instance;

    private DbConnection(){}

        public DbConnection getInstance(){
            return instance==null?instance=new DbConnection():instance;

    }
}
