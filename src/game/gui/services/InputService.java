package game.gui.services;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;

@Singleton
public class InputService implements KeyListener {

    private final Set<Integer> heldKeys;

    public ArrayList<Consumer<Integer>> KeyTypedCallbacks;

    @Inject
    public InputService() {
        heldKeys = new HashSet<>();
        KeyTypedCallbacks = new ArrayList<>();
    }

    public Set<Integer> getHeldKeys() {
        return heldKeys;
    }

    public boolean isKeyPressed(int key) {
        return heldKeys.contains(key);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        int key = KeyEvent.getExtendedKeyCodeForChar(e.getKeyChar());
        for (Consumer<Integer> consumer : KeyTypedCallbacks)
            consumer.accept(key);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        heldKeys.remove(e.getKeyCode());
    }

    @Override
    public void keyPressed(KeyEvent e) {
        heldKeys.add(e.getKeyCode());
    }
}
