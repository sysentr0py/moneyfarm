package com.moneyfarm.ds.components.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationType.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0016\u0017\u0018\u0019\u001a\u001b\u001cBA\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u0082\u0001\u0006\u001d\u001e\u001f !\"¨\u0006#"}, d2 = {"Lcom/moneyfarm/ds/components/models/NotificationType;", "", "bgColorRes", "", "borderColorRes", "textColorRes", "iconColorRes", "linkStyle", "Lcom/moneyfarm/ds/components/models/LinkStyle;", "icon", "Lcom/moneyfarm/ds/components/models/NotificationType$Icon;", "<init>", "(IIIILcom/moneyfarm/ds/components/models/LinkStyle;Lcom/moneyfarm/ds/components/models/NotificationType$Icon;)V", "getBgColorRes", "()I", "getBorderColorRes", "getTextColorRes", "getIconColorRes", "getLinkStyle", "()Lcom/moneyfarm/ds/components/models/LinkStyle;", "getIcon", "()Lcom/moneyfarm/ds/components/models/NotificationType$Icon;", "Icon", "Error", "Info", "Loader", "Success", "Tip", HttpHeaders.WARNING, "Lcom/moneyfarm/ds/components/models/NotificationType$Error;", "Lcom/moneyfarm/ds/components/models/NotificationType$Info;", "Lcom/moneyfarm/ds/components/models/NotificationType$Loader;", "Lcom/moneyfarm/ds/components/models/NotificationType$Success;", "Lcom/moneyfarm/ds/components/models/NotificationType$Tip;", "Lcom/moneyfarm/ds/components/models/NotificationType$Warning;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class NotificationType {
    public static final int $stable = 8;
    private final int bgColorRes;
    private final int borderColorRes;
    private final Icon icon;
    private final int iconColorRes;
    private final LinkStyle linkStyle;
    private final int textColorRes;

    public /* synthetic */ NotificationType(int i, int i2, int i3, int i4, LinkStyle linkStyle, Icon icon, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, linkStyle, icon);
    }

    private NotificationType(int i, int i2, int i3, int i4, LinkStyle linkStyle, Icon icon) {
        this.bgColorRes = i;
        this.borderColorRes = i2;
        this.textColorRes = i3;
        this.iconColorRes = i4;
        this.linkStyle = linkStyle;
        this.icon = icon;
    }

    public final int getBgColorRes() {
        return this.bgColorRes;
    }

    public final int getBorderColorRes() {
        return this.borderColorRes;
    }

    public final int getTextColorRes() {
        return this.textColorRes;
    }

    public final int getIconColorRes() {
        return this.iconColorRes;
    }

    public final LinkStyle getLinkStyle() {
        return this.linkStyle;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    /* compiled from: NotificationType.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/components/models/NotificationType$Icon;", "", "Static", "Animated", "Lcom/moneyfarm/ds/components/models/NotificationType$Icon$Animated;", "Lcom/moneyfarm/ds/components/models/NotificationType$Icon$Static;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface Icon {

        /* compiled from: NotificationType.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ds/components/models/NotificationType$Icon$Static;", "Lcom/moneyfarm/ds/components/models/NotificationType$Icon;", "value", "Lcom/moneyfarm/ds/IconInterface;", "constructor-impl", "(Lcom/moneyfarm/ds/IconInterface;)Lcom/moneyfarm/ds/IconInterface;", "getValue", "()Lcom/moneyfarm/ds/IconInterface;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/ds/IconInterface;)I", "toString", "", "toString-impl", "(Lcom/moneyfarm/ds/IconInterface;)Ljava/lang/String;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes9.dex */
        public static final class Static implements Icon {
            private final IconInterface value;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ Static m11319boximpl(IconInterface iconInterface) {
                return new Static(iconInterface);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static IconInterface m11320constructorimpl(IconInterface value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return value;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m11321equalsimpl(IconInterface iconInterface, Object obj) {
                return (obj instanceof Static) && Intrinsics.areEqual(iconInterface, ((Static) obj).m11325unboximpl());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m11322equalsimpl0(IconInterface iconInterface, IconInterface iconInterface2) {
                return Intrinsics.areEqual(iconInterface, iconInterface2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m11323hashCodeimpl(IconInterface iconInterface) {
                return iconInterface.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m11324toStringimpl(IconInterface iconInterface) {
                return "Static(value=" + iconInterface + ")";
            }

            public boolean equals(Object obj) {
                return m11321equalsimpl(this.value, obj);
            }

            public int hashCode() {
                return m11323hashCodeimpl(this.value);
            }

            public String toString() {
                return m11324toStringimpl(this.value);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ IconInterface m11325unboximpl() {
                return this.value;
            }

            private /* synthetic */ Static(IconInterface iconInterface) {
                this.value = iconInterface;
            }

            public final IconInterface getValue() {
                return this.value;
            }
        }

        /* compiled from: NotificationType.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ds/components/models/NotificationType$Icon$Animated;", "Lcom/moneyfarm/ds/components/models/NotificationType$Icon;", "resource", "", "constructor-impl", "(I)I", "getResource", "()I", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes9.dex */
        public static final class Animated implements Icon {
            private final int resource;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ Animated m11312boximpl(int i) {
                return new Animated(i);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static int m11313constructorimpl(int i) {
                return i;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m11314equalsimpl(int i, Object obj) {
                return (obj instanceof Animated) && i == ((Animated) obj).m11318unboximpl();
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m11315equalsimpl0(int i, int i2) {
                return i == i2;
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m11316hashCodeimpl(int i) {
                return Integer.hashCode(i);
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m11317toStringimpl(int i) {
                return "Animated(resource=" + i + ")";
            }

            public boolean equals(Object obj) {
                return m11314equalsimpl(this.resource, obj);
            }

            public int hashCode() {
                return m11316hashCodeimpl(this.resource);
            }

            public String toString() {
                return m11317toStringimpl(this.resource);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ int m11318unboximpl() {
                return this.resource;
            }

            private /* synthetic */ Animated(int i) {
                this.resource = i;
            }

            public final int getResource() {
                return this.resource;
            }
        }
    }

    /* compiled from: NotificationType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/components/models/NotificationType$Error;", "Lcom/moneyfarm/ds/components/models/NotificationType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Error extends NotificationType {
        public static final Error INSTANCE = new Error();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -979252827;
        }

        public String toString() {
            return "Error";
        }

        private Error() {
            super(R.color.InterfaceFeedbackNegativeLightest, R.color.InterfaceFeedbackNegativeLight, R.color.InterfaceOnFeedbackLightest, R.color.InterfaceFeedbackNegativeStrong, LinkStyle.SmallOnFeedbackLightest, Icon.Static.m11319boximpl(Icon.Static.m11320constructorimpl(HugeIcons.INSTANCE.getIcon("alert-square"))), null);
        }
    }

    /* compiled from: NotificationType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/components/models/NotificationType$Info;", "Lcom/moneyfarm/ds/components/models/NotificationType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Info extends NotificationType {
        public static final Info INSTANCE = new Info();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Info)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1631094129;
        }

        public String toString() {
            return "Info";
        }

        private Info() {
            super(R.color.InterfaceFeedbackInfoLightest, R.color.InterfaceFeedbackInfoLight, R.color.InterfaceOnFeedbackLightest, R.color.InterfaceFeedbackInfoStrong, LinkStyle.SmallOnFeedbackLightest, Icon.Static.m11319boximpl(Icon.Static.m11320constructorimpl(HugeIcons.INSTANCE.getIcon("information-circle"))), null);
        }
    }

    /* compiled from: NotificationType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/components/models/NotificationType$Loader;", "Lcom/moneyfarm/ds/components/models/NotificationType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Loader extends NotificationType {
        public static final Loader INSTANCE = new Loader();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loader)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -94950378;
        }

        public String toString() {
            return "Loader";
        }

        private Loader() {
            super(R.color.InterfaceFeedbackInfoLightest, R.color.InterfaceFeedbackInfoLight, R.color.InterfaceOnFeedbackLightest, R.color.InterfaceFeedbackInfoStrong, LinkStyle.SmallOnFeedbackLightest, Icon.Animated.m11312boximpl(Icon.Animated.m11313constructorimpl(R.raw.ic_alert_loader)), null);
        }
    }

    /* compiled from: NotificationType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/components/models/NotificationType$Success;", "Lcom/moneyfarm/ds/components/models/NotificationType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Success extends NotificationType {
        public static final Success INSTANCE = new Success();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -852310944;
        }

        public String toString() {
            return "Success";
        }

        private Success() {
            super(R.color.InterfaceFeedbackPositiveLightest, R.color.InterfaceFeedbackPositiveLight, R.color.InterfaceOnFeedbackLightest, R.color.InterfaceFeedbackPositiveStrong, LinkStyle.SmallOnFeedbackLightest, Icon.Static.m11319boximpl(Icon.Static.m11320constructorimpl(HugeIcons.INSTANCE.getIcon("checkmark-circle-02"))), null);
        }
    }

    /* compiled from: NotificationType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/components/models/NotificationType$Tip;", "Lcom/moneyfarm/ds/components/models/NotificationType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Tip extends NotificationType {
        public static final Tip INSTANCE = new Tip();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tip)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2130836344;
        }

        public String toString() {
            return "Tip";
        }

        private Tip() {
            super(R.color.InterfaceFeedbackTipLightest, R.color.InterfaceFeedbackTipLight, R.color.InterfaceOnFeedbackLightest, R.color.InterfaceFeedbackTipStrong, LinkStyle.SmallOnFeedbackLightest, Icon.Static.m11319boximpl(Icon.Static.m11320constructorimpl(HugeIcons.INSTANCE.getIcon("idea"))), null);
        }
    }

    /* compiled from: NotificationType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/components/models/NotificationType$Warning;", "Lcom/moneyfarm/ds/components/models/NotificationType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Warning extends NotificationType {
        public static final Warning INSTANCE = new Warning();
        public static final int $stable = 8;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Warning)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2139304953;
        }

        public String toString() {
            return HttpHeaders.WARNING;
        }

        private Warning() {
            super(R.color.InterfaceFeedbackWarningLightest, R.color.InterfaceFeedbackWarningLight, R.color.InterfaceOnFeedbackLightest, R.color.InterfaceFeedbackWarningStrong, LinkStyle.SmallOnFeedbackLightest, Icon.Static.m11319boximpl(Icon.Static.m11320constructorimpl(HugeIcons.INSTANCE.getIcon("alert-02"))), null);
        }
    }
}
