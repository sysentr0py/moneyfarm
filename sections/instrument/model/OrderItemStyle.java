package com.moneyfarm.sections.instrument.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: OrderItemStyle.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/OrderItemStyle;", "", "<init>", "()V", "Normal", "Bold", "Lcom/moneyfarm/sections/instrument/model/OrderItemStyle$Bold;", "Lcom/moneyfarm/sections/instrument/model/OrderItemStyle$Normal;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class OrderItemStyle {
    public static final int $stable = 0;

    public /* synthetic */ OrderItemStyle(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: OrderItemStyle.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/OrderItemStyle$Normal;", "Lcom/moneyfarm/sections/instrument/model/OrderItemStyle;", "allowHiding", "", "<init>", "(Z)V", "getAllowHiding", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Normal extends OrderItemStyle {
        public static final int $stable = 0;
        private final boolean allowHiding;

        public Normal() {
            this(false, 1, null);
        }

        public static /* synthetic */ Normal copy$default(Normal normal, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = normal.allowHiding;
            }
            return normal.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getAllowHiding() {
            return this.allowHiding;
        }

        public final Normal copy(boolean allowHiding) {
            return new Normal(allowHiding);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Normal) && this.allowHiding == ((Normal) other).allowHiding;
        }

        public int hashCode() {
            return Boolean.hashCode(this.allowHiding);
        }

        public String toString() {
            return "Normal(allowHiding=" + this.allowHiding + ")";
        }

        public Normal(boolean z) {
            super(null);
            this.allowHiding = z;
        }

        public /* synthetic */ Normal(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z);
        }

        public final boolean getAllowHiding() {
            return this.allowHiding;
        }
    }

    private OrderItemStyle() {
    }

    /* compiled from: OrderItemStyle.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/OrderItemStyle$Bold;", "Lcom/moneyfarm/sections/instrument/model/OrderItemStyle;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Bold extends OrderItemStyle {
        public static final int $stable = 0;
        public static final Bold INSTANCE = new Bold();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bold)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1809124562;
        }

        public String toString() {
            return "Bold";
        }

        private Bold() {
            super(null);
        }
    }
}
