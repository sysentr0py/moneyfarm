package com.moneyfarm.ds.composables.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SelectableComponentState.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/composables/models/SelectableComponentState;", "", "Checkbox", "RadioButton", "Lcom/moneyfarm/ds/composables/models/SelectableComponentState$Checkbox;", "Lcom/moneyfarm/ds/composables/models/SelectableComponentState$RadioButton;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface SelectableComponentState {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SelectableComponentState.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/ds/composables/models/SelectableComponentState$Checkbox;", "Lcom/moneyfarm/ds/composables/models/SelectableComponentState;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "Partial", "Filled", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Checkbox implements SelectableComponentState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Checkbox[] $VALUES;
        public static final Checkbox Empty = new Checkbox("Empty", 0);
        public static final Checkbox Partial = new Checkbox("Partial", 1);
        public static final Checkbox Filled = new Checkbox("Filled", 2);

        private static final /* synthetic */ Checkbox[] $values() {
            return new Checkbox[]{Empty, Partial, Filled};
        }

        public static EnumEntries<Checkbox> getEntries() {
            return $ENTRIES;
        }

        public static Checkbox valueOf(String str) {
            return (Checkbox) Enum.valueOf(Checkbox.class, str);
        }

        public static Checkbox[] values() {
            return (Checkbox[]) $VALUES.clone();
        }

        private Checkbox(String str, int i) {
        }

        static {
            Checkbox[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SelectableComponentState.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/ds/composables/models/SelectableComponentState$RadioButton;", "Lcom/moneyfarm/ds/composables/models/SelectableComponentState;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "Filled", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RadioButton implements SelectableComponentState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RadioButton[] $VALUES;
        public static final RadioButton Empty = new RadioButton("Empty", 0);
        public static final RadioButton Filled = new RadioButton("Filled", 1);

        private static final /* synthetic */ RadioButton[] $values() {
            return new RadioButton[]{Empty, Filled};
        }

        public static EnumEntries<RadioButton> getEntries() {
            return $ENTRIES;
        }

        public static RadioButton valueOf(String str) {
            return (RadioButton) Enum.valueOf(RadioButton.class, str);
        }

        public static RadioButton[] values() {
            return (RadioButton[]) $VALUES.clone();
        }

        private RadioButton(String str, int i) {
        }

        static {
            RadioButton[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
