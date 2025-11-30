package com.moneyfarm.data.network.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.guardian.sdk.Enrollment;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: ParcelableEnrollment.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0002ABB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0014\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB\u0089\u0001\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0004\u0010\u0019J\b\u0010'\u001a\u00020\fH\u0016J\b\u0010(\u001a\u00020\fH\u0016J\u000f\u0010)\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010*J\n\u0010,\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010-\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010.\u001a\u00020\fH\u0016J\b\u0010/\u001a\u00020\fH\u0016J\b\u00100\u001a\u00020\fH\u0016J\b\u00101\u001a\u00020\fH\u0016J\b\u00102\u001a\u000203H\u0016J\b\u00104\u001a\u00020\nH\u0016J\u0018\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020\nH\u0016J\u0006\u00109\u001a\u00020\fJ%\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0001¢\u0006\u0002\b@R\u0016\u0010\u000b\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001a\u0010\u001bR\u0016\u0010\r\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001c\u0010\u001bR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0002X\u0083\u0004¢\u0006\n\n\u0002\u0010\u001e\u0012\u0004\b\u001d\u0010\u001bR\u001a\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0002X\u0083\u0004¢\u0006\n\n\u0002\u0010\u001e\u0012\u0004\b\u001f\u0010\u001bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b \u0010\u001bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b!\u0010\u001bR\u0016\u0010\u0012\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\"\u0010\u001bR\u0016\u0010\u0013\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b#\u0010\u001bR\u0016\u0010\u0014\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b$\u0010\u001bR\u0016\u0010\u0015\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b%\u0010\u001bR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b&\u0010\u001b¨\u0006C"}, d2 = {"Lcom/moneyfarm/data/network/model/ParcelableEnrollment;", "Lcom/auth0/android/guardian/sdk/Enrollment;", "Landroid/os/Parcelable;", "enrollment", "<init>", "(Lcom/auth0/android/guardian/sdk/Enrollment;)V", "in", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "seen0", "", "id", "", "userId", TypedValues.CycleType.S_WAVE_PERIOD, "digits", "algorithm", "secret", "deviceIdentifier", "deviceName", "deviceGCMToken", "deviceToken", "privateKey", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getUserId$annotations", "getPeriod$annotations", "Ljava/lang/Integer;", "getDigits$annotations", "getAlgorithm$annotations", "getSecret$annotations", "getDeviceIdentifier$annotations", "getDeviceName$annotations", "getDeviceGCMToken$annotations", "getDeviceToken$annotations", "getPrivateKey$annotations", "getId", "getUserId", "getPeriod", "()Ljava/lang/Integer;", "getDigits", "getAlgorithm", "getSecret", "getDeviceIdentifier", "getDeviceName", "getNotificationToken", "getDeviceToken", "getSigningKey", "Ljava/security/PrivateKey;", "describeContents", "writeToParcel", "", "dest", "flags", "toJSON", "write$Self", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class ParcelableEnrollment implements Enrollment, Parcelable {

    @SerializedName("algorithm")
    private final String algorithm;

    @SerializedName("deviceGCMToken")
    private final String deviceGCMToken;

    @SerializedName("deviceIdentifier")
    private final String deviceIdentifier;

    @SerializedName("deviceName")
    private final String deviceName;

    @SerializedName("deviceToken")
    private final String deviceToken;

    @SerializedName("digits")
    private final Integer digits;

    @SerializedName("id")
    private final String id;

    @SerializedName(TypedValues.CycleType.S_WAVE_PERIOD)
    private final Integer period;

    @SerializedName("privateKey")
    private final String privateKey;

    @SerializedName("secret")
    private final String secret;

    @SerializedName("userId")
    private final String userId;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ParcelableEnrollment> CREATOR = new Parcelable.Creator<ParcelableEnrollment>() { // from class: com.moneyfarm.data.network.model.ParcelableEnrollment$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableEnrollment createFromParcel(Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new ParcelableEnrollment(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableEnrollment[] newArray(int size) {
            return new ParcelableEnrollment[size];
        }
    };
    private static final Gson JSON = new GsonBuilder().create();

    @SerialName("algorithm")
    private static /* synthetic */ void getAlgorithm$annotations() {
    }

    @SerialName("deviceGCMToken")
    private static /* synthetic */ void getDeviceGCMToken$annotations() {
    }

    @SerialName("deviceIdentifier")
    private static /* synthetic */ void getDeviceIdentifier$annotations() {
    }

    @SerialName("deviceName")
    private static /* synthetic */ void getDeviceName$annotations() {
    }

    @SerialName("deviceToken")
    private static /* synthetic */ void getDeviceToken$annotations() {
    }

    @SerialName("digits")
    private static /* synthetic */ void getDigits$annotations() {
    }

    @SerialName("id")
    private static /* synthetic */ void getId$annotations() {
    }

    @SerialName(TypedValues.CycleType.S_WAVE_PERIOD)
    private static /* synthetic */ void getPeriod$annotations() {
    }

    @SerialName("privateKey")
    private static /* synthetic */ void getPrivateKey$annotations() {
    }

    @SerialName("secret")
    private static /* synthetic */ void getSecret$annotations() {
    }

    @SerialName("userId")
    private static /* synthetic */ void getUserId$annotations() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public /* synthetic */ ParcelableEnrollment(int i, String str, String str2, Integer num, Integer num2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, SerializationConstructorMarker serializationConstructorMarker) {
        if (2047 != (i & 2047)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2047, ParcelableEnrollment$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.userId = str2;
        this.period = num;
        this.digits = num2;
        this.algorithm = str3;
        this.secret = str4;
        this.deviceIdentifier = str5;
        this.deviceName = str6;
        this.deviceGCMToken = str7;
        this.deviceToken = str8;
        this.privateKey = str9;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(ParcelableEnrollment self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.userId);
        output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.period);
        output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.digits);
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.algorithm);
        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.secret);
        output.encodeStringElement(serialDesc, 6, self.deviceIdentifier);
        output.encodeStringElement(serialDesc, 7, self.deviceName);
        output.encodeStringElement(serialDesc, 8, self.deviceGCMToken);
        output.encodeStringElement(serialDesc, 9, self.deviceToken);
        output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.privateKey);
    }

    public ParcelableEnrollment(Enrollment enrollment) {
        Intrinsics.checkNotNullParameter(enrollment, "enrollment");
        String userId = enrollment.getUserId();
        Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
        this.userId = userId;
        this.period = enrollment.getPeriod();
        this.digits = enrollment.getDigits();
        this.algorithm = enrollment.getAlgorithm();
        this.secret = enrollment.getSecret();
        String id = enrollment.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        this.id = id;
        String deviceIdentifier = enrollment.getDeviceIdentifier();
        Intrinsics.checkNotNullExpressionValue(deviceIdentifier, "getDeviceIdentifier(...)");
        this.deviceIdentifier = deviceIdentifier;
        String deviceName = enrollment.getDeviceName();
        Intrinsics.checkNotNullExpressionValue(deviceName, "getDeviceName(...)");
        this.deviceName = deviceName;
        String deviceGCMToken = enrollment.getDeviceGCMToken();
        Intrinsics.checkNotNullExpressionValue(deviceGCMToken, "getNotificationToken(...)");
        this.deviceGCMToken = deviceGCMToken;
        String deviceToken = enrollment.getDeviceToken();
        Intrinsics.checkNotNullExpressionValue(deviceToken, "getDeviceToken(...)");
        this.deviceToken = deviceToken;
        this.privateKey = Base64.encodeToString(enrollment.getSigningKey().getEncoded(), 0);
    }

    @Override // com.auth0.android.guardian.sdk.Enrollment
    public String getId() {
        return this.id;
    }

    @Override // com.auth0.android.guardian.sdk.Enrollment
    public String getUserId() {
        return this.userId;
    }

    @Override // com.auth0.android.guardian.sdk.Enrollment
    public Integer getPeriod() {
        return this.period;
    }

    @Override // com.auth0.android.guardian.sdk.Enrollment
    public Integer getDigits() {
        return this.digits;
    }

    @Override // com.auth0.android.guardian.sdk.Enrollment
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // com.auth0.android.guardian.sdk.Enrollment
    public String getSecret() {
        return this.secret;
    }

    @Override // com.auth0.android.guardian.sdk.Enrollment
    public String getDeviceIdentifier() {
        return this.deviceIdentifier;
    }

    @Override // com.auth0.android.guardian.sdk.Enrollment
    public String getDeviceName() {
        return this.deviceName;
    }

    @Override // com.auth0.android.guardian.sdk.Enrollment
    /* renamed from: getNotificationToken, reason: from getter */
    public String getDeviceGCMToken() {
        return this.deviceGCMToken;
    }

    @Override // com.auth0.android.guardian.sdk.Enrollment
    public String getDeviceToken() {
        return this.deviceToken;
    }

    @Override // com.auth0.android.guardian.sdk.Enrollment
    public PrivateKey getSigningKey() {
        try {
            byte[] decode = Base64.decode(this.privateKey, 0);
            Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            Intrinsics.checkNotNullExpressionValue(keyFactory, "getInstance(...)");
            PrivateKey generatePrivate = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(decode));
            Intrinsics.checkNotNull(generatePrivate);
            return generatePrivate;
        } catch (NoSuchAlgorithmException unused) {
            throw new IllegalStateException("Invalid private key!");
        } catch (InvalidKeySpecException unused2) {
            throw new IllegalStateException("Invalid private key!");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ParcelableEnrollment(Parcel in) {
        Intrinsics.checkNotNullParameter(in, "in");
        String readString = in.readString();
        Intrinsics.checkNotNull(readString);
        this.id = readString;
        String readString2 = in.readString();
        Intrinsics.checkNotNull(readString2);
        this.userId = readString2;
        this.period = Integer.valueOf(in.readInt());
        this.digits = Integer.valueOf(in.readInt());
        this.algorithm = in.readString();
        this.secret = in.readString();
        String readString3 = in.readString();
        Intrinsics.checkNotNull(readString3);
        this.deviceIdentifier = readString3;
        String readString4 = in.readString();
        Intrinsics.checkNotNull(readString4);
        this.deviceName = readString4;
        String readString5 = in.readString();
        Intrinsics.checkNotNull(readString5);
        this.deviceGCMToken = readString5;
        String readString6 = in.readString();
        Intrinsics.checkNotNull(readString6);
        this.deviceToken = readString6;
        this.privateKey = in.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.userId);
        Integer num = this.period;
        Intrinsics.checkNotNull(num);
        dest.writeInt(num.intValue());
        Integer num2 = this.digits;
        Intrinsics.checkNotNull(num2);
        dest.writeInt(num2.intValue());
        dest.writeString(this.algorithm);
        dest.writeString(this.secret);
        dest.writeString(this.deviceIdentifier);
        dest.writeString(this.deviceName);
        dest.writeString(this.deviceGCMToken);
        dest.writeString(this.deviceToken);
        dest.writeString(this.privateKey);
    }

    public final String toJSON() {
        String json = JSON.toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* compiled from: ParcelableEnrollment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/data/network/model/ParcelableEnrollment$Companion;", "", "<init>", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lcom/moneyfarm/data/network/model/ParcelableEnrollment;", "fromJSON", "json", "", "JSON", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ParcelableEnrollment> serializer() {
            return ParcelableEnrollment$$serializer.INSTANCE;
        }

        public final ParcelableEnrollment fromJSON(String json) {
            Object fromJson = ParcelableEnrollment.JSON.fromJson(json, (Class<Object>) ParcelableEnrollment.class);
            Intrinsics.checkNotNullExpressionValue(fromJson, "fromJson(...)");
            return (ParcelableEnrollment) fromJson;
        }
    }
}
