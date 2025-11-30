package com.moneyfarm.domain.entities.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.android.smi.remote.internal.adapters.PolymorphicAdapterFactory;
import io.sentry.protocol.App;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserSignatureEntity.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0004\"#$%B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006&"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;", "Landroid/os/Parcelable;", "data", "", RRWebVideoEvent.JsonKeys.ENCODING, PolymorphicAdapterFactory.NETWORK_MIME_TYPE, App.JsonKeys.APP_PERMISSIONS, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getData", "()Ljava/lang/String;", "getEncoding", "getMimeType", "getPermissions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Encoding", "MimeType", "Permission", "Companion", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class UserSignatureEntity implements Parcelable {
    private final String data;
    private final String encoding;
    private final String mimeType;
    private final List<String> permissions;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<UserSignatureEntity> CREATOR = new Creator();

    /* compiled from: UserSignatureEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<UserSignatureEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserSignatureEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserSignatureEntity(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserSignatureEntity[] newArray(int i) {
            return new UserSignatureEntity[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserSignatureEntity copy$default(UserSignatureEntity userSignatureEntity, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userSignatureEntity.data;
        }
        if ((i & 2) != 0) {
            str2 = userSignatureEntity.encoding;
        }
        if ((i & 4) != 0) {
            str3 = userSignatureEntity.mimeType;
        }
        if ((i & 8) != 0) {
            list = userSignatureEntity.permissions;
        }
        return userSignatureEntity.copy(str, str2, str3, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEncoding() {
        return this.encoding;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    public final List<String> component4() {
        return this.permissions;
    }

    public final UserSignatureEntity copy(String data, String encoding, String mimeType, List<String> permissions2) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(permissions2, "permissions");
        return new UserSignatureEntity(data, encoding, mimeType, permissions2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserSignatureEntity)) {
            return false;
        }
        UserSignatureEntity userSignatureEntity = (UserSignatureEntity) other;
        return Intrinsics.areEqual(this.data, userSignatureEntity.data) && Intrinsics.areEqual(this.encoding, userSignatureEntity.encoding) && Intrinsics.areEqual(this.mimeType, userSignatureEntity.mimeType) && Intrinsics.areEqual(this.permissions, userSignatureEntity.permissions);
    }

    public int hashCode() {
        return (((((this.data.hashCode() * 31) + this.encoding.hashCode()) * 31) + this.mimeType.hashCode()) * 31) + this.permissions.hashCode();
    }

    public String toString() {
        return "UserSignatureEntity(data=" + this.data + ", encoding=" + this.encoding + ", mimeType=" + this.mimeType + ", permissions=" + this.permissions + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.data);
        dest.writeString(this.encoding);
        dest.writeString(this.mimeType);
        dest.writeStringList(this.permissions);
    }

    public UserSignatureEntity(String data, String encoding, String mimeType, List<String> permissions2) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(permissions2, "permissions");
        this.data = data;
        this.encoding = encoding;
        this.mimeType = mimeType;
        this.permissions = permissions2;
    }

    public final String getData() {
        return this.data;
    }

    public final String getEncoding() {
        return this.encoding;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final List<String> getPermissions() {
        return this.permissions;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UserSignatureEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserSignatureEntity$Encoding;", "", "<init>", "(Ljava/lang/String;I)V", "Base64", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Encoding {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Encoding[] $VALUES;
        public static final Encoding Base64 = new Encoding("Base64", 0);

        private static final /* synthetic */ Encoding[] $values() {
            return new Encoding[]{Base64};
        }

        public static EnumEntries<Encoding> getEntries() {
            return $ENTRIES;
        }

        public static Encoding valueOf(String str) {
            return (Encoding) Enum.valueOf(Encoding.class, str);
        }

        public static Encoding[] values() {
            return (Encoding[]) $VALUES.clone();
        }

        static {
            Encoding[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Encoding(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UserSignatureEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserSignatureEntity$MimeType;", "", "<init>", "(Ljava/lang/String;I)V", "ImagePng", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MimeType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MimeType[] $VALUES;
        public static final MimeType ImagePng = new MimeType("ImagePng", 0);

        private static final /* synthetic */ MimeType[] $values() {
            return new MimeType[]{ImagePng};
        }

        public static EnumEntries<MimeType> getEntries() {
            return $ENTRIES;
        }

        public static MimeType valueOf(String str) {
            return (MimeType) Enum.valueOf(MimeType.class, str);
        }

        public static MimeType[] values() {
            return (MimeType[]) $VALUES.clone();
        }

        static {
            MimeType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private MimeType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UserSignatureEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserSignatureEntity$Permission;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "IsaTransfer", "SippFct", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Permission {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Permission[] $VALUES;
        public static final Permission IsaTransfer = new Permission("IsaTransfer", 0, "gb-isa-transfer-form");
        public static final Permission SippFct = new Permission("SippFct", 1, "gb-sipp-find-check-transfer-letter-of-authority");
        private final String key;

        private static final /* synthetic */ Permission[] $values() {
            return new Permission[]{IsaTransfer, SippFct};
        }

        public static EnumEntries<Permission> getEntries() {
            return $ENTRIES;
        }

        public static Permission valueOf(String str) {
            return (Permission) Enum.valueOf(Permission.class, str);
        }

        public static Permission[] values() {
            return (Permission[]) $VALUES.clone();
        }

        private Permission(String str, int i, String str2) {
            this.key = str2;
        }

        public final String getKey() {
            return this.key;
        }

        static {
            Permission[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: UserSignatureEntity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nJ%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e\"\u00020\u000f¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/entities/user/UserSignatureEntity$Companion;", "", "<init>", "()V", "getEncoding", "", RRWebVideoEvent.JsonKeys.ENCODING, "Lcom/moneyfarm/domain/entities/user/UserSignatureEntity$Encoding;", "getMimeType", PolymorphicAdapterFactory.NETWORK_MIME_TYPE, "Lcom/moneyfarm/domain/entities/user/UserSignatureEntity$MimeType;", "getPermissions", "", App.JsonKeys.APP_PERMISSIONS, "", "Lcom/moneyfarm/domain/entities/user/UserSignatureEntity$Permission;", "([Lcom/moneyfarm/domain/entities/user/UserSignatureEntity$Permission;)Ljava/util/List;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {

        /* compiled from: UserSignatureEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[Encoding.values().length];
                try {
                    iArr[Encoding.Base64.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[MimeType.values().length];
                try {
                    iArr2[MimeType.ImagePng.ordinal()] = 1;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ String getEncoding$default(Companion companion, Encoding encoding, int i, Object obj) {
            if ((i & 1) != 0) {
                encoding = Encoding.Base64;
            }
            return companion.getEncoding(encoding);
        }

        public final String getEncoding(Encoding encoding) {
            Intrinsics.checkNotNullParameter(encoding, "encoding");
            if (WhenMappings.$EnumSwitchMapping$0[encoding.ordinal()] != 1) {
                throw new NoWhenBranchMatchedException();
            }
            return "base64";
        }

        public static /* synthetic */ String getMimeType$default(Companion companion, MimeType mimeType, int i, Object obj) {
            if ((i & 1) != 0) {
                mimeType = MimeType.ImagePng;
            }
            return companion.getMimeType(mimeType);
        }

        public final String getMimeType(MimeType mimeType) {
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            if (WhenMappings.$EnumSwitchMapping$1[mimeType.ordinal()] != 1) {
                throw new NoWhenBranchMatchedException();
            }
            return "image/png";
        }

        public final List<String> getPermissions(Permission... permissions2) {
            Intrinsics.checkNotNullParameter(permissions2, "permissions");
            ArrayList arrayList = new ArrayList(permissions2.length);
            for (Permission permission : permissions2) {
                arrayList.add(permission.getKey());
            }
            return arrayList;
        }
    }
}
