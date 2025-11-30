package com.moneyfarm.ds.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EmptyState.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u001a2\u00020\u0001:\u0005\u0016\u0017\u0018\u0019\u001aB5\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u0082\u0001\u0002\u001b\u001c¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/composables/EmptyStateData;", "", "style", "Lcom/moneyfarm/ds/composables/EmptyStateData$Style;", "title", "", "text", "icon", "Lcom/moneyfarm/ds/IconInterface;", "cta", "Lcom/moneyfarm/ds/composables/EmptyStateData$Cta;", "<init>", "(Lcom/moneyfarm/ds/composables/EmptyStateData$Style;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Lcom/moneyfarm/ds/composables/EmptyStateData$Cta;)V", "getStyle", "()Lcom/moneyfarm/ds/composables/EmptyStateData$Style;", "getTitle", "()Ljava/lang/String;", "getText", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getCta", "()Lcom/moneyfarm/ds/composables/EmptyStateData$Cta;", "Style", "Cta", "Error", "Generic", "Companion", "Lcom/moneyfarm/ds/composables/EmptyStateData$Error;", "Lcom/moneyfarm/ds/composables/EmptyStateData$Generic;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class EmptyStateData {
    private final Cta cta;
    private final IconInterface icon;
    private final Style style;
    private final String text;
    private final String title;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ EmptyStateData(Style style, String str, String str2, IconInterface iconInterface, Cta cta, DefaultConstructorMarker defaultConstructorMarker) {
        this(style, str, str2, iconInterface, cta);
    }

    private EmptyStateData(Style style, String str, String str2, IconInterface iconInterface, Cta cta) {
        this.style = style;
        this.title = str;
        this.text = str2;
        this.icon = iconInterface;
        this.cta = cta;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final IconInterface getIcon() {
        return this.icon;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: EmptyState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ds/composables/EmptyStateData$Style;", "", "<init>", "(Ljava/lang/String;I)V", Profile.DEFAULT_PROFILE_NAME, "Small", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Style {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        public static final Style Default = new Style(Profile.DEFAULT_PROFILE_NAME, 0);
        public static final Style Small = new Style("Small", 1);

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{Default, Small};
        }

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        static {
            Style[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Style(String str, int i) {
        }
    }

    /* compiled from: EmptyState.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001bB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ds/composables/EmptyStateData$Cta;", "", "label", "", "style", "Lcom/moneyfarm/ds/composables/EmptyStateData$Cta$Style;", "callback", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/composables/EmptyStateData$Cta$Style;Lkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ds/composables/EmptyStateData$Cta$Style;", "getCallback", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Style", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Cta {
        public static final int $stable = 0;
        private final Function0<Unit> callback;
        private final String label;
        private final Style style;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Cta copy$default(Cta cta, String str, Style style, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cta.label;
            }
            if ((i & 2) != 0) {
                style = cta.style;
            }
            if ((i & 4) != 0) {
                function0 = cta.callback;
            }
            return cta.copy(str, style, function0);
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
            return this.callback;
        }

        public final Cta copy(String label, Style style, Function0<Unit> callback) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return new Cta(label, style, callback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cta)) {
                return false;
            }
            Cta cta = (Cta) other;
            return Intrinsics.areEqual(this.label, cta.label) && this.style == cta.style && Intrinsics.areEqual(this.callback, cta.callback);
        }

        public int hashCode() {
            return (((this.label.hashCode() * 31) + this.style.hashCode()) * 31) + this.callback.hashCode();
        }

        public String toString() {
            return "Cta(label=" + this.label + ", style=" + this.style + ", callback=" + this.callback + ")";
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: EmptyState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ds/composables/EmptyStateData$Cta$Style;", "", "<init>", "(Ljava/lang/String;I)V", "ButtonPrimary", HttpHeaders.LINK, "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Style {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Style[] $VALUES;
            public static final Style ButtonPrimary = new Style("ButtonPrimary", 0);
            public static final Style Link = new Style(HttpHeaders.LINK, 1);

            private static final /* synthetic */ Style[] $values() {
                return new Style[]{ButtonPrimary, Link};
            }

            public static EnumEntries<Style> getEntries() {
                return $ENTRIES;
            }

            public static Style valueOf(String str) {
                return (Style) Enum.valueOf(Style.class, str);
            }

            public static Style[] values() {
                return (Style[]) $VALUES.clone();
            }

            private Style(String str, int i) {
            }

            static {
                Style[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        public Cta(String label, Style style, Function0<Unit> callback) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.label = label;
            this.style = style;
            this.callback = callback;
        }

        public final Function0<Unit> getCallback() {
            return this.callback;
        }

        public final String getLabel() {
            return this.label;
        }

        public final Style getStyle() {
            return this.style;
        }
    }

    /* compiled from: EmptyState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ds/composables/EmptyStateData$Error;", "Lcom/moneyfarm/ds/composables/EmptyStateData;", "style", "Lcom/moneyfarm/ds/composables/EmptyStateData$Style;", "title", "", "text", "ctaLabel", "ctaCallback", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/ds/composables/EmptyStateData$Style;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Error extends EmptyStateData {
        public static final int $stable = 8;

        public /* synthetic */ Error(Style style, String str, String str2, String str3, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? Style.Default : style, str, str2, str3, function0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Style style, String title, String text, String ctaLabel, Function0<Unit> ctaCallback) {
            super(style, title, text, HugeIcons.INSTANCE.getIcon("alert-02"), new Cta(ctaLabel, Cta.Style.Link, ctaCallback), null);
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
            Intrinsics.checkNotNullParameter(ctaCallback, "ctaCallback");
        }
    }

    /* compiled from: EmptyState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ds/composables/EmptyStateData$Generic;", "Lcom/moneyfarm/ds/composables/EmptyStateData;", "style", "Lcom/moneyfarm/ds/composables/EmptyStateData$Style;", "title", "", "text", "icon", "Lcom/moneyfarm/ds/IconInterface;", "cta", "Lcom/moneyfarm/ds/composables/EmptyStateData$Cta;", "<init>", "(Lcom/moneyfarm/ds/composables/EmptyStateData$Style;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Lcom/moneyfarm/ds/composables/EmptyStateData$Cta;)V", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Generic extends EmptyStateData {
        public static final int $stable = 8;

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ Generic(com.moneyfarm.ds.composables.EmptyStateData.Style r2, java.lang.String r3, java.lang.String r4, com.moneyfarm.ds.IconInterface r5, com.moneyfarm.ds.composables.EmptyStateData.Cta r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            /*
                r1 = this;
                r8 = r7 & 1
                if (r8 == 0) goto L6
                com.moneyfarm.ds.composables.EmptyStateData$Style r2 = com.moneyfarm.ds.composables.EmptyStateData.Style.Default
            L6:
                r8 = r7 & 8
                r0 = 0
                if (r8 == 0) goto Lc
                r5 = r0
            Lc:
                r7 = r7 & 16
                if (r7 == 0) goto L17
                r8 = r0
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r3 = r1
                goto L1d
            L17:
                r8 = r6
                r7 = r5
                r5 = r3
                r6 = r4
                r3 = r1
                r4 = r2
            L1d:
                r3.<init>(r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.ds.composables.EmptyStateData.Generic.<init>(com.moneyfarm.ds.composables.EmptyStateData$Style, java.lang.String, java.lang.String, com.moneyfarm.ds.IconInterface, com.moneyfarm.ds.composables.EmptyStateData$Cta, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Generic(Style style, String title, String text, IconInterface iconInterface, Cta cta) {
            super(style, title, text, iconInterface, cta, null);
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
        }
    }

    /* compiled from: EmptyState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/ds/composables/EmptyStateData$Companion;", "", "<init>", "()V", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
