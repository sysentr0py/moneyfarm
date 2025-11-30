package com.moneyfarm.domain.entities.appointment;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.domain.entities.appointment.AppointmentCommons;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppointmentEntity.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002-.BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003J]\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, d2 = {"Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "", "id", "", "host", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity$Host;", "category", "Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Category;", "type", "Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Type;", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "slot", "reason", "actions", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity$Actions;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity$Host;Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Category;Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity$Actions;)V", "getId", "()Ljava/lang/String;", "getHost", "()Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity$Host;", "getCategory", "()Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Category;", "getType", "()Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Type;", "getPhoneNumber", "getSlot", "getReason", "getActions", "()Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity$Actions;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", HttpHeaders.HOST, "Actions", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class AppointmentEntity {
    private final Actions actions;
    private final AppointmentCommons.Category category;
    private final Host host;
    private final String id;
    private final String phoneNumber;
    private final String reason;
    private final String slot;
    private final AppointmentCommons.Type type;

    public static /* synthetic */ AppointmentEntity copy$default(AppointmentEntity appointmentEntity, String str, Host host, AppointmentCommons.Category category, AppointmentCommons.Type type, String str2, String str3, String str4, Actions actions, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appointmentEntity.id;
        }
        if ((i & 2) != 0) {
            host = appointmentEntity.host;
        }
        if ((i & 4) != 0) {
            category = appointmentEntity.category;
        }
        if ((i & 8) != 0) {
            type = appointmentEntity.type;
        }
        if ((i & 16) != 0) {
            str2 = appointmentEntity.phoneNumber;
        }
        if ((i & 32) != 0) {
            str3 = appointmentEntity.slot;
        }
        if ((i & 64) != 0) {
            str4 = appointmentEntity.reason;
        }
        if ((i & 128) != 0) {
            actions = appointmentEntity.actions;
        }
        String str5 = str4;
        Actions actions2 = actions;
        String str6 = str2;
        String str7 = str3;
        return appointmentEntity.copy(str, host, category, type, str6, str7, str5, actions2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final Host getHost() {
        return this.host;
    }

    /* renamed from: component3, reason: from getter */
    public final AppointmentCommons.Category getCategory() {
        return this.category;
    }

    /* renamed from: component4, reason: from getter */
    public final AppointmentCommons.Type getType() {
        return this.type;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSlot() {
        return this.slot;
    }

    /* renamed from: component7, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* renamed from: component8, reason: from getter */
    public final Actions getActions() {
        return this.actions;
    }

    public final AppointmentEntity copy(String id, Host host, AppointmentCommons.Category category, AppointmentCommons.Type type, String phoneNumber, String slot, String reason, Actions actions) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(slot, "slot");
        return new AppointmentEntity(id, host, category, type, phoneNumber, slot, reason, actions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppointmentEntity)) {
            return false;
        }
        AppointmentEntity appointmentEntity = (AppointmentEntity) other;
        return Intrinsics.areEqual(this.id, appointmentEntity.id) && Intrinsics.areEqual(this.host, appointmentEntity.host) && this.category == appointmentEntity.category && this.type == appointmentEntity.type && Intrinsics.areEqual(this.phoneNumber, appointmentEntity.phoneNumber) && Intrinsics.areEqual(this.slot, appointmentEntity.slot) && Intrinsics.areEqual(this.reason, appointmentEntity.reason) && Intrinsics.areEqual(this.actions, appointmentEntity.actions);
    }

    public int hashCode() {
        int hashCode = ((((((((((this.id.hashCode() * 31) + this.host.hashCode()) * 31) + this.category.hashCode()) * 31) + this.type.hashCode()) * 31) + this.phoneNumber.hashCode()) * 31) + this.slot.hashCode()) * 31;
        String str = this.reason;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Actions actions = this.actions;
        return hashCode2 + (actions != null ? actions.hashCode() : 0);
    }

    public String toString() {
        return "AppointmentEntity(id=" + this.id + ", host=" + this.host + ", category=" + this.category + ", type=" + this.type + ", phoneNumber=" + this.phoneNumber + ", slot=" + this.slot + ", reason=" + this.reason + ", actions=" + this.actions + ")";
    }

    public AppointmentEntity(String id, Host host, AppointmentCommons.Category category, AppointmentCommons.Type type, String phoneNumber, String slot, String str, Actions actions) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.id = id;
        this.host = host;
        this.category = category;
        this.type = type;
        this.phoneNumber = phoneNumber;
        this.slot = slot;
        this.reason = str;
        this.actions = actions;
    }

    public final String getId() {
        return this.id;
    }

    public final Host getHost() {
        return this.host;
    }

    public final AppointmentCommons.Category getCategory() {
        return this.category;
    }

    public final AppointmentCommons.Type getType() {
        return this.type;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getSlot() {
        return this.slot;
    }

    public final String getReason() {
        return this.reason;
    }

    public final Actions getActions() {
        return this.actions;
    }

    /* compiled from: AppointmentEntity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity$Host;", "", "id", "", "type", "Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$HostType;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$HostType;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$HostType;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Host {
        private final String id;
        private final AppointmentCommons.HostType type;

        public static /* synthetic */ Host copy$default(Host host, String str, AppointmentCommons.HostType hostType, int i, Object obj) {
            if ((i & 1) != 0) {
                str = host.id;
            }
            if ((i & 2) != 0) {
                hostType = host.type;
            }
            return host.copy(str, hostType);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final AppointmentCommons.HostType getType() {
            return this.type;
        }

        public final Host copy(String id, AppointmentCommons.HostType type) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            return new Host(id, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Host)) {
                return false;
            }
            Host host = (Host) other;
            return Intrinsics.areEqual(this.id, host.id) && this.type == host.type;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.type.hashCode();
        }

        public String toString() {
            return "Host(id=" + this.id + ", type=" + this.type + ")";
        }

        public Host(String id, AppointmentCommons.HostType type) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            this.id = id;
            this.type = type;
        }

        public final String getId() {
            return this.id;
        }

        public final AppointmentCommons.HostType getType() {
            return this.type;
        }
    }

    /* compiled from: AppointmentEntity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity$Actions;", "", "reschedulingUrl", "", "cancellationUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReschedulingUrl", "()Ljava/lang/String;", "getCancellationUrl", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Actions {
        private final String cancellationUrl;
        private final String reschedulingUrl;

        public static /* synthetic */ Actions copy$default(Actions actions, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = actions.reschedulingUrl;
            }
            if ((i & 2) != 0) {
                str2 = actions.cancellationUrl;
            }
            return actions.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getReschedulingUrl() {
            return this.reschedulingUrl;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCancellationUrl() {
            return this.cancellationUrl;
        }

        public final Actions copy(String reschedulingUrl, String cancellationUrl) {
            Intrinsics.checkNotNullParameter(reschedulingUrl, "reschedulingUrl");
            Intrinsics.checkNotNullParameter(cancellationUrl, "cancellationUrl");
            return new Actions(reschedulingUrl, cancellationUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Actions)) {
                return false;
            }
            Actions actions = (Actions) other;
            return Intrinsics.areEqual(this.reschedulingUrl, actions.reschedulingUrl) && Intrinsics.areEqual(this.cancellationUrl, actions.cancellationUrl);
        }

        public int hashCode() {
            return (this.reschedulingUrl.hashCode() * 31) + this.cancellationUrl.hashCode();
        }

        public String toString() {
            return "Actions(reschedulingUrl=" + this.reschedulingUrl + ", cancellationUrl=" + this.cancellationUrl + ")";
        }

        public Actions(String reschedulingUrl, String cancellationUrl) {
            Intrinsics.checkNotNullParameter(reschedulingUrl, "reschedulingUrl");
            Intrinsics.checkNotNullParameter(cancellationUrl, "cancellationUrl");
            this.reschedulingUrl = reschedulingUrl;
            this.cancellationUrl = cancellationUrl;
        }

        public final String getCancellationUrl() {
            return this.cancellationUrl;
        }

        public final String getReschedulingUrl() {
            return this.reschedulingUrl;
        }
    }
}
