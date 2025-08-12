package dev.himanshu.enums;

public enum GameLevel implements Level {
    EASY {
        @Override
        public String getLevelInfo() {
            return "Easy Level";
        }
    },
    MEDIUM {
        @Override
        public String getLevelInfo() {
            return "Medium Level";
        }
    },
    HARD {
        @Override
        public String getLevelInfo() {
            return "Hard Level";
        }
    }
}

interface Level {
    String getLevelInfo();
}

