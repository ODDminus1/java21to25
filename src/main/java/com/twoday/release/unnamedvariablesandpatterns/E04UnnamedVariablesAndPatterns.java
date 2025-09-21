void main() {
    try (var _ = new CloseableImpl()) {
        System.out.println("Bruker ikke CloseableImpl her.");
    }
}

class CloseableImpl implements Closeable {
    @Override
    public void close() {
        System.out.println("CloseableImpl is closed.");
    }
}