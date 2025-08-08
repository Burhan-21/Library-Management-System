public record User(int userId, String name) {
    @Override
    public String toString() {
        return "User[%d] %s".formatted(userId, name);
    }
}
