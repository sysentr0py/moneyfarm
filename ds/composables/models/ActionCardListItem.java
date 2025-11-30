package com.moneyfarm.ds.composables.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActionCardListItem.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001bB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ActionCardListItem;", "", "label", "", "style", "Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style;", "onInfoClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style;Lkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style;", "getOnInfoClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Style", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class ActionCardListItem {
    public static final int $stable = 8;
    private final String label;
    private final Function0<Unit> onInfoClick;
    private final Style style;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActionCardListItem copy$default(ActionCardListItem actionCardListItem, String str, Style style, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = actionCardListItem.label;
        }
        if ((i & 2) != 0) {
            style = actionCardListItem.style;
        }
        if ((i & 4) != 0) {
            function0 = actionCardListItem.onInfoClick;
        }
        return actionCardListItem.copy(str, style, function0);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final Style getStyle() {
        return this.style;
    }

    public final Function0<Unit> component3() {
        return this.onInfoClick;
    }

    public final ActionCardListItem copy(String label, Style style, Function0<Unit> onInfoClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(style, "style");
        return new ActionCardListItem(label, style, onInfoClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionCardListItem)) {
            return false;
        }
        ActionCardListItem actionCardListItem = (ActionCardListItem) other;
        return Intrinsics.areEqual(this.label, actionCardListItem.label) && Intrinsics.areEqual(this.style, actionCardListItem.style) && Intrinsics.areEqual(this.onInfoClick, actionCardListItem.onInfoClick);
    }

    public int hashCode() {
        int hashCode = ((this.label.hashCode() * 31) + this.style.hashCode()) * 31;
        Function0<Unit> function0 = this.onInfoClick;
        return hashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public String toString() {
        return "ActionCardListItem(label=" + this.label + ", style=" + this.style + ", onInfoClick=" + this.onInfoClick + ")";
    }

    public ActionCardListItem(String label, Style style, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(style, "style");
        this.label = label;
        this.style = style;
        this.onInfoClick = function0;
    }

    public /* synthetic */ ActionCardListItem(String str, Style style, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, style, (i & 4) != 0 ? null : function0);
    }

    public final String getLabel() {
        return this.label;
    }

    public final Function0<Unit> getOnInfoClick() {
        return this.onInfoClick;
    }

    public final Style getStyle() {
        return this.style;
    }

    /* compiled from: ActionCardListItem.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style;", "", "Check", "Bullet", "Number", "Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style$Bullet;", "Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style$Check;", "Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style$Number;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface Style {

        /* compiled from: ActionCardListItem.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style$Check;", "Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Check implements Style {
            public static final int $stable = 0;
            public static final Check INSTANCE = new Check();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Check)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1784523222;
            }

            public String toString() {
                return "Check";
            }

            private Check() {
            }
        }

        /* compiled from: ActionCardListItem.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style$Bullet;", "Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Bullet implements Style {
            public static final int $stable = 0;
            public static final Bullet INSTANCE = new Bullet();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Bullet)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -530761228;
            }

            public String toString() {
                return "Bullet";
            }

            private Bullet() {
            }
        }

        /* compiled from: ActionCardListItem.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style$Number;", "Lcom/moneyfarm/ds/composables/models/ActionCardListItem$Style;", "number", "", "<init>", "(I)V", "getNumber", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Number implements Style {
            public static final int $stable = 0;
            private final int number;

            public static /* synthetic */ Number copy$default(Number number, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = number.number;
                }
                return number.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getNumber() {
                return this.number;
            }

            public final Number copy(int number) {
                return new Number(number);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Number) && this.number == ((Number) other).number;
            }

            public int hashCode() {
                return Integer.hashCode(this.number);
            }

            public String toString() {
                return "Number(number=" + this.number + ")";
            }

            public Number(int i) {
                this.number = i;
            }

            public final int getNumber() {
                return this.number;
            }
        }
    }
}
