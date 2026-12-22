package jp.kshoji.blehid.sample;

import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import jp.kshoji.blehid.KeyboardPeripheral;
import jp.kshoji.blehid.sample.R.color;
import jp.kshoji.blehid.sample.R.dimen;
import jp.kshoji.blehid.sample.R.drawable;
import jp.kshoji.blehid.sample.R.id;
import jp.kshoji.blehid.sample.R.layout;
import jp.kshoji.blehid.sample.R.string;

/**
 * Activity for BLE Keyboard peripheral
 *
 * @author K.Shoji
 */
public class KeyboardActivity extends AbstractBleActivity {

    private KeyboardPeripheral keyboard;
    private int latchedModifiers;
    private final List<ModifierButton> modifierButtons = new ArrayList<>();

    @Override
    protected void onCreate(final Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(layout.activity_keyboard);

        setTitle(getString(string.ble_keyboard));

        findViewById(id.sendButton).setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(final View view) {
                if (keyboard != null) {
                    keyboard.sendKeys(((TextView) findViewById(id.editText)).getText().toString());
                }
            }
        });

        buildWindowsKeyboard((LinearLayout) findViewById(id.keyboardRows));
    }

    @Override
    void setupBlePeripheralProvider() {
        keyboard = new KeyboardPeripheral(this);
        keyboard.setDeviceName(getString(string.ble_keyboard));
        keyboard.startAdvertising();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (keyboard != null) {
            keyboard.stopAdvertising();
        }
    }

    private void buildWindowsKeyboard(final LinearLayout container) {
        addRow(container,
                key("Esc", KeyboardPeripheral.KEY_ESC),
                key("F1", KeyboardPeripheral.KEY_F1),
                key("F2", KeyboardPeripheral.KEY_F2),
                key("F3", KeyboardPeripheral.KEY_F3),
                key("F4", KeyboardPeripheral.KEY_F4),
                key("F5", KeyboardPeripheral.KEY_F5),
                key("F6", KeyboardPeripheral.KEY_F6),
                key("F7", KeyboardPeripheral.KEY_F7),
                key("F8", KeyboardPeripheral.KEY_F8),
                key("F9", KeyboardPeripheral.KEY_F9),
                key("F10", KeyboardPeripheral.KEY_F10),
                key("F11", KeyboardPeripheral.KEY_F11),
                key("F12", KeyboardPeripheral.KEY_F12));

        addRow(container,
                character("`", "~"),
                character("1", "!"),
                character("2", "@"),
                character("3", "#"),
                character("4", "$"),
                character("5", "%"),
                character("6", "^"),
                character("7", "&"),
                character("8", "*"),
                character("9", "("),
                character("0", ")"),
                character("-", "_"),
                character("=", "+"),
                key("Bksp", KeyboardPeripheral.KEY_BACKSPACE, 1.6f));

        addRow(container,
                key("Tab", KeyboardPeripheral.KEY_TAB, 1.4f),
                letter("Q"), letter("W"), letter("E"), letter("R"), letter("T"),
                letter("Y"), letter("U"), letter("I"), letter("O"), letter("P"),
                character("[", "{"),
                character("]", "}"),
                character("\\", "|"));

        addRow(container,
                key("Caps", KeyboardPeripheral.KEY_CAPS_LOCK, 1.6f),
                letter("A"), letter("S"), letter("D"), letter("F"), letter("G"),
                letter("H"), letter("J"), letter("K"), letter("L"),
                character(";", ":"),
                character("'", "\""),
                key("Enter", KeyboardPeripheral.KEY_ENTER, 1.8f));

        addRow(container,
                modifier("Shift", KeyboardPeripheral.MODIFIER_KEY_SHIFT, 1.8f),
                letter("Z"), letter("X"), letter("C"), letter("V"), letter("B"),
                letter("N"), letter("M"),
                character(",", "<"),
                character(".", ">"),
                character("/", "?"),
                modifier("Shift", KeyboardPeripheral.MODIFIER_KEY_RIGHT_SHIFT, 1.8f));

        addRow(container,
                modifier("Ctrl", KeyboardPeripheral.MODIFIER_KEY_CTRL, 1.3f),
                modifier("Win", KeyboardPeripheral.MODIFIER_KEY_WIN, 1.3f),
                modifier("Alt", KeyboardPeripheral.MODIFIER_KEY_ALT, 1.3f),
                key("Space", KeyboardPeripheral.KEY_SPACE, 4.5f),
                modifier("Alt", KeyboardPeripheral.MODIFIER_KEY_RIGHT_ALT, 1.3f),
                key("Menu", KeyboardPeripheral.KEY_APPLICATION, 1.3f),
                modifier("Ctrl", KeyboardPeripheral.MODIFIER_KEY_RIGHT_CTRL, 1.3f));

        addRow(container,
                key("Ins", KeyboardPeripheral.KEY_INSERT),
                key("Hm", KeyboardPeripheral.KEY_HOME),
                key("PU", KeyboardPeripheral.KEY_PAGE_UP),
                key("Del", KeyboardPeripheral.KEY_DELETE),
                key("End", KeyboardPeripheral.KEY_END),
                key("PD", KeyboardPeripheral.KEY_PAGE_DOWN),
                key("←", KeyboardPeripheral.KEY_LEFT_ARROW),
                key("↑", KeyboardPeripheral.KEY_UP_ARROW),
                key("↓", KeyboardPeripheral.KEY_DOWN_ARROW),
                key("→", KeyboardPeripheral.KEY_RIGHT_ARROW));
    }

    private void addRow(final LinearLayout container, final KeySpec... keys) {
        final LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));
        final int gap = getResources().getDimensionPixelSize(dimen.keyboard_key_gap);
        row.setPadding(0, gap, 0, 0);

        for (final KeySpec spec : keys) {
            row.addView(createKeyButton(spec, gap));
        }
        container.addView(row);
    }

    private Button createKeyButton(final KeySpec spec, final int gap) {
        final Button button = new Button(this);
        final LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                0,
                getResources().getDimensionPixelSize(dimen.keyboard_key_height),
                spec.weight);
        params.setMargins(gap, 0, gap, 0);
        button.setLayoutParams(params);
        button.setAllCaps(false);
        button.setText(spec.label);
        button.setTextSize(TypedValue.COMPLEX_UNIT_PX, getResources().getDimension(dimen.keyboard_key_text));
        button.setTextColor(getResources().getColor(color.keyboard_key_text));
        button.setTypeface(Typeface.SANS_SERIF, spec.modifierKey ? Typeface.BOLD : Typeface.NORMAL);
        button.setGravity(Gravity.CENTER);
        button.setPadding(0, 0, 0, 0);
        button.setMinWidth(0);
        button.setMinimumWidth(0);
        button.setMinHeight(0);
        button.setMinimumHeight(0);
        button.setMaxLines(1);
        button.setSingleLine(true);
        button.setBackgroundResource(drawable.keyboard_key_background);
        if (spec.modifierKey) {
            button.setBackgroundColor(getResources().getColor(color.keyboard_key_mod));
            modifierButtons.add(new ModifierButton(button, spec.modifierMask));
        }

        button.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(final View view) {
                onKeyClicked(spec);
            }
        });
        return button;
    }

    private void onKeyClicked(final KeySpec spec) {
        if (keyboard == null) {
            return;
        }

        if (spec.modifierKey) {
            latchedModifiers ^= spec.modifierMask;
            refreshModifierButtons();
            keyboard.sendKeyDown((byte) latchedModifiers, (byte) 0);
            return;
        }

        int modifiers = latchedModifiers;
        if (spec.shifted) {
            modifiers |= KeyboardPeripheral.MODIFIER_KEY_SHIFT;
        }
        keyboard.sendKeyPress((byte) modifiers, spec.keyCode);

        // Shift is one-shot, like a physical keyboard tap. Ctrl/Win/Alt stay latched for shortcuts.
        latchedModifiers &= ~(KeyboardPeripheral.MODIFIER_KEY_SHIFT | KeyboardPeripheral.MODIFIER_KEY_RIGHT_SHIFT);
        refreshModifierButtons();
        if (latchedModifiers != 0) {
            keyboard.sendKeyDown((byte) latchedModifiers, (byte) 0);
        }
    }

    private void refreshModifierButtons() {
        for (final ModifierButton modifierButton : modifierButtons) {
            final boolean latched = (latchedModifiers & modifierButton.mask) != 0;
            modifierButton.button.setBackgroundColor(getResources().getColor(
                    latched ? color.keyboard_key_latched : color.keyboard_key_mod));
        }
    }

    private static KeySpec letter(final String letter) {
        return new KeySpec(letter, KeyboardPeripheral.keyCode(letter.toLowerCase()), false, false, 0, 1f);
    }

    private static KeySpec character(final String label, final String shiftedLabel) {
        return new KeySpec(label, KeyboardPeripheral.keyCode(label), false, false, 0, 1f, shiftedLabel);
    }

    private static KeySpec key(final String label, final int keyCode) {
        return key(label, keyCode, 1f);
    }

    private static KeySpec key(final String label, final int keyCode, final float weight) {
        return new KeySpec(label, (byte) keyCode, false, false, 0, weight);
    }

    private static KeySpec modifier(final String label, final int modifierMask, final float weight) {
        return new KeySpec(label, (byte) 0, true, false, modifierMask, weight);
    }

    private static final class KeySpec {
        final String label;
        final byte keyCode;
        final boolean modifierKey;
        final boolean shifted;
        final int modifierMask;
        final float weight;
        final String shiftedLabel;

        KeySpec(final String label, final byte keyCode, final boolean modifierKey, final boolean shifted,
                final int modifierMask, final float weight) {
            this(label, keyCode, modifierKey, shifted, modifierMask, weight, null);
        }

        KeySpec(final String label, final byte keyCode, final boolean modifierKey, final boolean shifted,
                final int modifierMask, final float weight, final String shiftedLabel) {
            this.label = label;
            this.keyCode = keyCode;
            this.modifierKey = modifierKey;
            this.shifted = shifted;
            this.modifierMask = modifierMask;
            this.weight = weight;
            this.shiftedLabel = shiftedLabel;
        }
    }

    private static final class ModifierButton {
        final Button button;
        final int mask;

        ModifierButton(final Button button, final int mask) {
            this.button = button;
            this.mask = mask;
        }
    }
}
