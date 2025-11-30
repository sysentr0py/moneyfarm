package com.moneyfarm.sections.thematics.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ThemeType.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/thematics/models/ThemeType;", "Landroid/os/Parcelable;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "CRYPTO", "MULTITREND", "SOCIAL_AND_DEMOGRAPHIC_SHIFT", "SUSTAINABILITY_AND_ENVIRONMENT", "TECHNOLOGY_AND_INNOVATION", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThemeType implements Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ThemeType[] $VALUES;
    public static final Parcelable.Creator<ThemeType> CREATOR;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String id;
    public static final ThemeType CRYPTO = new ThemeType("CRYPTO", 0, "crypto");
    public static final ThemeType MULTITREND = new ThemeType("MULTITREND", 1, "multitrend");
    public static final ThemeType SOCIAL_AND_DEMOGRAPHIC_SHIFT = new ThemeType("SOCIAL_AND_DEMOGRAPHIC_SHIFT", 2, "social-and-demographic-shifts");
    public static final ThemeType SUSTAINABILITY_AND_ENVIRONMENT = new ThemeType("SUSTAINABILITY_AND_ENVIRONMENT", 3, "sustainability");
    public static final ThemeType TECHNOLOGY_AND_INNOVATION = new ThemeType("TECHNOLOGY_AND_INNOVATION", 4, "technology-innovation");

    private static final /* synthetic */ ThemeType[] $values() {
        return new ThemeType[]{CRYPTO, MULTITREND, SOCIAL_AND_DEMOGRAPHIC_SHIFT, SUSTAINABILITY_AND_ENVIRONMENT, TECHNOLOGY_AND_INNOVATION};
    }

    public static EnumEntries<ThemeType> getEntries() {
        return $ENTRIES;
    }

    public static ThemeType valueOf(String str) {
        return (ThemeType) Enum.valueOf(ThemeType.class, str);
    }

    public static ThemeType[] values() {
        return (ThemeType[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(name());
    }

    private ThemeType(String str, int i, String str2) {
        this.id = str2;
    }

    public final String getId() {
        return this.id;
    }

    static {
        ThemeType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        CREATOR = new Parcelable.Creator<ThemeType>() { // from class: com.moneyfarm.sections.thematics.models.ThemeType.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ThemeType createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return ThemeType.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ThemeType[] newArray(int i) {
                return new ThemeType[i];
            }
        };
    }

    /* compiled from: ThemeType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/thematics/models/ThemeType$Companion;", "", "<init>", "()V", "fromId", "Lcom/moneyfarm/sections/thematics/models/ThemeType;", "id", "", "KnownIds", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: ThemeType.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/thematics/models/ThemeType$Companion$KnownIds;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "CRYPTO_GB", "CRYPTO_IT", "MULTITREND_GB", "MULTITREND_IT", "SOCIAL_AND_DEMOGRAPHIC_SHIFT_GB", "SOCIAL_AND_DEMOGRAPHIC_SHIFT_IT", "SUSTAINABILITY_AND_ENVIRONMENT_GB", "SUSTAINABILITY_AND_ENVIRONMENT_IT", "TECHNOLOGY_AND_INNOVATION_GB", "TECHNOLOGY_AND_INNOVATION_IT", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class KnownIds {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ KnownIds[] $VALUES;
            public static final KnownIds CRYPTO_GB = new KnownIds("CRYPTO_GB", 0, "moneyfarm-gb-crypto");
            public static final KnownIds CRYPTO_IT = new KnownIds("CRYPTO_IT", 1, "moneyfarm-it-crypto");
            public static final KnownIds MULTITREND_GB = new KnownIds("MULTITREND_GB", 2, "moneyfarm-gb-multitrend");
            public static final KnownIds MULTITREND_IT = new KnownIds("MULTITREND_IT", 3, "moneyfarm-it-multitrend");
            public static final KnownIds SOCIAL_AND_DEMOGRAPHIC_SHIFT_GB = new KnownIds("SOCIAL_AND_DEMOGRAPHIC_SHIFT_GB", 4, "moneyfarm-gb-social-and-demographic-shifts");
            public static final KnownIds SOCIAL_AND_DEMOGRAPHIC_SHIFT_IT = new KnownIds("SOCIAL_AND_DEMOGRAPHIC_SHIFT_IT", 5, "moneyfarm-it-social-and-demographic-shifts");
            public static final KnownIds SUSTAINABILITY_AND_ENVIRONMENT_GB = new KnownIds("SUSTAINABILITY_AND_ENVIRONMENT_GB", 6, "moneyfarm-gb-sustainability");
            public static final KnownIds SUSTAINABILITY_AND_ENVIRONMENT_IT = new KnownIds("SUSTAINABILITY_AND_ENVIRONMENT_IT", 7, "moneyfarm-it-sustainability");
            public static final KnownIds TECHNOLOGY_AND_INNOVATION_GB = new KnownIds("TECHNOLOGY_AND_INNOVATION_GB", 8, "moneyfarm-gb-technology-innovation");
            public static final KnownIds TECHNOLOGY_AND_INNOVATION_IT = new KnownIds("TECHNOLOGY_AND_INNOVATION_IT", 9, "moneyfarm-it-technology-innovation");
            private final String id;

            private static final /* synthetic */ KnownIds[] $values() {
                return new KnownIds[]{CRYPTO_GB, CRYPTO_IT, MULTITREND_GB, MULTITREND_IT, SOCIAL_AND_DEMOGRAPHIC_SHIFT_GB, SOCIAL_AND_DEMOGRAPHIC_SHIFT_IT, SUSTAINABILITY_AND_ENVIRONMENT_GB, SUSTAINABILITY_AND_ENVIRONMENT_IT, TECHNOLOGY_AND_INNOVATION_GB, TECHNOLOGY_AND_INNOVATION_IT};
            }

            public static EnumEntries<KnownIds> getEntries() {
                return $ENTRIES;
            }

            public static KnownIds valueOf(String str) {
                return (KnownIds) Enum.valueOf(KnownIds.class, str);
            }

            public static KnownIds[] values() {
                return (KnownIds[]) $VALUES.clone();
            }

            private KnownIds(String str, int i, String str2) {
                this.id = str2;
            }

            public final String getId() {
                return this.id;
            }

            static {
                KnownIds[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        public final ThemeType fromId(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            if (Intrinsics.areEqual(id, KnownIds.CRYPTO_GB.getId()) || Intrinsics.areEqual(id, KnownIds.CRYPTO_IT.getId())) {
                return ThemeType.CRYPTO;
            }
            if (Intrinsics.areEqual(id, KnownIds.MULTITREND_GB.getId()) || Intrinsics.areEqual(id, KnownIds.MULTITREND_IT.getId())) {
                return ThemeType.MULTITREND;
            }
            if (Intrinsics.areEqual(id, KnownIds.SOCIAL_AND_DEMOGRAPHIC_SHIFT_GB.getId()) || Intrinsics.areEqual(id, KnownIds.SOCIAL_AND_DEMOGRAPHIC_SHIFT_IT.getId())) {
                return ThemeType.SOCIAL_AND_DEMOGRAPHIC_SHIFT;
            }
            if (Intrinsics.areEqual(id, KnownIds.SUSTAINABILITY_AND_ENVIRONMENT_GB.getId()) || Intrinsics.areEqual(id, KnownIds.SUSTAINABILITY_AND_ENVIRONMENT_IT.getId())) {
                return ThemeType.SUSTAINABILITY_AND_ENVIRONMENT;
            }
            if (Intrinsics.areEqual(id, KnownIds.TECHNOLOGY_AND_INNOVATION_GB.getId()) || Intrinsics.areEqual(id, KnownIds.TECHNOLOGY_AND_INNOVATION_IT.getId())) {
                return ThemeType.TECHNOLOGY_AND_INNOVATION;
            }
            return null;
        }
    }
}
