package com.moneyfarm.domain.entities.portfolioInstrument;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.Date;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionEntity.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u00046789BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J_\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010)\u001a\u00020*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020*HÖ\u0001J\t\u00100\u001a\u00020\u0005HÖ\u0001J\u0016\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015¨\u0006:"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity;", "Landroid/os/Parcelable;", "event", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event;", "id", "", "instrumentId", "status", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Status;", "type", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Type;", "decisionStatus", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$DecisionStatus;", "exDate", "Ljava/util/Date;", "narrativeFileUrl", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Status;Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Type;Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$DecisionStatus;Ljava/util/Date;Ljava/lang/String;)V", "getEvent", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event;", "getId", "()Ljava/lang/String;", "getInstrumentId", "getStatus", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Status;", "getType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Type;", "getDecisionStatus", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$DecisionStatus;", "getExDate", "()Ljava/util/Date;", "getNarrativeFileUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Event", "Type", "Status", "DecisionStatus", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class CorporateActionEntity implements Parcelable {
    public static final Parcelable.Creator<CorporateActionEntity> CREATOR = new Creator();
    private final DecisionStatus decisionStatus;
    private final Event event;
    private final Date exDate;
    private final String id;
    private final String instrumentId;
    private final String narrativeFileUrl;
    private final Status status;
    private final Type type;

    /* compiled from: CorporateActionEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<CorporateActionEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CorporateActionEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CorporateActionEntity((Event) parcel.readParcelable(CorporateActionEntity.class.getClassLoader()), parcel.readString(), parcel.readString(), Status.valueOf(parcel.readString()), Type.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : DecisionStatus.valueOf(parcel.readString()), (Date) parcel.readSerializable(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CorporateActionEntity[] newArray(int i) {
            return new CorporateActionEntity[i];
        }
    }

    public static /* synthetic */ CorporateActionEntity copy$default(CorporateActionEntity corporateActionEntity, Event event, String str, String str2, Status status, Type type, DecisionStatus decisionStatus, Date date, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            event = corporateActionEntity.event;
        }
        if ((i & 2) != 0) {
            str = corporateActionEntity.id;
        }
        if ((i & 4) != 0) {
            str2 = corporateActionEntity.instrumentId;
        }
        if ((i & 8) != 0) {
            status = corporateActionEntity.status;
        }
        if ((i & 16) != 0) {
            type = corporateActionEntity.type;
        }
        if ((i & 32) != 0) {
            decisionStatus = corporateActionEntity.decisionStatus;
        }
        if ((i & 64) != 0) {
            date = corporateActionEntity.exDate;
        }
        if ((i & 128) != 0) {
            str3 = corporateActionEntity.narrativeFileUrl;
        }
        Date date2 = date;
        String str4 = str3;
        Type type2 = type;
        DecisionStatus decisionStatus2 = decisionStatus;
        return corporateActionEntity.copy(event, str, str2, status, type2, decisionStatus2, date2, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component4, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component5, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* renamed from: component6, reason: from getter */
    public final DecisionStatus getDecisionStatus() {
        return this.decisionStatus;
    }

    /* renamed from: component7, reason: from getter */
    public final Date getExDate() {
        return this.exDate;
    }

    /* renamed from: component8, reason: from getter */
    public final String getNarrativeFileUrl() {
        return this.narrativeFileUrl;
    }

    public final CorporateActionEntity copy(Event event, String id, String instrumentId, Status status, Type type, DecisionStatus decisionStatus, Date exDate, String narrativeFileUrl) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(type, "type");
        return new CorporateActionEntity(event, id, instrumentId, status, type, decisionStatus, exDate, narrativeFileUrl);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporateActionEntity)) {
            return false;
        }
        CorporateActionEntity corporateActionEntity = (CorporateActionEntity) other;
        return Intrinsics.areEqual(this.event, corporateActionEntity.event) && Intrinsics.areEqual(this.id, corporateActionEntity.id) && Intrinsics.areEqual(this.instrumentId, corporateActionEntity.instrumentId) && this.status == corporateActionEntity.status && this.type == corporateActionEntity.type && this.decisionStatus == corporateActionEntity.decisionStatus && Intrinsics.areEqual(this.exDate, corporateActionEntity.exDate) && Intrinsics.areEqual(this.narrativeFileUrl, corporateActionEntity.narrativeFileUrl);
    }

    public int hashCode() {
        int hashCode = ((((((((this.event.hashCode() * 31) + this.id.hashCode()) * 31) + this.instrumentId.hashCode()) * 31) + this.status.hashCode()) * 31) + this.type.hashCode()) * 31;
        DecisionStatus decisionStatus = this.decisionStatus;
        int hashCode2 = (hashCode + (decisionStatus == null ? 0 : decisionStatus.hashCode())) * 31;
        Date date = this.exDate;
        int hashCode3 = (hashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        String str = this.narrativeFileUrl;
        return hashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "CorporateActionEntity(event=" + this.event + ", id=" + this.id + ", instrumentId=" + this.instrumentId + ", status=" + this.status + ", type=" + this.type + ", decisionStatus=" + this.decisionStatus + ", exDate=" + this.exDate + ", narrativeFileUrl=" + this.narrativeFileUrl + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.event, flags);
        dest.writeString(this.id);
        dest.writeString(this.instrumentId);
        dest.writeString(this.status.name());
        dest.writeString(this.type.name());
        DecisionStatus decisionStatus = this.decisionStatus;
        if (decisionStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(decisionStatus.name());
        }
        dest.writeSerializable(this.exDate);
        dest.writeString(this.narrativeFileUrl);
    }

    public CorporateActionEntity(Event event, String id, String instrumentId, Status status, Type type, DecisionStatus decisionStatus, Date date, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(type, "type");
        this.event = event;
        this.id = id;
        this.instrumentId = instrumentId;
        this.status = status;
        this.type = type;
        this.decisionStatus = decisionStatus;
        this.exDate = date;
        this.narrativeFileUrl = str;
    }

    public final Event getEvent() {
        return this.event;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final Type getType() {
        return this.type;
    }

    public final DecisionStatus getDecisionStatus() {
        return this.decisionStatus;
    }

    public final Date getExDate() {
        return this.exDate;
    }

    public final String getNarrativeFileUrl() {
        return this.narrativeFileUrl;
    }

    /* compiled from: CorporateActionEntity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event;", "Landroid/os/Parcelable;", "<init>", "()V", "Unknown", "Maturity", "Simple", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Maturity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Simple;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Unknown;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class Event implements Parcelable {
        public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Event() {
        }

        /* compiled from: CorporateActionEntity.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Unknown;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Unknown extends Event {
            public static final Unknown INSTANCE = new Unknown();
            public static final Parcelable.Creator<Unknown> CREATOR = new Creator();

            /* compiled from: CorporateActionEntity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Creator implements Parcelable.Creator<Unknown> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Unknown createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return Unknown.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Unknown[] newArray(int i) {
                    return new Unknown[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Unknown)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -557232417;
            }

            public String toString() {
                return "Unknown";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private Unknown() {
                super(null);
            }
        }

        /* compiled from: CorporateActionEntity.kt */
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006!"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Maturity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event;", "effectiveDate", "Ljava/util/Date;", "payDate", "type", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Maturity$Type;", "<init>", "(Ljava/util/Date;Ljava/util/Date;Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Maturity$Type;)V", "getEffectiveDate", "()Ljava/util/Date;", "getPayDate", "getType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Maturity$Type;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Type", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Maturity extends Event {
            public static final Parcelable.Creator<Maturity> CREATOR = new Creator();
            private final Date effectiveDate;
            private final Date payDate;
            private final Type type;

            /* compiled from: CorporateActionEntity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Creator implements Parcelable.Creator<Maturity> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Maturity createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Maturity((Date) parcel.readSerializable(), (Date) parcel.readSerializable(), Type.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Maturity[] newArray(int i) {
                    return new Maturity[i];
                }
            }

            public static /* synthetic */ Maturity copy$default(Maturity maturity, Date date, Date date2, Type type, int i, Object obj) {
                if ((i & 1) != 0) {
                    date = maturity.effectiveDate;
                }
                if ((i & 2) != 0) {
                    date2 = maturity.payDate;
                }
                if ((i & 4) != 0) {
                    type = maturity.type;
                }
                return maturity.copy(date, date2, type);
            }

            /* renamed from: component1, reason: from getter */
            public final Date getEffectiveDate() {
                return this.effectiveDate;
            }

            /* renamed from: component2, reason: from getter */
            public final Date getPayDate() {
                return this.payDate;
            }

            /* renamed from: component3, reason: from getter */
            public final Type getType() {
                return this.type;
            }

            public final Maturity copy(Date effectiveDate, Date payDate, Type type) {
                Intrinsics.checkNotNullParameter(effectiveDate, "effectiveDate");
                Intrinsics.checkNotNullParameter(payDate, "payDate");
                Intrinsics.checkNotNullParameter(type, "type");
                return new Maturity(effectiveDate, payDate, type);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Maturity)) {
                    return false;
                }
                Maturity maturity = (Maturity) other;
                return Intrinsics.areEqual(this.effectiveDate, maturity.effectiveDate) && Intrinsics.areEqual(this.payDate, maturity.payDate) && this.type == maturity.type;
            }

            public int hashCode() {
                return (((this.effectiveDate.hashCode() * 31) + this.payDate.hashCode()) * 31) + this.type.hashCode();
            }

            public String toString() {
                return "Maturity(effectiveDate=" + this.effectiveDate + ", payDate=" + this.payDate + ", type=" + this.type + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeSerializable(this.effectiveDate);
                dest.writeSerializable(this.payDate);
                dest.writeString(this.type.name());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Maturity(Date effectiveDate, Date payDate, Type type) {
                super(null);
                Intrinsics.checkNotNullParameter(effectiveDate, "effectiveDate");
                Intrinsics.checkNotNullParameter(payDate, "payDate");
                Intrinsics.checkNotNullParameter(type, "type");
                this.effectiveDate = effectiveDate;
                this.payDate = payDate;
                this.type = type;
            }

            public final Date getEffectiveDate() {
                return this.effectiveDate;
            }

            public final Date getPayDate() {
                return this.payDate;
            }

            public final Type getType() {
                return this.type;
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: CorporateActionEntity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Maturity$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Final", "Early", "Partial", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Type {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ Type[] $VALUES;
                public static final Type Final = new Type("Final", 0);
                public static final Type Early = new Type("Early", 1);
                public static final Type Partial = new Type("Partial", 2);

                private static final /* synthetic */ Type[] $values() {
                    return new Type[]{Final, Early, Partial};
                }

                public static EnumEntries<Type> getEntries() {
                    return $ENTRIES;
                }

                public static Type valueOf(String str) {
                    return (Type) Enum.valueOf(Type.class, str);
                }

                public static Type[] values() {
                    return (Type[]) $VALUES.clone();
                }

                static {
                    Type[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }

                private Type(String str, int i) {
                }
            }
        }

        /* compiled from: CorporateActionEntity.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Simple;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event;", "type", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Simple$Type;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Simple$Type;)V", "getType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Simple$Type;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Type", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Simple extends Event {
            public static final Parcelable.Creator<Simple> CREATOR = new Creator();
            private final Type type;

            /* compiled from: CorporateActionEntity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Creator implements Parcelable.Creator<Simple> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Simple createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Simple(Type.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Simple[] newArray(int i) {
                    return new Simple[i];
                }
            }

            public static /* synthetic */ Simple copy$default(Simple simple, Type type, int i, Object obj) {
                if ((i & 1) != 0) {
                    type = simple.type;
                }
                return simple.copy(type);
            }

            /* renamed from: component1, reason: from getter */
            public final Type getType() {
                return this.type;
            }

            public final Simple copy(Type type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new Simple(type);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Simple) && this.type == ((Simple) other).type;
            }

            public int hashCode() {
                return this.type.hashCode();
            }

            public String toString() {
                return "Simple(type=" + this.type + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.type.name());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Simple(Type type) {
                super(null);
                Intrinsics.checkNotNullParameter(type, "type");
                this.type = type;
            }

            public final Type getType() {
                return this.type;
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: CorporateActionEntity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Simple$Type;", "", "<init>", "(Ljava/lang/String;I)V", "CallOnIntermediateSecurity", "Consent", "Disclosure", "DividendReinvestment", "RepurchaseOffer", "DividendOption", "Conversion", "Exchange", "ExtraOrdinaryGeneralMeeting", "WarrantExercise", "AnnualGeneralMeeting", "OrdinaryGeneralMeeting", "TenderOffer", "IntermediateSecurityDistribution", "StockSplit", "ReverseStockSplit", "Merger", "CapitalIncrease", "Delisting", "BonusIssue", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Type {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ Type[] $VALUES;
                public static final Type CallOnIntermediateSecurity = new Type("CallOnIntermediateSecurity", 0);
                public static final Type Consent = new Type("Consent", 1);
                public static final Type Disclosure = new Type("Disclosure", 2);
                public static final Type DividendReinvestment = new Type("DividendReinvestment", 3);
                public static final Type RepurchaseOffer = new Type("RepurchaseOffer", 4);
                public static final Type DividendOption = new Type("DividendOption", 5);
                public static final Type Conversion = new Type("Conversion", 6);
                public static final Type Exchange = new Type("Exchange", 7);
                public static final Type ExtraOrdinaryGeneralMeeting = new Type("ExtraOrdinaryGeneralMeeting", 8);
                public static final Type WarrantExercise = new Type("WarrantExercise", 9);
                public static final Type AnnualGeneralMeeting = new Type("AnnualGeneralMeeting", 10);
                public static final Type OrdinaryGeneralMeeting = new Type("OrdinaryGeneralMeeting", 11);
                public static final Type TenderOffer = new Type("TenderOffer", 12);
                public static final Type IntermediateSecurityDistribution = new Type("IntermediateSecurityDistribution", 13);
                public static final Type StockSplit = new Type("StockSplit", 14);
                public static final Type ReverseStockSplit = new Type("ReverseStockSplit", 15);
                public static final Type Merger = new Type("Merger", 16);
                public static final Type CapitalIncrease = new Type("CapitalIncrease", 17);
                public static final Type Delisting = new Type("Delisting", 18);
                public static final Type BonusIssue = new Type("BonusIssue", 19);

                private static final /* synthetic */ Type[] $values() {
                    return new Type[]{CallOnIntermediateSecurity, Consent, Disclosure, DividendReinvestment, RepurchaseOffer, DividendOption, Conversion, Exchange, ExtraOrdinaryGeneralMeeting, WarrantExercise, AnnualGeneralMeeting, OrdinaryGeneralMeeting, TenderOffer, IntermediateSecurityDistribution, StockSplit, ReverseStockSplit, Merger, CapitalIncrease, Delisting, BonusIssue};
                }

                public static EnumEntries<Type> getEntries() {
                    return $ENTRIES;
                }

                public static Type valueOf(String str) {
                    return (Type) Enum.valueOf(Type.class, str);
                }

                public static Type[] values() {
                    return (Type[]) $VALUES.clone();
                }

                private Type(String str, int i) {
                }

                static {
                    Type[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CorporateActionEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Mandatory", "Voluntary", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type Mandatory = new Type("Mandatory", 0);
        public static final Type Voluntary = new Type("Voluntary", 1);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Mandatory, Voluntary};
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        private Type(String str, int i) {
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CorporateActionEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Upcoming", "Active", "Complete", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Upcoming = new Status("Upcoming", 0);
        public static final Status Active = new Status("Active", 1);
        public static final Status Complete = new Status("Complete", 2);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Upcoming, Active, Complete};
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        private Status(String str, int i) {
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CorporateActionEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$DecisionStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Approved", "Cancelled", "Completed", "Confirmed", "Preliminary", "Withdrawn", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DecisionStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DecisionStatus[] $VALUES;
        public static final DecisionStatus Approved = new DecisionStatus("Approved", 0);
        public static final DecisionStatus Cancelled = new DecisionStatus("Cancelled", 1);
        public static final DecisionStatus Completed = new DecisionStatus("Completed", 2);
        public static final DecisionStatus Confirmed = new DecisionStatus("Confirmed", 3);
        public static final DecisionStatus Preliminary = new DecisionStatus("Preliminary", 4);
        public static final DecisionStatus Withdrawn = new DecisionStatus("Withdrawn", 5);

        private static final /* synthetic */ DecisionStatus[] $values() {
            return new DecisionStatus[]{Approved, Cancelled, Completed, Confirmed, Preliminary, Withdrawn};
        }

        public static EnumEntries<DecisionStatus> getEntries() {
            return $ENTRIES;
        }

        public static DecisionStatus valueOf(String str) {
            return (DecisionStatus) Enum.valueOf(DecisionStatus.class, str);
        }

        public static DecisionStatus[] values() {
            return (DecisionStatus[]) $VALUES.clone();
        }

        private DecisionStatus(String str, int i) {
        }

        static {
            DecisionStatus[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
