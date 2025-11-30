package com.moneyfarm.data.network.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: MfAuth0Utils.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010¨\u0006)"}, d2 = {"Lcom/moneyfarm/data/network/model/Auth0Challenge;", "Ljava/io/Serializable;", "type", "", "oobCode", "bindingMethod", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "()V", "getType", "()Ljava/lang/String;", "getOobCode$annotations", "getOobCode", "getBindingMethod$annotations", "getBindingMethod", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class Auth0Challenge implements java.io.Serializable {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("binding_method")
    private final String bindingMethod;

    @SerializedName("oob_code")
    private final String oobCode;

    @SerializedName("challenge_type")
    private final String type;

    public static /* synthetic */ Auth0Challenge copy$default(Auth0Challenge auth0Challenge, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = auth0Challenge.type;
        }
        if ((i & 2) != 0) {
            str2 = auth0Challenge.oobCode;
        }
        if ((i & 4) != 0) {
            str3 = auth0Challenge.bindingMethod;
        }
        return auth0Challenge.copy(str, str2, str3);
    }

    @SerialName("binding_method")
    public static /* synthetic */ void getBindingMethod$annotations() {
    }

    @SerialName("oob_code")
    public static /* synthetic */ void getOobCode$annotations() {
    }

    @SerialName("challenge_type")
    public static /* synthetic */ void getType$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOobCode() {
        return this.oobCode;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBindingMethod() {
        return this.bindingMethod;
    }

    public final Auth0Challenge copy(String type, String oobCode, String bindingMethod) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(oobCode, "oobCode");
        Intrinsics.checkNotNullParameter(bindingMethod, "bindingMethod");
        return new Auth0Challenge(type, oobCode, bindingMethod);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Auth0Challenge)) {
            return false;
        }
        Auth0Challenge auth0Challenge = (Auth0Challenge) other;
        return Intrinsics.areEqual(this.type, auth0Challenge.type) && Intrinsics.areEqual(this.oobCode, auth0Challenge.oobCode) && Intrinsics.areEqual(this.bindingMethod, auth0Challenge.bindingMethod);
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.oobCode.hashCode()) * 31) + this.bindingMethod.hashCode();
    }

    public String toString() {
        return "Auth0Challenge(type=" + this.type + ", oobCode=" + this.oobCode + ", bindingMethod=" + this.bindingMethod + ")";
    }

    /* compiled from: MfAuth0Utils.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/network/model/Auth0Challenge$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/network/model/Auth0Challenge;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Auth0Challenge> serializer() {
            return Auth0Challenge$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Auth0Challenge(int i, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, Auth0Challenge$$serializer.INSTANCE.getDescriptor());
        }
        this.type = str;
        this.oobCode = str2;
        this.bindingMethod = str3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(Auth0Challenge self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.type);
        output.encodeStringElement(serialDesc, 1, self.oobCode);
        output.encodeStringElement(serialDesc, 2, self.bindingMethod);
    }

    public Auth0Challenge(String type, String oobCode, String bindingMethod) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(oobCode, "oobCode");
        Intrinsics.checkNotNullParameter(bindingMethod, "bindingMethod");
        this.type = type;
        this.oobCode = oobCode;
        this.bindingMethod = bindingMethod;
    }

    public final String getType() {
        return this.type;
    }

    public final String getOobCode() {
        return this.oobCode;
    }

    public final String getBindingMethod() {
        return this.bindingMethod;
    }
}
