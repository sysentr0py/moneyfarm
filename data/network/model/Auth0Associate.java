package com.moneyfarm.data.network.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: MfAuth0Utils.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000256BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bB]\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003JQ\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\rHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R$\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014R\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014¨\u00067"}, d2 = {"Lcom/moneyfarm/data/network/model/Auth0Associate;", "Ljava/io/Serializable;", "type", "", "barcodeUri", "bindingMethod", "recoveryCodes", "", "oobChannel", "oobCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "()V", "getType", "()Ljava/lang/String;", "getBarcodeUri$annotations", "getBarcodeUri", "getBindingMethod$annotations", "getBindingMethod", "getRecoveryCodes$annotations", "getRecoveryCodes", "()Ljava/util/List;", "getOobChannel$annotations", "getOobChannel", "getOobCode$annotations", "getOobCode", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class Auth0Associate implements java.io.Serializable {

    @SerializedName("barcode_uri")
    private final String barcodeUri;

    @SerializedName("binding_method")
    private final String bindingMethod;

    @SerializedName("oob_channel")
    private final String oobChannel;

    @SerializedName("oob_code")
    private final String oobCode;

    @SerializedName("recovery_codes")
    private final List<String> recoveryCodes;

    @SerializedName("authenticator_type")
    private final String type;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.network.model.Auth0Associate$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = Auth0Associate._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    public static /* synthetic */ Auth0Associate copy$default(Auth0Associate auth0Associate, String str, String str2, String str3, List list, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = auth0Associate.type;
        }
        if ((i & 2) != 0) {
            str2 = auth0Associate.barcodeUri;
        }
        if ((i & 4) != 0) {
            str3 = auth0Associate.bindingMethod;
        }
        if ((i & 8) != 0) {
            list = auth0Associate.recoveryCodes;
        }
        if ((i & 16) != 0) {
            str4 = auth0Associate.oobChannel;
        }
        if ((i & 32) != 0) {
            str5 = auth0Associate.oobCode;
        }
        String str6 = str4;
        String str7 = str5;
        return auth0Associate.copy(str, str2, str3, list, str6, str7);
    }

    @SerialName("barcode_uri")
    public static /* synthetic */ void getBarcodeUri$annotations() {
    }

    @SerialName("binding_method")
    public static /* synthetic */ void getBindingMethod$annotations() {
    }

    @SerialName("oob_channel")
    public static /* synthetic */ void getOobChannel$annotations() {
    }

    @SerialName("oob_code")
    public static /* synthetic */ void getOobCode$annotations() {
    }

    @SerialName("recovery_codes")
    public static /* synthetic */ void getRecoveryCodes$annotations() {
    }

    @SerialName("authenticator_type")
    public static /* synthetic */ void getType$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBarcodeUri() {
        return this.barcodeUri;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBindingMethod() {
        return this.bindingMethod;
    }

    public final List<String> component4() {
        return this.recoveryCodes;
    }

    /* renamed from: component5, reason: from getter */
    public final String getOobChannel() {
        return this.oobChannel;
    }

    /* renamed from: component6, reason: from getter */
    public final String getOobCode() {
        return this.oobCode;
    }

    public final Auth0Associate copy(String type, String barcodeUri, String bindingMethod, List<String> recoveryCodes, String oobChannel, String oobCode) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(oobChannel, "oobChannel");
        Intrinsics.checkNotNullParameter(oobCode, "oobCode");
        return new Auth0Associate(type, barcodeUri, bindingMethod, recoveryCodes, oobChannel, oobCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Auth0Associate)) {
            return false;
        }
        Auth0Associate auth0Associate = (Auth0Associate) other;
        return Intrinsics.areEqual(this.type, auth0Associate.type) && Intrinsics.areEqual(this.barcodeUri, auth0Associate.barcodeUri) && Intrinsics.areEqual(this.bindingMethod, auth0Associate.bindingMethod) && Intrinsics.areEqual(this.recoveryCodes, auth0Associate.recoveryCodes) && Intrinsics.areEqual(this.oobChannel, auth0Associate.oobChannel) && Intrinsics.areEqual(this.oobCode, auth0Associate.oobCode);
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        String str = this.barcodeUri;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bindingMethod;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.recoveryCodes;
        return ((((hashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.oobChannel.hashCode()) * 31) + this.oobCode.hashCode();
    }

    public String toString() {
        return "Auth0Associate(type=" + this.type + ", barcodeUri=" + this.barcodeUri + ", bindingMethod=" + this.bindingMethod + ", recoveryCodes=" + this.recoveryCodes + ", oobChannel=" + this.oobChannel + ", oobCode=" + this.oobCode + ")";
    }

    /* compiled from: MfAuth0Utils.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/network/model/Auth0Associate$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/network/model/Auth0Associate;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Auth0Associate> serializer() {
            return Auth0Associate$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Auth0Associate(int i, String str, String str2, String str3, List list, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, Auth0Associate$$serializer.INSTANCE.getDescriptor());
        }
        this.type = str;
        this.barcodeUri = str2;
        this.bindingMethod = str3;
        this.recoveryCodes = list;
        this.oobChannel = str4;
        this.oobCode = str5;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(Auth0Associate self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.type);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.barcodeUri);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.bindingMethod);
        output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.recoveryCodes);
        output.encodeStringElement(serialDesc, 4, self.oobChannel);
        output.encodeStringElement(serialDesc, 5, self.oobCode);
    }

    public Auth0Associate(String type, String str, String str2, List<String> list, String oobChannel, String oobCode) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(oobChannel, "oobChannel");
        Intrinsics.checkNotNullParameter(oobCode, "oobCode");
        this.type = type;
        this.barcodeUri = str;
        this.bindingMethod = str2;
        this.recoveryCodes = list;
        this.oobChannel = oobChannel;
        this.oobCode = oobCode;
    }

    public final String getType() {
        return this.type;
    }

    public final String getBarcodeUri() {
        return this.barcodeUri;
    }

    public final String getBindingMethod() {
        return this.bindingMethod;
    }

    public final List<String> getRecoveryCodes() {
        return this.recoveryCodes;
    }

    public final String getOobChannel() {
        return this.oobChannel;
    }

    public final String getOobCode() {
        return this.oobCode;
    }
}
