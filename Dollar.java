public class Dollar {
    private boolean used = false;

    public boolean shredded() {
        return used;
    }

    public void shred() {
        used = true;
    }
}
