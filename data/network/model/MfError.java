package com.moneyfarm.data.network.model;

import android.os.OperationCanceledException;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.salesforce.marketingcloud.push.g;
import io.sentry.protocol.Response;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.net.BindException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonNames;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.Buffer;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import retrofit2.Call;
import retrofit2.Converter;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: MfError.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 F2\u00020\u0001:\u0003EFGB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0013\b\u0012\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0005B\u0087\u0001\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0002\u0010\u0018J\b\u0010<\u001a\u00020\tH\u0016J%\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0001¢\u0006\u0002\bDR&\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR&\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR0\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010&\u0012\u0004\b!\u0010\u0003\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010,\"\u0004\b0\u0010.R&\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001b\"\u0004\b7\u0010\u001dR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006H"}, d2 = {"Lcom/moneyfarm/data/network/model/MfError;", "", "<init>", "()V", "from", "(Lcom/moneyfarm/data/network/model/MfError;)V", "seen0", "", "error", "", "errorDescription", "errorDetails", "", "type", "Lcom/moneyfarm/data/network/model/MfError$TYPE;", "statusCode", "errorLine", "errorsDescriptions", "mfaToken", "mfaAuthenticators", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;[Lcom/moneyfarm/data/network/model/MfError;Lcom/moneyfarm/data/network/model/MfError$TYPE;II[Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getError$annotations", "getError", "()Ljava/lang/String;", "setError", "(Ljava/lang/String;)V", "getErrorDescription$annotations", "getErrorDescription", "setErrorDescription", "getErrorDetails$annotations", "getErrorDetails", "()[Lcom/moneyfarm/data/network/model/MfError;", "setErrorDetails", "([Lcom/moneyfarm/data/network/model/MfError;)V", "[Lcom/moneyfarm/data/network/model/MfError;", "getType", "()Lcom/moneyfarm/data/network/model/MfError$TYPE;", "setType", "(Lcom/moneyfarm/data/network/model/MfError$TYPE;)V", "getStatusCode", "()I", "setStatusCode", "(I)V", "getErrorLine", "setErrorLine", "getErrorsDescriptions", "()[Ljava/lang/String;", "setErrorsDescriptions", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "getMfaToken", "setMfaToken", "getMfaAuthenticators", "()Ljava/util/List;", "setMfaAuthenticators", "(Ljava/util/List;)V", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", CredentialProviderBaseController.TYPE_TAG, "Companion", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class MfError {
    private static final Converter<ResponseBody, MfError> CONVERTER;
    private static final String PASSWORD = "\"password\":";

    @SerializedName("error")
    private String error;

    @SerializedName(alternate = {"errorDescription", "errorMessage"}, value = "error_description")
    private String errorDescription;

    @SerializedName("error_details")
    private MfError[] errorDetails;
    private int errorLine;
    private String[] errorsDescriptions;
    private List<Auth0Authenticator> mfaAuthenticators;
    private String mfaToken;
    private int statusCode;
    private TYPE type;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.network.model.MfError$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = MfError._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.network.model.MfError$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = MfError._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.network.model.MfError$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = MfError._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.network.model.MfError$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$4;
            _childSerializers$_anonymous_$4 = MfError._childSerializers$_anonymous_$4();
            return _childSerializers$_anonymous_$4;
        }
    })};

    public /* synthetic */ MfError(MfError mfError, DefaultConstructorMarker defaultConstructorMarker) {
        this(mfError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ReferenceArraySerializer(Reflection.getOrCreateKotlinClass(MfError.class), BuiltinSerializersKt.getNullable(MfError$$serializer.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return EnumsKt.createSimpleEnumSerializer("com.moneyfarm.data.network.model.MfError.TYPE", TYPE.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ReferenceArraySerializer(Reflection.getOrCreateKotlinClass(String.class), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(Auth0Authenticator$$serializer.INSTANCE);
    }

    @SerialName("error")
    public static /* synthetic */ void getError$annotations() {
    }

    @JsonNames(names = {"error_description", "errorDescription", "errorMessage"})
    public static /* synthetic */ void getErrorDescription$annotations() {
    }

    @SerialName("error_details")
    public static /* synthetic */ void getErrorDetails$annotations() {
    }

    public /* synthetic */ MfError(int i, String str, String str2, MfError[] mfErrorArr, TYPE type, int i2, int i3, String[] strArr, String str3, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.error = null;
        } else {
            this.error = str;
        }
        if ((i & 2) == 0) {
            this.errorDescription = null;
        } else {
            this.errorDescription = str2;
        }
        if ((i & 4) == 0) {
            this.errorDetails = null;
        } else {
            this.errorDetails = mfErrorArr;
        }
        if ((i & 8) == 0) {
            this.type = TYPE.UNDEFINED;
        } else {
            this.type = type;
        }
        if ((i & 16) == 0) {
            this.statusCode = 0;
        } else {
            this.statusCode = i2;
        }
        if ((i & 32) == 0) {
            this.errorLine = 0;
        } else {
            this.errorLine = i3;
        }
        if ((i & 64) == 0) {
            this.errorsDescriptions = null;
        } else {
            this.errorsDescriptions = strArr;
        }
        if ((i & 128) == 0) {
            this.mfaToken = null;
        } else {
            this.mfaToken = str3;
        }
        if ((i & 256) == 0) {
            this.mfaAuthenticators = null;
        } else {
            this.mfaAuthenticators = list;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(MfError self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.error != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.error);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.errorDescription != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.errorDescription);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.errorDetails != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.errorDetails);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.type != TYPE.UNDEFINED) {
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.type);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.statusCode != 0) {
            output.encodeIntElement(serialDesc, 4, self.statusCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.errorLine != 0) {
            output.encodeIntElement(serialDesc, 5, self.errorLine);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.errorsDescriptions != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.errorsDescriptions);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.mfaToken != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.mfaToken);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.mfaAuthenticators == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.mfaAuthenticators);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MfError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/data/network/model/MfError$TYPE;", "", "<init>", "(Ljava/lang/String;I)V", "UNDEFINED", "AlreadyRegistered", "ApplicationError", "AuthenticationFailed", "BadRequest", "TooManyAttempts", "Canceled", "ConnectionError", "DeveloperError", "EmailValidationFailed", "InvalidPromoCode", "InvalidUser", "InternalServerError", "MfaRequired", "NotFound", "Offline", "ParsingError", "PasswordResetRequiredNoRecentLogin", "PasswordResetRequiredDataBreach", "PasswordResetRequired", "RequestTimeout", "ServerMaintenance", "SuspiciousSignup", "UnexpectedAuthenticationError", "UnknownServerError", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class TYPE {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TYPE[] $VALUES;
        public static final TYPE UNDEFINED = new TYPE("UNDEFINED", 0);
        public static final TYPE AlreadyRegistered = new TYPE("AlreadyRegistered", 1);
        public static final TYPE ApplicationError = new TYPE("ApplicationError", 2);
        public static final TYPE AuthenticationFailed = new TYPE("AuthenticationFailed", 3);
        public static final TYPE BadRequest = new TYPE("BadRequest", 4);
        public static final TYPE TooManyAttempts = new TYPE("TooManyAttempts", 5);
        public static final TYPE Canceled = new TYPE("Canceled", 6);
        public static final TYPE ConnectionError = new TYPE("ConnectionError", 7);
        public static final TYPE DeveloperError = new TYPE("DeveloperError", 8);
        public static final TYPE EmailValidationFailed = new TYPE("EmailValidationFailed", 9);
        public static final TYPE InvalidPromoCode = new TYPE("InvalidPromoCode", 10);
        public static final TYPE InvalidUser = new TYPE("InvalidUser", 11);
        public static final TYPE InternalServerError = new TYPE("InternalServerError", 12);
        public static final TYPE MfaRequired = new TYPE("MfaRequired", 13);
        public static final TYPE NotFound = new TYPE("NotFound", 14);
        public static final TYPE Offline = new TYPE("Offline", 15);
        public static final TYPE ParsingError = new TYPE("ParsingError", 16);
        public static final TYPE PasswordResetRequiredNoRecentLogin = new TYPE("PasswordResetRequiredNoRecentLogin", 17);
        public static final TYPE PasswordResetRequiredDataBreach = new TYPE("PasswordResetRequiredDataBreach", 18);
        public static final TYPE PasswordResetRequired = new TYPE("PasswordResetRequired", 19);
        public static final TYPE RequestTimeout = new TYPE("RequestTimeout", 20);
        public static final TYPE ServerMaintenance = new TYPE("ServerMaintenance", 21);
        public static final TYPE SuspiciousSignup = new TYPE("SuspiciousSignup", 22);
        public static final TYPE UnexpectedAuthenticationError = new TYPE("UnexpectedAuthenticationError", 23);
        public static final TYPE UnknownServerError = new TYPE("UnknownServerError", 24);

        private static final /* synthetic */ TYPE[] $values() {
            return new TYPE[]{UNDEFINED, AlreadyRegistered, ApplicationError, AuthenticationFailed, BadRequest, TooManyAttempts, Canceled, ConnectionError, DeveloperError, EmailValidationFailed, InvalidPromoCode, InvalidUser, InternalServerError, MfaRequired, NotFound, Offline, ParsingError, PasswordResetRequiredNoRecentLogin, PasswordResetRequiredDataBreach, PasswordResetRequired, RequestTimeout, ServerMaintenance, SuspiciousSignup, UnexpectedAuthenticationError, UnknownServerError};
        }

        public static EnumEntries<TYPE> getEntries() {
            return $ENTRIES;
        }

        public static TYPE valueOf(String str) {
            return (TYPE) Enum.valueOf(TYPE.class, str);
        }

        public static TYPE[] values() {
            return (TYPE[]) $VALUES.clone();
        }

        private TYPE(String str, int i) {
        }

        static {
            TYPE[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final String getError() {
        return this.error;
    }

    public final void setError(String str) {
        this.error = str;
    }

    public final String getErrorDescription() {
        return this.errorDescription;
    }

    public final void setErrorDescription(String str) {
        this.errorDescription = str;
    }

    public final MfError[] getErrorDetails() {
        return this.errorDetails;
    }

    public final void setErrorDetails(MfError[] mfErrorArr) {
        this.errorDetails = mfErrorArr;
    }

    public final TYPE getType() {
        return this.type;
    }

    public final void setType(TYPE type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.type = type;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final int getErrorLine() {
        return this.errorLine;
    }

    public final void setErrorLine(int i) {
        this.errorLine = i;
    }

    public final String[] getErrorsDescriptions() {
        return this.errorsDescriptions;
    }

    public final void setErrorsDescriptions(String[] strArr) {
        this.errorsDescriptions = strArr;
    }

    public final String getMfaToken() {
        return this.mfaToken;
    }

    public final void setMfaToken(String str) {
        this.mfaToken = str;
    }

    public final List<Auth0Authenticator> getMfaAuthenticators() {
        return this.mfaAuthenticators;
    }

    public final void setMfaAuthenticators(List<Auth0Authenticator> list) {
        this.mfaAuthenticators = list;
    }

    public MfError() {
        this.type = TYPE.UNDEFINED;
    }

    private MfError(MfError mfError) {
        this.type = TYPE.UNDEFINED;
        if (mfError == null) {
            return;
        }
        this.statusCode = mfError.statusCode;
        this.error = mfError.error;
        this.errorDescription = mfError.errorDescription;
        this.errorDetails = mfError.errorDetails;
        this.errorsDescriptions = mfError.errorsDescriptions;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MfError\nerror: ");
        sb.append(this.error);
        sb.append("\nerrorDescription: ");
        sb.append(this.errorDescription);
        sb.append(StringUtils.LF);
        MfError[] mfErrorArr = this.errorDetails;
        int i = 0;
        if (mfErrorArr == null || mfErrorArr.length == 0) {
            sb.append("errorDetails: NONE\n");
        } else {
            int length = mfErrorArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                MfError mfError = mfErrorArr[i2];
                sb.append("errorDetails[" + i3 + "] -> ");
                sb.append(String.valueOf(mfError));
                sb.append(StringUtils.LF);
                i2++;
                i3++;
            }
        }
        sb.append("type: ");
        sb.append(this.type);
        sb.append("\nstatusCode: ");
        sb.append(this.statusCode);
        sb.append("\nerrorLine: ");
        sb.append(this.errorLine);
        sb.append(StringUtils.LF);
        String[] strArr = this.errorsDescriptions;
        if (strArr == null || strArr.length == 0) {
            sb.append("errorsDescriptions: NONE\n");
        } else {
            int length2 = strArr.length;
            int i4 = 0;
            while (i < length2) {
                String str = strArr[i];
                sb.append("errorsDescriptions[" + i4 + "] -> ");
                sb.append(str);
                sb.append(StringUtils.LF);
                i++;
                i4++;
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* compiled from: MfError.kt */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\u0007J\b\u0010\n\u001a\u00020\u0007H\u0002J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u001c\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J3\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0015H\u0002¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0002J\u0012\u0010\u0018\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u001c\u0010\u0019\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u001c\u0010\u001a\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u001c\u0010\u001b\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u001c\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0012\u0010\u001d\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u001c\u0010\u001e\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u001f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u001a\u0010 \u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u001c\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u000f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$J8\u0010&\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010'\"\u0004\b\u0001\u0010(2\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H'\u0018\u00010*2\u0010\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H(\u0018\u00010,J\u0012\u0010&\u001a\u0004\u0018\u00010\u00072\b\u0010-\u001a\u0004\u0018\u00010.JB\u0010&\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010'\"\u0004\b\u0001\u0010(2\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H'\u0018\u00010*2\u0010\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H(\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010.J*\u0010/\u001a\u00020\u0007\"\u0004\b\u0000\u0010'2\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H'\u0018\u00010*2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002J8\u00100\u001a\u00020\u0007\"\u0004\b\u0000\u0010'\"\u0004\b\u0001\u0010(2\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H'\u0018\u00010*2\u0010\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H(\u0018\u00010,H\u0002J\u0012\u00101\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u00010\u000fH\u0002J6\u00103\u001a\u00020\u000f\"\u0004\b\u0000\u0010'2\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H'\u0018\u00010*2\b\b\u0002\u00104\u001a\u0002052\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u000fH\u0002J \u00103\u001a\u00020\u000f\"\u0004\b\u0000\u0010'2\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H'\u0018\u00010*H\u0002J \u00107\u001a\u00020\u000f\"\u0004\b\u0000\u0010'2\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H'\u0018\u00010*H\u0002J\u0012\u00109\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u00010;H\u0002J\u0012\u0010<\u001a\u00020\u000f2\b\u00106\u001a\u0004\u0018\u00010\u0006H\u0002J*\u00103\u001a\u00020\u000f\"\u0004\b\u0000\u0010'2\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H'\u0018\u00010*2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002J\u0010\u0010=\u001a\u00020.2\b\u0010>\u001a\u0004\u0018\u00010\u0007J\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070@R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003R\u000e\u00108\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/moneyfarm/data/network/model/MfError$Companion;", "", "<init>", "()V", "CONVERTER", "Lretrofit2/Converter;", "Lokhttp3/ResponseBody;", "Lcom/moneyfarm/data/network/model/MfError;", "getCONVERTER$annotations", "get", "undefined", "buildApplicationError", "errorLine", "", "errorDescription", "", "buildDeveloperError", "authenticationFailed", "parsedError", "badRequest", "errorsDescriptions", "", "(Lcom/moneyfarm/data/network/model/MfError;Ljava/lang/String;[Ljava/lang/String;)Lcom/moneyfarm/data/network/model/MfError;", "canceled", "connectionError", "internalServerError", "notFound", "invalidUser", "offline", "requestTimeout", "serverMaintenance", "parsingError", "unknownServerError", "mfaRequiredError", "token", "authenticators", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "parse", ExifInterface.GPS_DIRECTION_TRUE, "U", NotificationCompat.CATEGORY_CALL, "Lretrofit2/Call;", Response.TYPE, "Lretrofit2/Response;", g.g, "", "mapResponseError", "errorFromStatusCode", "requestUrl", "callEndpoint", "requestToString", "withBody", "", "responseBody", "bodyToString", "PASSWORD", "requestBodyToString", "requestBody", "Lokhttp3/RequestBody;", "responseBodyToString", "toThrowable", "error", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getCONVERTER$annotations() {
        }

        private Companion() {
        }

        public final KSerializer<MfError> serializer() {
            return MfError$$serializer.INSTANCE;
        }

        public final MfError get() {
            return undefined();
        }

        private final MfError undefined() {
            MfError mfError = new MfError();
            mfError.setType(TYPE.UNDEFINED);
            return mfError;
        }

        public final MfError buildApplicationError(int errorLine, String errorDescription) {
            MfError mfError = new MfError();
            mfError.setType(TYPE.ApplicationError);
            mfError.setErrorLine(errorLine);
            mfError.setErrorDescription(errorDescription);
            return mfError;
        }

        public final MfError buildDeveloperError(int errorLine, String errorDescription) {
            MfError mfError = new MfError();
            mfError.setType(TYPE.DeveloperError);
            mfError.setErrorLine(errorLine);
            mfError.setErrorDescription(errorDescription);
            return mfError;
        }

        private final MfError authenticationFailed(MfError parsedError, String errorDescription) {
            MfError mfError = new MfError(parsedError, null);
            mfError.setType(TYPE.AuthenticationFailed);
            mfError.setErrorDescription(errorDescription);
            return mfError;
        }

        private final MfError badRequest(MfError parsedError, String errorDescription, String[] errorsDescriptions) {
            MfError mfError = new MfError(parsedError, null);
            mfError.setType(TYPE.BadRequest);
            mfError.setErrorDescription(errorDescription);
            mfError.setErrorsDescriptions(errorsDescriptions);
            return mfError;
        }

        private final MfError canceled() {
            MfError mfError = new MfError();
            mfError.setType(TYPE.Canceled);
            return mfError;
        }

        private final MfError connectionError(String errorDescription) {
            MfError mfError = new MfError();
            mfError.setType(TYPE.ConnectionError);
            mfError.setErrorDescription(errorDescription);
            return mfError;
        }

        private final MfError internalServerError(MfError parsedError, String errorDescription) {
            MfError mfError = new MfError(parsedError, null);
            mfError.setType(TYPE.InternalServerError);
            mfError.setErrorDescription(errorDescription);
            return mfError;
        }

        private final MfError notFound(MfError parsedError, String errorDescription) {
            MfError mfError = new MfError(parsedError, null);
            mfError.setType(TYPE.NotFound);
            mfError.setErrorDescription(errorDescription);
            return mfError;
        }

        private final MfError invalidUser(MfError parsedError, String errorDescription) {
            MfError mfError = new MfError(parsedError, null);
            mfError.setType(TYPE.InvalidUser);
            mfError.setErrorDescription(errorDescription);
            return mfError;
        }

        public final MfError offline(String errorDescription) {
            MfError mfError = new MfError();
            mfError.setType(TYPE.Offline);
            mfError.setErrorDescription(errorDescription);
            return mfError;
        }

        private final MfError requestTimeout(String errorDescription) {
            MfError mfError = new MfError();
            mfError.setType(TYPE.RequestTimeout);
            mfError.setErrorDescription(errorDescription);
            return mfError;
        }

        private final MfError serverMaintenance(MfError parsedError, String errorDescription) {
            MfError mfError = new MfError(parsedError, null);
            mfError.setType(TYPE.ServerMaintenance);
            mfError.setErrorDescription(errorDescription);
            return mfError;
        }

        public final MfError parsingError(String errorDescription) {
            MfError mfError = new MfError();
            mfError.setType(TYPE.ParsingError);
            mfError.setErrorDescription(errorDescription);
            return mfError;
        }

        public final MfError unknownServerError(MfError parsedError, String errorDescription) {
            MfError mfError = new MfError(parsedError, null);
            mfError.setType(TYPE.UnknownServerError);
            mfError.setErrorDescription(errorDescription);
            return mfError;
        }

        public final MfError mfaRequiredError(String token, List<Auth0Authenticator> authenticators) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(authenticators, "authenticators");
            MfError mfError = new MfError();
            mfError.setType(TYPE.MfaRequired);
            mfError.setMfaToken(token);
            mfError.setMfaAuthenticators(authenticators);
            return mfError;
        }

        public final <T, U> MfError parse(Call<T> call, retrofit2.Response<U> response) {
            return parse(call, response, null);
        }

        public final MfError parse(Throwable t) {
            return parse(null, null, t);
        }

        public final <T, U> MfError parse(Call<T> call, retrofit2.Response<U> response, Throwable t) {
            if (response == null) {
                return mapResponseError(call, t);
            }
            if (!response.isSuccessful()) {
                return errorFromStatusCode(call, response);
            }
            if (t != null) {
                return mapResponseError(call, t);
            }
            return null;
        }

        private final <T> MfError mapResponseError(Call<T> call, Throwable t) {
            String requestToString = requestToString(call, t);
            if (t != null) {
                if (t instanceof JsonSyntaxException) {
                    return parsingError(requestToString);
                }
                if ((t instanceof OperationCanceledException) || (t instanceof androidx.core.os.OperationCanceledException)) {
                    return canceled();
                }
                if ((t instanceof UnknownHostException) || (t instanceof BindException) || (t instanceof ConnectException) || (t instanceof HttpRetryException) || (t instanceof NoRouteToHostException) || (t instanceof PortUnreachableException) || (t instanceof SocketException) || (t instanceof UnknownServiceException)) {
                    return offline(requestToString);
                }
                if (t instanceof SocketTimeoutException) {
                    return requestTimeout(requestToString);
                }
                return connectionError(requestToString);
            }
            return unknownServerError(null, requestToString);
        }

        private final <T, U> MfError errorFromStatusCode(Call<T> call, retrofit2.Response<U> response) {
            List list;
            MfError mfError = null;
            String responseBodyToString = responseBodyToString(response != null ? response.errorBody() : null);
            try {
                mfError = (MfError) MfError.CONVERTER.convert(ResponseBody.INSTANCE.create(responseBodyToString, (MediaType) null));
            } catch (Exception unused) {
            }
            if (mfError == null) {
                mfError = new MfError();
            }
            mfError.setStatusCode(response != null ? response.code() : 0);
            if (mfError.getStatusCode() == 400) {
                String requestToString = requestToString(call, true, responseBodyToString);
                Object[] plus = ArraysKt.plus(new String[0], mfError.getErrorDescription());
                String[] errorsDescriptions = mfError.getErrorsDescriptions();
                return badRequest(mfError, requestToString, (String[]) ArraysKt.plus(plus, (errorsDescriptions == null || (list = ArraysKt.toList(errorsDescriptions)) == null) ? new ArrayList() : list));
            }
            if (mfError.getStatusCode() == 401) {
                return authenticationFailed(mfError, requestToString(call));
            }
            if (mfError.getStatusCode() == 403 && Intrinsics.areEqual(requestToString(call), requestUrl("auth"))) {
                return invalidUser(mfError, requestToString(call));
            }
            if (mfError.getStatusCode() == 404) {
                return notFound(mfError, requestToString(call));
            }
            if (mfError.getStatusCode() == 503) {
                return serverMaintenance(mfError, requestToString(call));
            }
            int statusCode = mfError.getStatusCode();
            return (500 > statusCode || statusCode >= 600) ? unknownServerError(mfError, requestToString(call)) : internalServerError(mfError, requestToString(call, true, responseBodyToString));
        }

        private final String requestUrl(String callEndpoint) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%s%s", Arrays.copyOf(new Object[]{"https://api.moneyfarm.com/", callEndpoint}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        static /* synthetic */ String requestToString$default(Companion companion, Call call, boolean z, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            return companion.requestToString(call, z, str);
        }

        private final <T> String requestToString(Call<T> call, boolean withBody, String responseBody) {
            if (withBody) {
                return requestToString(call) + "\n\nPayload: " + bodyToString(call) + "\n\nResponse: " + responseBody;
            }
            return requestToString(call);
        }

        private final <T> String requestToString(Call<T> call) {
            Request request;
            HttpUrl url;
            String url2;
            return (call == null || (request = call.request()) == null || (url = request.url()) == null || (url2 = url.getUrl()) == null) ? "" : url2;
        }

        private final <T> String bodyToString(Call<T> call) {
            Request request;
            return requestBodyToString((call == null || (request = call.request()) == null) ? null : request.body());
        }

        private final String requestBodyToString(RequestBody requestBody) {
            if (requestBody == null) {
                return "";
            }
            try {
                Buffer buffer = new Buffer();
                requestBody.writeTo(buffer);
                String readUtf8 = buffer.readUtf8();
                if (!StringsKt.contains$default((CharSequence) readUtf8, (CharSequence) MfError.PASSWORD, false, 2, (Object) null)) {
                    return readUtf8;
                }
                int indexOf$default = StringsKt.indexOf$default((CharSequence) readUtf8, "\"", StringsKt.indexOf$default((CharSequence) readUtf8, MfError.PASSWORD, 0, false, 6, (Object) null) + 11, false, 4, (Object) null) + 1;
                return StringsKt.replaceRange((CharSequence) readUtf8, indexOf$default, StringsKt.indexOf$default((CharSequence) readUtf8, "\"", indexOf$default, false, 4, (Object) null), (CharSequence) "***").toString();
            } catch (IOException e) {
                e.printStackTrace();
                return "";
            }
        }

        private final String responseBodyToString(ResponseBody responseBody) {
            if (responseBody == null) {
                return "";
            }
            try {
                return responseBody.string();
            } catch (IOException e) {
                e.printStackTrace();
                return "";
            }
        }

        private final <T> String requestToString(Call<T> call, Throwable t) {
            String str;
            Request request;
            HttpUrl url;
            String str2 = "N.A.";
            if (call == null || (request = call.request()) == null || (url = request.url()) == null || (str = url.getUrl()) == null) {
                str = "N.A.";
            }
            if (t != null) {
                str2 = ExceptionUtils.getStackTrace(t);
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("Call: %s\nStackTrace: %s", Arrays.copyOf(new Object[]{str, str2}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public final Throwable toThrowable(MfError error) {
            if (error == null) {
                return new Exception("Unknown MfError");
            }
            return new Exception(error.toString());
        }
    }

    static {
        Converter responseBodyConverter = GsonConverterFactory.create().responseBodyConverter(MfError.class, new Annotation[0], null);
        Intrinsics.checkNotNull(responseBodyConverter, "null cannot be cast to non-null type retrofit2.Converter<okhttp3.ResponseBody, com.moneyfarm.data.network.model.MfError>");
        CONVERTER = responseBodyConverter;
    }
}
