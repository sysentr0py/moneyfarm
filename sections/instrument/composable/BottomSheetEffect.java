package com.moneyfarm.sections.instrument.composable;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomSheetEffect.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;", "", "GenericMessage", "GenericKeyMessage", "CancelMessage", "Hide", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect$CancelMessage;", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect$GenericKeyMessage;", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect$GenericMessage;", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect$Hide;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface BottomSheetEffect {

    /* compiled from: BottomSheetEffect.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\nJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\f\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect$GenericMessage;", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;", "title", "", "message", "buttonMessage", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getButtonMessage-JxLJQgU", "Ljava/lang/String;", "component1", "component2", "component3", "component3-JxLJQgU", "copy", "copy-yh0Awpo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect$GenericMessage;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GenericMessage implements BottomSheetEffect {
        public static final int $stable = 0;
        private final String buttonMessage;
        private final String message;
        private final String title;

        public /* synthetic */ GenericMessage(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3);
        }

        /* renamed from: copy-yh0Awpo$default, reason: not valid java name */
        public static /* synthetic */ GenericMessage m18957copyyh0Awpo$default(GenericMessage genericMessage, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = genericMessage.title;
            }
            if ((i & 2) != 0) {
                str2 = genericMessage.message;
            }
            if ((i & 4) != 0) {
                str3 = genericMessage.buttonMessage;
            }
            return genericMessage.m18959copyyh0Awpo(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component3-JxLJQgU, reason: not valid java name and from getter */
        public final String getButtonMessage() {
            return this.buttonMessage;
        }

        /* renamed from: copy-yh0Awpo, reason: not valid java name */
        public final GenericMessage m18959copyyh0Awpo(String title, String message, String buttonMessage) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(buttonMessage, "buttonMessage");
            return new GenericMessage(title, message, buttonMessage, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GenericMessage)) {
                return false;
            }
            GenericMessage genericMessage = (GenericMessage) other;
            return Intrinsics.areEqual(this.title, genericMessage.title) && Intrinsics.areEqual(this.message, genericMessage.message) && MfSSmithersKey.m12706equalsimpl0(this.buttonMessage, genericMessage.buttonMessage);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.buttonMessage);
        }

        public String toString() {
            return "GenericMessage(title=" + this.title + ", message=" + this.message + ", buttonMessage=" + MfSSmithersKey.m12708toStringimpl(this.buttonMessage) + ")";
        }

        private GenericMessage(String title, String message, String buttonMessage) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(buttonMessage, "buttonMessage");
            this.title = title;
            this.message = message;
            this.buttonMessage = buttonMessage;
        }

        public /* synthetic */ GenericMessage(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? MfSSmithersKey.INSTANCE.m13902getGenericCtaDismissJxLJQgU() : str3, null);
        }

        /* renamed from: getButtonMessage-JxLJQgU, reason: not valid java name */
        public final String m18960getButtonMessageJxLJQgU() {
            return this.buttonMessage;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: BottomSheetEffect.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect$GenericKeyMessage;", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "messageKey", "buttonMessageKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitleKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getMessageKey-JxLJQgU", "getButtonMessageKey-JxLJQgU", "component1", "component1-JxLJQgU", "component2", "component2-JxLJQgU", "component3", "component3-JxLJQgU", "copy", "copy-zPC9UQk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect$GenericKeyMessage;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GenericKeyMessage implements BottomSheetEffect {
        public static final int $stable = 0;
        private final String buttonMessageKey;
        private final String messageKey;
        private final String titleKey;

        public /* synthetic */ GenericKeyMessage(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3);
        }

        /* renamed from: copy-zPC9UQk$default, reason: not valid java name */
        public static /* synthetic */ GenericKeyMessage m18949copyzPC9UQk$default(GenericKeyMessage genericKeyMessage, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = genericKeyMessage.titleKey;
            }
            if ((i & 2) != 0) {
                str2 = genericKeyMessage.messageKey;
            }
            if ((i & 4) != 0) {
                str3 = genericKeyMessage.buttonMessageKey;
            }
            return genericKeyMessage.m18953copyzPC9UQk(str, str2, str3);
        }

        /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
        public final String getTitleKey() {
            return this.titleKey;
        }

        /* renamed from: component2-JxLJQgU, reason: not valid java name and from getter */
        public final String getMessageKey() {
            return this.messageKey;
        }

        /* renamed from: component3-JxLJQgU, reason: not valid java name and from getter */
        public final String getButtonMessageKey() {
            return this.buttonMessageKey;
        }

        /* renamed from: copy-zPC9UQk, reason: not valid java name */
        public final GenericKeyMessage m18953copyzPC9UQk(String titleKey, String messageKey, String buttonMessageKey) {
            Intrinsics.checkNotNullParameter(titleKey, "titleKey");
            Intrinsics.checkNotNullParameter(messageKey, "messageKey");
            Intrinsics.checkNotNullParameter(buttonMessageKey, "buttonMessageKey");
            return new GenericKeyMessage(titleKey, messageKey, buttonMessageKey, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GenericKeyMessage)) {
                return false;
            }
            GenericKeyMessage genericKeyMessage = (GenericKeyMessage) other;
            return MfSSmithersKey.m12706equalsimpl0(this.titleKey, genericKeyMessage.titleKey) && MfSSmithersKey.m12706equalsimpl0(this.messageKey, genericKeyMessage.messageKey) && MfSSmithersKey.m12706equalsimpl0(this.buttonMessageKey, genericKeyMessage.buttonMessageKey);
        }

        public int hashCode() {
            return (((MfSSmithersKey.m12707hashCodeimpl(this.titleKey) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.messageKey)) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.buttonMessageKey);
        }

        public String toString() {
            return "GenericKeyMessage(titleKey=" + MfSSmithersKey.m12708toStringimpl(this.titleKey) + ", messageKey=" + MfSSmithersKey.m12708toStringimpl(this.messageKey) + ", buttonMessageKey=" + MfSSmithersKey.m12708toStringimpl(this.buttonMessageKey) + ")";
        }

        private GenericKeyMessage(String titleKey, String messageKey, String buttonMessageKey) {
            Intrinsics.checkNotNullParameter(titleKey, "titleKey");
            Intrinsics.checkNotNullParameter(messageKey, "messageKey");
            Intrinsics.checkNotNullParameter(buttonMessageKey, "buttonMessageKey");
            this.titleKey = titleKey;
            this.messageKey = messageKey;
            this.buttonMessageKey = buttonMessageKey;
        }

        public /* synthetic */ GenericKeyMessage(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? MfSSmithersKey.INSTANCE.m13902getGenericCtaDismissJxLJQgU() : str3, null);
        }

        /* renamed from: getButtonMessageKey-JxLJQgU, reason: not valid java name */
        public final String m18954getButtonMessageKeyJxLJQgU() {
            return this.buttonMessageKey;
        }

        /* renamed from: getMessageKey-JxLJQgU, reason: not valid java name */
        public final String m18955getMessageKeyJxLJQgU() {
            return this.messageKey;
        }

        /* renamed from: getTitleKey-JxLJQgU, reason: not valid java name */
        public final String m18956getTitleKeyJxLJQgU() {
            return this.titleKey;
        }
    }

    /* compiled from: BottomSheetEffect.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect$CancelMessage;", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CancelMessage implements BottomSheetEffect {
        public static final int $stable = 0;
        public static final CancelMessage INSTANCE = new CancelMessage();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CancelMessage)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1104284689;
        }

        public String toString() {
            return "CancelMessage";
        }

        private CancelMessage() {
        }
    }

    /* compiled from: BottomSheetEffect.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect$Hide;", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Hide implements BottomSheetEffect {
        public static final int $stable = 0;
        public static final Hide INSTANCE = new Hide();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hide)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -680668352;
        }

        public String toString() {
            return "Hide";
        }

        private Hide() {
        }
    }
}
