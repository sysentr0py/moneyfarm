package com.moneyfarm.ds.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.moneyfarm.ds.IconInterface;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Message.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001#B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/moneyfarm/ds/composables/MessageData;", "", "style", "Lcom/moneyfarm/ds/composables/MessageData$Style;", "title", "", "text", "icon", "Lcom/moneyfarm/ds/IconInterface;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/ds/composables/MessageData$Style;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Lkotlin/jvm/functions/Function0;)V", "getStyle", "()Lcom/moneyfarm/ds/composables/MessageData$Style;", "getTitle", "()Ljava/lang/String;", "getText", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Style", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class MessageData {
    public static final int $stable = 8;
    private final IconInterface icon;
    private final Function0<Unit> onClick;
    private final Style style;
    private final String text;
    private final String title;

    public static /* synthetic */ MessageData copy$default(MessageData messageData, Style style, String str, String str2, IconInterface iconInterface, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            style = messageData.style;
        }
        if ((i & 2) != 0) {
            str = messageData.title;
        }
        if ((i & 4) != 0) {
            str2 = messageData.text;
        }
        if ((i & 8) != 0) {
            iconInterface = messageData.icon;
        }
        if ((i & 16) != 0) {
            function0 = messageData.onClick;
        }
        Function0 function02 = function0;
        String str3 = str2;
        return messageData.copy(style, str, str3, iconInterface, function02);
    }

    /* renamed from: component1, reason: from getter */
    public final Style getStyle() {
        return this.style;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component4, reason: from getter */
    public final IconInterface getIcon() {
        return this.icon;
    }

    public final Function0<Unit> component5() {
        return this.onClick;
    }

    public final MessageData copy(Style style, String title, String text, IconInterface icon, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new MessageData(style, title, text, icon, onClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageData)) {
            return false;
        }
        MessageData messageData = (MessageData) other;
        return this.style == messageData.style && Intrinsics.areEqual(this.title, messageData.title) && Intrinsics.areEqual(this.text, messageData.text) && Intrinsics.areEqual(this.icon, messageData.icon) && Intrinsics.areEqual(this.onClick, messageData.onClick);
    }

    public int hashCode() {
        int hashCode = ((this.style.hashCode() * 31) + this.title.hashCode()) * 31;
        String str = this.text;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        IconInterface iconInterface = this.icon;
        return ((hashCode2 + (iconInterface != null ? iconInterface.hashCode() : 0)) * 31) + this.onClick.hashCode();
    }

    public String toString() {
        return "MessageData(style=" + this.style + ", title=" + this.title + ", text=" + this.text + ", icon=" + this.icon + ", onClick=" + this.onClick + ")";
    }

    public MessageData(Style style, String title, String str, IconInterface iconInterface, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.style = style;
        this.title = title;
        this.text = str;
        this.icon = iconInterface;
        this.onClick = onClick;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ MessageData(com.moneyfarm.ds.composables.MessageData.Style r2, java.lang.String r3, java.lang.String r4, com.moneyfarm.ds.IconInterface r5, kotlin.jvm.functions.Function0 r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L6
            com.moneyfarm.ds.composables.MessageData$Style r2 = com.moneyfarm.ds.composables.MessageData.Style.Default
        L6:
            r8 = r7 & 4
            r0 = 0
            if (r8 == 0) goto Lc
            r4 = r0
        Lc:
            r7 = r7 & 8
            if (r7 == 0) goto L16
            r7 = r0
            r5 = r3
            r8 = r6
            r3 = r1
            r6 = r4
            goto L1b
        L16:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
        L1b:
            r4 = r2
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.ds.composables.MessageData.<init>(com.moneyfarm.ds.composables.MessageData$Style, java.lang.String, java.lang.String, com.moneyfarm.ds.IconInterface, kotlin.jvm.functions.Function0, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final IconInterface getIcon() {
        return this.icon;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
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
    /* compiled from: Message.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ds/composables/MessageData$Style;", "", "<init>", "(Ljava/lang/String;I)V", Profile.DEFAULT_PROFILE_NAME, "Read", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Style {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        public static final Style Default = new Style(Profile.DEFAULT_PROFILE_NAME, 0);
        public static final Style Read = new Style("Read", 1);

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{Default, Read};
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
}
