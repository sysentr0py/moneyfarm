package com.moneyfarm.sections.guidedjourney;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.BookACallContext;
import com.moneyfarm.domain.entities.PlatformEntity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GuidedJourneyType.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u0082\u0001\u0002\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType;", "Landroid/os/Parcelable;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "entryPoint", "", "keysPrefix", TypedValues.AttributesType.S_TARGET, "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getEntryPoint", "()Ljava/lang/String;", "getKeysPrefix", "getTarget", "EntryPoint", "Explore", "GetStarted", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType$Explore;", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType$GetStarted;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class GuidedJourneyType implements Parcelable {
    public static final int $stable = 0;
    private final String entryPoint;
    private final String keysPrefix;
    private final PlatformEntity platform;
    private final String target;

    public /* synthetic */ GuidedJourneyType(PlatformEntity platformEntity, String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(platformEntity, str, str2, str3);
    }

    private GuidedJourneyType(PlatformEntity platformEntity, String str, String str2, String str3) {
        this.platform = platformEntity;
        this.entryPoint = str;
        this.keysPrefix = str2;
        this.target = str3;
    }

    public final String getEntryPoint() {
        return this.entryPoint;
    }

    public final String getKeysPrefix() {
        return this.keysPrefix;
    }

    public PlatformEntity getPlatform() {
        return this.platform;
    }

    public final String getTarget() {
        return this.target;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: GuidedJourneyType.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType$EntryPoint;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Explore", "GetStarted", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class EntryPoint implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EntryPoint[] $VALUES;
        public static final EntryPoint Explore = new EntryPoint("Explore", 0, BookACallContext.KEY_EXPLORE);
        public static final EntryPoint GetStarted = new EntryPoint("GetStarted", 1, "getstarted");
        private final String key;

        private static final /* synthetic */ EntryPoint[] $values() {
            return new EntryPoint[]{Explore, GetStarted};
        }

        public static EnumEntries<EntryPoint> getEntries() {
            return $ENTRIES;
        }

        public static EntryPoint valueOf(String str) {
            return (EntryPoint) Enum.valueOf(EntryPoint.class, str);
        }

        public static EntryPoint[] values() {
            return (EntryPoint[]) $VALUES.clone();
        }

        private EntryPoint(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            EntryPoint[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: GuidedJourneyType.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType$Explore;", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Explore extends GuidedJourneyType {
        public static final int $stable = 0;
        public static final Parcelable.Creator<Explore> CREATOR = new Creator();
        private final PlatformEntity platform;

        /* compiled from: GuidedJourneyType.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<Explore> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Explore createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Explore(PlatformEntity.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Explore[] newArray(int i) {
                return new Explore[i];
            }
        }

        /* compiled from: GuidedJourneyType.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PlatformEntity.values().length];
                try {
                    iArr[PlatformEntity.GB.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PlatformEntity.IT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.platform.name());
        }

        @Override // com.moneyfarm.sections.guidedjourney.GuidedJourneyType
        public PlatformEntity getPlatform() {
            return this.platform;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Explore(PlatformEntity platform) {
            super(platform, r3, "journey.goal", r0, null);
            String str;
            Intrinsics.checkNotNullParameter(platform, "platform");
            String key = EntryPoint.Explore.getKey();
            int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i == 1) {
                str = "journeyGoal_GB_goalSelection.json";
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "journeyGoal_IT_goalSelection.json";
            }
            this.platform = platform;
        }
    }

    /* compiled from: GuidedJourneyType.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType$GetStarted;", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class GetStarted extends GuidedJourneyType {
        public static final int $stable = 0;
        public static final Parcelable.Creator<GetStarted> CREATOR = new Creator();
        private final PlatformEntity platform;

        /* compiled from: GuidedJourneyType.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<GetStarted> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GetStarted createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new GetStarted(PlatformEntity.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GetStarted[] newArray(int i) {
                return new GetStarted[i];
            }
        }

        /* compiled from: GuidedJourneyType.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PlatformEntity.values().length];
                try {
                    iArr[PlatformEntity.GB.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PlatformEntity.IT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.platform.name());
        }

        @Override // com.moneyfarm.sections.guidedjourney.GuidedJourneyType
        public PlatformEntity getPlatform() {
            return this.platform;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public GetStarted(PlatformEntity platform) {
            super(platform, r3, "journey.goal", r0, null);
            String str;
            Intrinsics.checkNotNullParameter(platform, "platform");
            String key = EntryPoint.GetStarted.getKey();
            int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i == 1) {
                str = "journeyGoal_GB_goalSelection.json";
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "journeyGoal_IT_goalSelection.json";
            }
            this.platform = platform;
        }
    }
}
