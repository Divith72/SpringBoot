package Firstpackage;

public abstract class User implements Login {
        private String username;
        private int password;

        public User(String username, int password) {
            this.username = username;
            this.password = password;
        }
        
        public boolean authenticate(String user_username , int user_password1){
            return username.equals(user_username) && password == user_password1;
        }

        abstract void showmenu();
}


