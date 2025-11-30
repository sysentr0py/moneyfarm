package com.moneyfarm.data.network.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.error.MfaAuthenticator;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: MfAuth0Utils.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0004789:B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010$\u001a\u00020\u0004HÆ\u0003J\t\u0010%\u001a\u00020\u0004HÂ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0004HÂ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003J?\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010*\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\rHÖ\u0001J\t\u0010.\u001a\u00020\u0004HÖ\u0001J%\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001¢\u0006\u0002\b6R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0019\u0010\u0012R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006;"}, d2 = {"Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "Ljava/io/Serializable;", "Lcom/moneyfarm/domain/entities/error/MfaAuthenticator;", "id", "", "mType", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "mOobChannel", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getMType$annotations", "getActive$annotations", "getActive", "()Z", "getMOobChannel$annotations", "getName$annotations", "getName", "type", "Lcom/moneyfarm/data/network/model/Auth0Authenticator$Type;", "getType", "()Lcom/moneyfarm/data/network/model/Auth0Authenticator$Type;", "oobChannel", "Lcom/moneyfarm/data/network/model/Auth0Authenticator$OOBChannel;", "getOobChannel", "()Lcom/moneyfarm/data/network/model/Auth0Authenticator$OOBChannel;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Type", "OOBChannel", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class Auth0Authenticator implements java.io.Serializable, MfaAuthenticator {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
    private final boolean active;

    @SerializedName("id")
    private final String id;

    @SerializedName("oob_channel")
    private final String mOobChannel;

    @SerializedName("authenticator_type")
    private final String mType;

    @SerializedName("name")
    private final String name;

    /* renamed from: component2, reason: from getter */
    private final String getMType() {
        return this.mType;
    }

    /* renamed from: component4, reason: from getter */
    private final String getMOobChannel() {
        return this.mOobChannel;
    }

    public static /* synthetic */ Auth0Authenticator copy$default(Auth0Authenticator auth0Authenticator, String str, String str2, boolean z, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = auth0Authenticator.id;
        }
        if ((i & 2) != 0) {
            str2 = auth0Authenticator.mType;
        }
        if ((i & 4) != 0) {
            z = auth0Authenticator.active;
        }
        if ((i & 8) != 0) {
            str3 = auth0Authenticator.mOobChannel;
        }
        if ((i & 16) != 0) {
            str4 = auth0Authenticator.name;
        }
        String str5 = str4;
        boolean z2 = z;
        return auth0Authenticator.copy(str, str2, z2, str3, str5);
    }

    @SerialName(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
    public static /* synthetic */ void getActive$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("oob_channel")
    private static /* synthetic */ void getMOobChannel$annotations() {
    }

    @SerialName("authenticator_type")
    private static /* synthetic */ void getMType$annotations() {
    }

    @SerialName("name")
    public static /* synthetic */ void getName$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    /* renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final Auth0Authenticator copy(String id, String mType, boolean active, String mOobChannel, String name) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(mType, "mType");
        return new Auth0Authenticator(id, mType, active, mOobChannel, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Auth0Authenticator)) {
            return false;
        }
        Auth0Authenticator auth0Authenticator = (Auth0Authenticator) other;
        return Intrinsics.areEqual(this.id, auth0Authenticator.id) && Intrinsics.areEqual(this.mType, auth0Authenticator.mType) && this.active == auth0Authenticator.active && Intrinsics.areEqual(this.mOobChannel, auth0Authenticator.mOobChannel) && Intrinsics.areEqual(this.name, auth0Authenticator.name);
    }

    public int hashCode() {
        int hashCode = ((((this.id.hashCode() * 31) + this.mType.hashCode()) * 31) + Boolean.hashCode(this.active)) * 31;
        String str = this.mOobChannel;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Auth0Authenticator(id=" + this.id + ", mType=" + this.mType + ", active=" + this.active + ", mOobChannel=" + this.mOobChannel + ", name=" + this.name + ")";
    }

    /* compiled from: MfAuth0Utils.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/network/model/Auth0Authenticator$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Auth0Authenticator> serializer() {
            return Auth0Authenticator$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Auth0Authenticator(int i, String str, String str2, boolean z, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, Auth0Authenticator$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.mType = str2;
        this.active = z;
        this.mOobChannel = str3;
        this.name = str4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(Auth0Authenticator self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.mType);
        output.encodeBooleanElement(serialDesc, 2, self.active);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.mOobChannel);
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.name);
    }

    public Auth0Authenticator(String id, String mType, boolean z, String str, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(mType, "mType");
        this.id = id;
        this.mType = mType;
        this.active = z;
        this.mOobChannel = str;
        this.name = str2;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final String getName() {
        return this.name;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MfAuth0Utils.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/network/model/Auth0Authenticator$Type;", "Ljava/io/Serializable;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "OOB", "OTP", "RecoveryCode", "Undefined", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type implements java.io.Serializable, KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type OOB = new Type("OOB", 0, "oob");
        public static final Type OTP = new Type("OTP", 1, "otp");
        public static final Type RecoveryCode = new Type("RecoveryCode", 2, "recovery-code");
        public static final Type Undefined = new Type("Undefined", 3, "");
        private final String key;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{OOB, OTP, RecoveryCode, Undefined};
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

        private Type(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MfAuth0Utils.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/network/model/Auth0Authenticator$OOBChannel;", "Ljava/io/Serializable;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Push", "SMS", "Undefined", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class OOBChannel implements java.io.Serializable, KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OOBChannel[] $VALUES;
        public static final OOBChannel Push = new OOBChannel("Push", 0, "auth0");
        public static final OOBChannel SMS = new OOBChannel("SMS", 1, "sms");
        public static final OOBChannel Undefined = new OOBChannel("Undefined", 2, "");
        private final String key;

        private static final /* synthetic */ OOBChannel[] $values() {
            return new OOBChannel[]{Push, SMS, Undefined};
        }

        public static EnumEntries<OOBChannel> getEntries() {
            return $ENTRIES;
        }

        public static OOBChannel valueOf(String str) {
            return (OOBChannel) Enum.valueOf(OOBChannel.class, str);
        }

        public static OOBChannel[] values() {
            return (OOBChannel[]) $VALUES.clone();
        }

        private OOBChannel(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            OOBChannel[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final Type getType() {
        Type type;
        String str = this.mType;
        Type[] values = Type.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                type = null;
                break;
            }
            type = values[i];
            Type type2 = type;
            if (str != null && StringsKt.equals(str, type2.getKey(), true)) {
                break;
            }
            i++;
        }
        Type type3 = type;
        return type3 == null ? Type.Undefined : type3;
    }

    public final OOBChannel getOobChannel() {
        OOBChannel oOBChannel;
        String str = this.mOobChannel;
        OOBChannel[] values = OOBChannel.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                oOBChannel = null;
                break;
            }
            oOBChannel = values[i];
            OOBChannel oOBChannel2 = oOBChannel;
            if (str != null && StringsKt.equals(str, oOBChannel2.getKey(), true)) {
                break;
            }
            i++;
        }
        OOBChannel oOBChannel3 = oOBChannel;
        return oOBChannel3 == null ? OOBChannel.Undefined : oOBChannel3;
    }
}
