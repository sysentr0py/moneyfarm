package com.moneyfarm.data.legacy;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.legacy.SIPPTransferIn;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import defpackage.read;
import io.sentry.SentryLockReason;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.apache.commons.lang3.ArrayUtils;

/* compiled from: SIPPTransferIn.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u0091\u00012\u00020\u0001:\f\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bá\u0001\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b\u0012\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0002\u0010\u001fJ\b\u0010F\u001a\u0004\u0018\u00010HJ\b\u0010L\u001a\u0004\u0018\u00010MJ\u0010\u0010j\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010\u0017J\u000e\u0010m\u001a\u00020k2\u0006\u0010l\u001a\u00020\u0019J\u0010\u0010n\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010\u0017J\u000e\u0010o\u001a\u00020k2\u0006\u0010l\u001a\u00020\u0019J\b\u0010p\u001a\u0004\u0018\u00010\u0007J\b\u0010q\u001a\u0004\u0018\u00010\u0007J\b\u0010r\u001a\u0004\u0018\u00010\u0007J\b\u0010s\u001a\u0004\u0018\u00010\u0007J\b\u0010t\u001a\u00020kH\u0002J\u0006\u0010u\u001a\u00020kJ\u0006\u0010v\u001a\u00020kJ\u001a\u0010w\u001a\u00020k2\u0006\u0010x\u001a\u00020\u00072\b\u0010l\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010y\u001a\u0004\u0018\u00010\u0007J\u0010\u0010z\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010\u0007J\b\u0010{\u001a\u0004\u0018\u00010\u0007J\u0010\u0010|\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010\u0007J\b\u0010}\u001a\u0004\u0018\u00010\u0007J\u0010\u0010~\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010\u0007J\b\u0010\u007f\u001a\u0004\u0018\u00010\u0007J\u0011\u0010\u0080\u0001\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010\u0007J\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0007J\u0011\u0010\u0082\u0001\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010\u0007J\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0007J\u0011\u0010\u0084\u0001\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010\u0007J\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0007J\u0011\u0010\u0086\u0001\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010\u0007J\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0007J\u0011\u0010\u0088\u0001\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010\u0007J\u0015\u0010\u0089\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rJ,\u0010\u008a\u0001\u001a\u00020k2\u0007\u0010\u008b\u0001\u001a\u00020\u00002\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0001¢\u0006\u0003\b\u0090\u0001R&\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b \u0010\u0003\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R&\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b%\u0010\u0003\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R&\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b(\u0010\u0003\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R9\u0010\n\u001a\u0017\u0012\u0004\u0012\u00020\u0007\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b+\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b,\u0010\u0003\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R9\u0010\f\u001a\u0017\u0012\u0004\u0012\u00020\u0007\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b+\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b1\u0010\u0003\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R&\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b4\u0010\u0003\u001a\u0004\b5\u0010\"\"\u0004\b6\u0010$R&\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b7\u0010\u0003\u001a\u0004\b8\u0010\"\"\u0004\b9\u0010$R&\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b:\u0010\u0003\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010$R&\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b=\u0010\u0003\u001a\u0004\b>\u0010\"\"\u0004\b?\u0010$R&\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b@\u0010\u0003\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR&\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bE\u0010\u0003\u001a\u0004\bF\u0010\"\"\u0004\bG\u0010$R&\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bI\u0010\u0003\u001a\u0004\bJ\u0010\"\"\u0004\bK\u0010$R&\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bN\u0010\u0003\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0011\u0010S\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bT\u0010PR(\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010Z\u0012\u0004\bU\u0010\u0003\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0011\u0010[\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\\\u0010]R&\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b^\u0010\u0003\u001a\u0004\b_\u0010P\"\u0004\b`\u0010RR\u0011\u0010a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bb\u0010PR(\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010Z\u0012\u0004\bc\u0010\u0003\u001a\u0004\bd\u0010W\"\u0004\be\u0010YR\u0011\u0010f\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bf\u0010]R(\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010Z\u0012\u0004\bg\u0010\u0003\u001a\u0004\bh\u0010W\"\u0004\bi\u0010Y¨\u0006\u0097\u0001"}, d2 = {"Lcom/moneyfarm/data/legacy/SIPPTransferIn;", "", "<init>", "()V", "seen0", "", "id", "", TransferOnlyRoute.ARG_PROVIDER_ID, TransferOnlyRoute.ARG_PROVIDER_NAME, "providerFormattedAddress", "", "customProviderData", "", "pensionReference", "requestDate", TransferOnlyRoute.ARG_VALUATION_DATE, "expirationDate", "transferInSource", "Lcom/moneyfarm/data/legacy/SIPPTransferIn$TransferInSource;", "status", "supportedSubmissionType", "mPensionValue", "Ljava/math/BigDecimal;", "mFullTransfer", "", "mTransferValue", "mIsCrystallised", "hasBankruptcyOrder", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/legacy/SIPPTransferIn$TransferInSource;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/Boolean;Ljava/math/BigDecimal;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getProviderId$annotations", "getProviderId", "setProviderId", "getProviderName$annotations", "getProviderName", "setProviderName", "Lkotlinx/serialization/Contextual;", "getProviderFormattedAddress$annotations", "getProviderFormattedAddress", "()Ljava/util/Map;", "setProviderFormattedAddress", "(Ljava/util/Map;)V", "getCustomProviderData$annotations", "getCustomProviderData", "setCustomProviderData", "getPensionReference$annotations", "getPensionReference", "setPensionReference", "getRequestDate$annotations", "getRequestDate", "setRequestDate", "getValuationDate$annotations", "getValuationDate", "setValuationDate", "getExpirationDate$annotations", "getExpirationDate", "setExpirationDate", "getTransferInSource$annotations", "getTransferInSource", "()Lcom/moneyfarm/data/legacy/SIPPTransferIn$TransferInSource;", "setTransferInSource", "(Lcom/moneyfarm/data/legacy/SIPPTransferIn$TransferInSource;)V", "getStatus$annotations", "getStatus", "setStatus", "Lcom/moneyfarm/data/legacy/SIPPTransferIn$TransferInStatus;", "getSupportedSubmissionType$annotations", "getSupportedSubmissionType", "setSupportedSubmissionType", "getMethod", "Lcom/moneyfarm/data/legacy/SIPPTransferIn$TransferInMethod;", "getMPensionValue$annotations", "getMPensionValue", "()Ljava/math/BigDecimal;", "setMPensionValue", "(Ljava/math/BigDecimal;)V", "pensionValue", "getPensionValue", "getMFullTransfer$annotations", "getMFullTransfer", "()Ljava/lang/Boolean;", "setMFullTransfer", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "fullTransfer", "getFullTransfer", "()Z", "getMTransferValue$annotations", "getMTransferValue", "setMTransferValue", "transferValue", "getTransferValue", "getMIsCrystallised$annotations", "getMIsCrystallised", "setMIsCrystallised", "isCrystallised", "getHasBankruptcyOrder$annotations", "getHasBankruptcyOrder", "setHasBankruptcyOrder", "setPensionValue", "", "value", "setFullTransfer", "setTransferValue", "setIsCrystallised", "getProviderFormattedAddressAddressLine1", "getProviderFormattedAddressAddressLine2", "getProviderFormattedAddressAddressLine3", "getProviderFormattedAddressPostCode", "checkCustomProviderData", "initCustomProviderData", "removeCustomProviderData", "setCustomProviderDataAddressParam", "key", "getCustomProviderDataName", "setCustomProviderDataName", "getCustomProviderDataPhoneNumber", "setCustomProviderDataPhoneNumber", "getCustomProviderDataBuilding", "setCustomProviderDataBuilding", "getCustomProviderDataBuildingNumber", "setCustomProviderDataBuildingNumber", "getCustomProviderDataFlat", "setCustomProviderDataFlat", "getCustomProviderDataStreetName", "setCustomProviderDataStreetName", "getCustomProviderDataTown", "setCustomProviderDataTown", "getCustomProviderDataPostcode", "setCustomProviderDataPostcode", "getBody", "write$Self", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "TransferInStatus", "TransferInMethod", "TransferInSource", "Response", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class SIPPTransferIn {

    @SerializedName("customProviderData")
    private Map<String, Object> customProviderData;

    @SerializedName("expirationDate")
    private String expirationDate;

    @SerializedName("hasBankruptcyOrder")
    private Boolean hasBankruptcyOrder;

    @SerializedName("id")
    private String id;

    @SerializedName("isFullTransfer")
    private Boolean mFullTransfer;

    @SerializedName("isCrystallised")
    private Boolean mIsCrystallised;

    @SerializedName("fullAmount")
    private BigDecimal mPensionValue;

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private BigDecimal mTransferValue;

    @SerializedName(TransferOnlyRoute.ARG_POLICY_NUMBER)
    private String pensionReference;

    @SerializedName("providerFormattedAddress")
    private Map<String, ? extends Object> providerFormattedAddress;

    @SerializedName(TransferOnlyRoute.ARG_PROVIDER_ID)
    private String providerId;

    @SerializedName(TransferOnlyRoute.ARG_PROVIDER_NAME)
    private String providerName;

    @SerializedName("requestDate")
    private String requestDate;

    @SerializedName("status")
    private String status;

    @SerializedName("supportedSubmissionType")
    private String supportedSubmissionType;

    @SerializedName("transferInSource")
    private TransferInSource transferInSource;

    @SerializedName(TransferOnlyRoute.ARG_VALUATION_DATE)
    private String valuationDate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.SIPPTransferIn$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = SIPPTransferIn._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.SIPPTransferIn$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = SIPPTransferIn._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.SIPPTransferIn$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = SIPPTransferIn._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.SIPPTransferIn$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = SIPPTransferIn._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.SIPPTransferIn$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$4;
            _childSerializers$_anonymous_$4 = SIPPTransferIn._childSerializers$_anonymous_$4();
            return _childSerializers$_anonymous_$4;
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(new ContextualSerializer(Reflection.getOrCreateKotlinClass(Object.class), null, new KSerializer[0])));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(new ContextualSerializer(Reflection.getOrCreateKotlinClass(Object.class), null, new KSerializer[0])));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return EnumsKt.createSimpleEnumSerializer("com.moneyfarm.data.legacy.SIPPTransferIn.TransferInSource", TransferInSource.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    @SerialName("customProviderData")
    public static /* synthetic */ void getCustomProviderData$annotations() {
    }

    @SerialName("expirationDate")
    public static /* synthetic */ void getExpirationDate$annotations() {
    }

    @SerialName("hasBankruptcyOrder")
    public static /* synthetic */ void getHasBankruptcyOrder$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("isFullTransfer")
    public static /* synthetic */ void getMFullTransfer$annotations() {
    }

    @SerialName("isCrystallised")
    public static /* synthetic */ void getMIsCrystallised$annotations() {
    }

    @SerialName("fullAmount")
    public static /* synthetic */ void getMPensionValue$annotations() {
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getMTransferValue$annotations() {
    }

    @SerialName(TransferOnlyRoute.ARG_POLICY_NUMBER)
    public static /* synthetic */ void getPensionReference$annotations() {
    }

    @SerialName("providerFormattedAddress")
    public static /* synthetic */ void getProviderFormattedAddress$annotations() {
    }

    @SerialName(TransferOnlyRoute.ARG_PROVIDER_ID)
    public static /* synthetic */ void getProviderId$annotations() {
    }

    @SerialName(TransferOnlyRoute.ARG_PROVIDER_NAME)
    public static /* synthetic */ void getProviderName$annotations() {
    }

    @SerialName("requestDate")
    public static /* synthetic */ void getRequestDate$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    @SerialName("supportedSubmissionType")
    public static /* synthetic */ void getSupportedSubmissionType$annotations() {
    }

    @SerialName("transferInSource")
    public static /* synthetic */ void getTransferInSource$annotations() {
    }

    @SerialName(TransferOnlyRoute.ARG_VALUATION_DATE)
    public static /* synthetic */ void getValuationDate$annotations() {
    }

    public SIPPTransferIn() {
    }

    public /* synthetic */ SIPPTransferIn(int i, String str, String str2, String str3, Map map, Map map2, String str4, String str5, String str6, String str7, TransferInSource transferInSource, String str8, String str9, BigDecimal bigDecimal, Boolean bool, BigDecimal bigDecimal2, Boolean bool2, Boolean bool3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i & 2) == 0) {
            this.providerId = null;
        } else {
            this.providerId = str2;
        }
        if ((i & 4) == 0) {
            this.providerName = null;
        } else {
            this.providerName = str3;
        }
        if ((i & 8) == 0) {
            this.providerFormattedAddress = null;
        } else {
            this.providerFormattedAddress = map;
        }
        if ((i & 16) == 0) {
            this.customProviderData = null;
        } else {
            this.customProviderData = map2;
        }
        if ((i & 32) == 0) {
            this.pensionReference = null;
        } else {
            this.pensionReference = str4;
        }
        if ((i & 64) == 0) {
            this.requestDate = null;
        } else {
            this.requestDate = str5;
        }
        if ((i & 128) == 0) {
            this.valuationDate = null;
        } else {
            this.valuationDate = str6;
        }
        if ((i & 256) == 0) {
            this.expirationDate = null;
        } else {
            this.expirationDate = str7;
        }
        if ((i & 512) == 0) {
            this.transferInSource = null;
        } else {
            this.transferInSource = transferInSource;
        }
        if ((i & 1024) == 0) {
            this.status = null;
        } else {
            this.status = str8;
        }
        if ((i & 2048) == 0) {
            this.supportedSubmissionType = null;
        } else {
            this.supportedSubmissionType = str9;
        }
        if ((i & 4096) == 0) {
            this.mPensionValue = null;
        } else {
            this.mPensionValue = bigDecimal;
        }
        if ((i & 8192) == 0) {
            this.mFullTransfer = null;
        } else {
            this.mFullTransfer = bool;
        }
        if ((i & 16384) == 0) {
            this.mTransferValue = null;
        } else {
            this.mTransferValue = bigDecimal2;
        }
        if ((32768 & i) == 0) {
            this.mIsCrystallised = null;
        } else {
            this.mIsCrystallised = bool2;
        }
        if ((i & 65536) == 0) {
            this.hasBankruptcyOrder = null;
        } else {
            this.hasBankruptcyOrder = bool3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(SIPPTransferIn self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.providerId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.providerId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.providerName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.providerName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.providerFormattedAddress != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.providerFormattedAddress);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.customProviderData != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.customProviderData);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.pensionReference != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.pensionReference);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.requestDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.requestDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.valuationDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.valuationDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.expirationDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.expirationDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.transferInSource != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.transferInSource);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.status != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.status);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.supportedSubmissionType != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.supportedSubmissionType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.mPensionValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.mPensionValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.mFullTransfer != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, BooleanSerializer.INSTANCE, self.mFullTransfer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.mTransferValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, lazyArr[14].getValue(), self.mTransferValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.mIsCrystallised != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, BooleanSerializer.INSTANCE, self.mIsCrystallised);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 16) && self.hasBankruptcyOrder == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 16, BooleanSerializer.INSTANCE, self.hasBankruptcyOrder);
    }

    /* compiled from: SIPPTransferIn.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/legacy/SIPPTransferIn$Companion;", "", "<init>", "()V", "reverse", "", "Lcom/moneyfarm/data/legacy/SIPPTransferIn;", "items", "([Lcom/moneyfarm/data/legacy/SIPPTransferIn;)[Lcom/moneyfarm/data/legacy/SIPPTransferIn;", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SIPPTransferIn> serializer() {
            return SIPPTransferIn$$serializer.INSTANCE;
        }

        public final SIPPTransferIn[] reverse(SIPPTransferIn[] items) {
            if (items == null) {
                return new SIPPTransferIn[0];
            }
            ArrayUtils.reverse(items);
            return items;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SIPPTransferIn.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/data/legacy/SIPPTransferIn$TransferInStatus;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "NotManaged", "Draft", "AwaitingForm", "InProgress", "Completed", "Rejected", "Failed", "Cancelled", "OnHold", "Expired", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class TransferInStatus implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TransferInStatus[] $VALUES;
        private final String key;
        public static final TransferInStatus NotManaged = new TransferInStatus("NotManaged", 0, "notManaged");
        public static final TransferInStatus Draft = new TransferInStatus("Draft", 1, "draft");
        public static final TransferInStatus AwaitingForm = new TransferInStatus("AwaitingForm", 2, "awaitingForm");
        public static final TransferInStatus InProgress = new TransferInStatus("InProgress", 3, "inProgress");
        public static final TransferInStatus Completed = new TransferInStatus("Completed", 4, "completed");
        public static final TransferInStatus Rejected = new TransferInStatus("Rejected", 5, "rejected");
        public static final TransferInStatus Failed = new TransferInStatus("Failed", 6, "failed");
        public static final TransferInStatus Cancelled = new TransferInStatus("Cancelled", 7, "cancelled");
        public static final TransferInStatus OnHold = new TransferInStatus("OnHold", 8, "WaitingSippActivation");
        public static final TransferInStatus Expired = new TransferInStatus("Expired", 9, "expired");

        private static final /* synthetic */ TransferInStatus[] $values() {
            return new TransferInStatus[]{NotManaged, Draft, AwaitingForm, InProgress, Completed, Rejected, Failed, Cancelled, OnHold, Expired};
        }

        public static EnumEntries<TransferInStatus> getEntries() {
            return $ENTRIES;
        }

        public static TransferInStatus valueOf(String str) {
            return (TransferInStatus) Enum.valueOf(TransferInStatus.class, str);
        }

        public static TransferInStatus[] values() {
            return (TransferInStatus[]) $VALUES.clone();
        }

        private TransferInStatus(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            TransferInStatus[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SIPPTransferIn.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/legacy/SIPPTransferIn$TransferInMethod;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ElectronicTransfer", "PhysicalSignature", "ElectronicSignature", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class TransferInMethod implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TransferInMethod[] $VALUES;
        private final String key;
        public static final TransferInMethod ElectronicTransfer = new TransferInMethod("ElectronicTransfer", 0, "electronicTransfer");
        public static final TransferInMethod PhysicalSignature = new TransferInMethod("PhysicalSignature", 1, "physicalSignature");
        public static final TransferInMethod ElectronicSignature = new TransferInMethod("ElectronicSignature", 2, "electronicSignature");

        private static final /* synthetic */ TransferInMethod[] $values() {
            return new TransferInMethod[]{ElectronicTransfer, PhysicalSignature, ElectronicSignature};
        }

        public static EnumEntries<TransferInMethod> getEntries() {
            return $ENTRIES;
        }

        public static TransferInMethod valueOf(String str) {
            return (TransferInMethod) Enum.valueOf(TransferInMethod.class, str);
        }

        public static TransferInMethod[] values() {
            return (TransferInMethod[]) $VALUES.clone();
        }

        private TransferInMethod(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            TransferInMethod[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SIPPTransferIn.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/legacy/SIPPTransferIn$TransferInSource;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "FindCheckTransfer", "Customer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class TransferInSource implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TransferInSource[] $VALUES;
        private final String key;
        public static final TransferInSource FindCheckTransfer = new TransferInSource("FindCheckTransfer", 0, "FindCheckTransfer");
        public static final TransferInSource Customer = new TransferInSource("Customer", 1, "Customer");

        private static final /* synthetic */ TransferInSource[] $values() {
            return new TransferInSource[]{FindCheckTransfer, Customer};
        }

        public static EnumEntries<TransferInSource> getEntries() {
            return $ENTRIES;
        }

        public static TransferInSource valueOf(String str) {
            return (TransferInSource) Enum.valueOf(TransferInSource.class, str);
        }

        public static TransferInSource[] values() {
            return (TransferInSource[]) $VALUES.clone();
        }

        private TransferInSource(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            TransferInSource[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final void setProviderId(String str) {
        this.providerId = str;
    }

    public final String getProviderName() {
        return this.providerName;
    }

    public final void setProviderName(String str) {
        this.providerName = str;
    }

    public final Map<String, Object> getProviderFormattedAddress() {
        return this.providerFormattedAddress;
    }

    public final void setProviderFormattedAddress(Map<String, ? extends Object> map) {
        this.providerFormattedAddress = map;
    }

    public final Map<String, Object> getCustomProviderData() {
        return this.customProviderData;
    }

    public final void setCustomProviderData(Map<String, Object> map) {
        this.customProviderData = map;
    }

    public final String getPensionReference() {
        return this.pensionReference;
    }

    public final void setPensionReference(String str) {
        this.pensionReference = str;
    }

    public final String getRequestDate() {
        return this.requestDate;
    }

    public final void setRequestDate(String str) {
        this.requestDate = str;
    }

    public final String getValuationDate() {
        return this.valuationDate;
    }

    public final void setValuationDate(String str) {
        this.valuationDate = str;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final void setExpirationDate(String str) {
        this.expirationDate = str;
    }

    public final TransferInSource getTransferInSource() {
        return this.transferInSource;
    }

    public final void setTransferInSource(TransferInSource transferInSource) {
        this.transferInSource = transferInSource;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final TransferInStatus getStatus() {
        TransferInStatus transferInStatus;
        String str = this.status;
        TransferInStatus[] values = TransferInStatus.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                transferInStatus = null;
                break;
            }
            transferInStatus = values[i];
            TransferInStatus transferInStatus2 = transferInStatus;
            if (str != null && StringsKt.equals(str, transferInStatus2.getKey(), true)) {
                break;
            }
            i++;
        }
        return transferInStatus;
    }

    public final String getSupportedSubmissionType() {
        return this.supportedSubmissionType;
    }

    public final void setSupportedSubmissionType(String str) {
        this.supportedSubmissionType = str;
    }

    public final TransferInMethod getMethod() {
        TransferInMethod transferInMethod;
        String str = this.supportedSubmissionType;
        TransferInMethod[] values = TransferInMethod.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                transferInMethod = null;
                break;
            }
            transferInMethod = values[i];
            TransferInMethod transferInMethod2 = transferInMethod;
            if (str != null && StringsKt.equals(str, transferInMethod2.getKey(), true)) {
                break;
            }
            i++;
        }
        return transferInMethod;
    }

    public final BigDecimal getMPensionValue() {
        return this.mPensionValue;
    }

    public final void setMPensionValue(BigDecimal bigDecimal) {
        this.mPensionValue = bigDecimal;
    }

    public final BigDecimal getPensionValue() {
        BigDecimal bigDecimal = this.mPensionValue;
        if (bigDecimal != null) {
            return bigDecimal;
        }
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        return ZERO;
    }

    public final Boolean getMFullTransfer() {
        return this.mFullTransfer;
    }

    public final void setMFullTransfer(Boolean bool) {
        this.mFullTransfer = bool;
    }

    public final boolean getFullTransfer() {
        return !Intrinsics.areEqual((Object) this.mFullTransfer, (Object) false);
    }

    public final BigDecimal getMTransferValue() {
        return this.mTransferValue;
    }

    public final void setMTransferValue(BigDecimal bigDecimal) {
        this.mTransferValue = bigDecimal;
    }

    public final BigDecimal getTransferValue() {
        BigDecimal bigDecimal = this.mTransferValue;
        if (bigDecimal != null) {
            return bigDecimal;
        }
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        return ZERO;
    }

    public final Boolean getMIsCrystallised() {
        return this.mIsCrystallised;
    }

    public final void setMIsCrystallised(Boolean bool) {
        this.mIsCrystallised = bool;
    }

    public final boolean isCrystallised() {
        return Intrinsics.areEqual((Object) this.mIsCrystallised, (Object) true);
    }

    public final Boolean getHasBankruptcyOrder() {
        return this.hasBankruptcyOrder;
    }

    public final void setHasBankruptcyOrder(Boolean bool) {
        this.hasBankruptcyOrder = bool;
    }

    public final void setPensionValue(BigDecimal value) {
        this.mPensionValue = value;
    }

    public final void setFullTransfer(boolean value) {
        this.mFullTransfer = Boolean.valueOf(value);
    }

    public final void setTransferValue(BigDecimal value) {
        this.mTransferValue = value;
    }

    public final void setIsCrystallised(boolean value) {
        this.mIsCrystallised = Boolean.valueOf(value);
    }

    public final String getProviderFormattedAddressAddressLine1() {
        Map<String, ? extends Object> map = this.providerFormattedAddress;
        Object obj = map != null ? map.get("addressLine1") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getProviderFormattedAddressAddressLine2() {
        Map<String, ? extends Object> map = this.providerFormattedAddress;
        Object obj = map != null ? map.get("addressLine2") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getProviderFormattedAddressAddressLine3() {
        Map<String, ? extends Object> map = this.providerFormattedAddress;
        Object obj = map != null ? map.get("addressLine3") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getProviderFormattedAddressPostCode() {
        Map<String, ? extends Object> map = this.providerFormattedAddress;
        Object obj = map != null ? map.get("postcode") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private final void checkCustomProviderData() {
        if (this.customProviderData == null) {
            this.customProviderData = new LinkedHashMap();
        }
    }

    public final void initCustomProviderData() {
        Map<String, Object> map = this.customProviderData;
        if (map != null) {
            map.clear();
        }
        setCustomProviderDataName("");
        setCustomProviderDataPhoneNumber("");
        setCustomProviderDataBuilding("");
        setCustomProviderDataBuildingNumber("");
        setCustomProviderDataFlat("");
        setCustomProviderDataStreetName("");
        setCustomProviderDataTown("");
        setCustomProviderDataPostcode("");
    }

    public final void removeCustomProviderData() {
        Map<String, Object> map = this.customProviderData;
        if (map != null) {
            map.clear();
        }
        this.customProviderData = null;
    }

    private final void setCustomProviderDataAddressParam(String key, Object value) {
        checkCustomProviderData();
        Map<String, Object> map = this.customProviderData;
        Intrinsics.checkNotNull(map);
        if (map.get(SentryLockReason.JsonKeys.ADDRESS) == null) {
            Map<String, Object> map2 = this.customProviderData;
            Intrinsics.checkNotNull(map2);
            map2.put(SentryLockReason.JsonKeys.ADDRESS, new LinkedHashMap());
        }
        Map<String, Object> map3 = this.customProviderData;
        Intrinsics.checkNotNull(map3);
        Object obj = map3.get(SentryLockReason.JsonKeys.ADDRESS);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        TypeIntrinsics.asMutableMap(obj).put(key, value);
    }

    public final String getCustomProviderDataName() {
        Map<String, Object> map = this.customProviderData;
        Object obj = map != null ? map.get("name") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final void setCustomProviderDataName(String value) {
        checkCustomProviderData();
        Map<String, Object> map = this.customProviderData;
        Intrinsics.checkNotNull(map);
        map.put("name", value);
    }

    public final String getCustomProviderDataPhoneNumber() {
        Map<String, Object> map = this.customProviderData;
        Object obj = map != null ? map.get(HintConstants.AUTOFILL_HINT_PHONE_NUMBER) : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final void setCustomProviderDataPhoneNumber(String value) {
        checkCustomProviderData();
        Map<String, Object> map = this.customProviderData;
        Intrinsics.checkNotNull(map);
        map.put(HintConstants.AUTOFILL_HINT_PHONE_NUMBER, value);
    }

    public final String getCustomProviderDataBuilding() {
        Map<String, Object> map = this.customProviderData;
        Object obj = map != null ? map.get(SentryLockReason.JsonKeys.ADDRESS) : null;
        Map map2 = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map2 != null ? map2.get("building") : null;
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return null;
    }

    public final void setCustomProviderDataBuilding(String value) {
        setCustomProviderDataAddressParam("building", value);
    }

    public final String getCustomProviderDataBuildingNumber() {
        Map<String, Object> map = this.customProviderData;
        Object obj = map != null ? map.get(SentryLockReason.JsonKeys.ADDRESS) : null;
        Map map2 = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map2 != null ? map2.get("buildingNumber") : null;
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return null;
    }

    public final void setCustomProviderDataBuildingNumber(String value) {
        setCustomProviderDataAddressParam("buildingNumber", value);
    }

    public final String getCustomProviderDataFlat() {
        Map<String, Object> map = this.customProviderData;
        Object obj = map != null ? map.get(SentryLockReason.JsonKeys.ADDRESS) : null;
        Map map2 = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map2 != null ? map2.get("flat") : null;
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return null;
    }

    public final void setCustomProviderDataFlat(String value) {
        setCustomProviderDataAddressParam("flat", value);
    }

    public final String getCustomProviderDataStreetName() {
        Map<String, Object> map = this.customProviderData;
        Object obj = map != null ? map.get(SentryLockReason.JsonKeys.ADDRESS) : null;
        Map map2 = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map2 != null ? map2.get("streetName") : null;
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return null;
    }

    public final void setCustomProviderDataStreetName(String value) {
        setCustomProviderDataAddressParam("streetName", value);
    }

    public final String getCustomProviderDataTown() {
        Map<String, Object> map = this.customProviderData;
        Object obj = map != null ? map.get(SentryLockReason.JsonKeys.ADDRESS) : null;
        Map map2 = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map2 != null ? map2.get("town") : null;
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return null;
    }

    public final void setCustomProviderDataTown(String value) {
        setCustomProviderDataAddressParam("town", value);
    }

    public final String getCustomProviderDataPostcode() {
        Map<String, Object> map = this.customProviderData;
        Object obj = map != null ? map.get(SentryLockReason.JsonKeys.ADDRESS) : null;
        Map map2 = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map2 != null ? map2.get("postcode") : null;
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return null;
    }

    public final void setCustomProviderDataPostcode(String value) {
        setCustomProviderDataAddressParam("postcode", value);
    }

    public final Map<String, Object> getBody() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", this.id);
        linkedHashMap.put(TransferOnlyRoute.ARG_POLICY_NUMBER, this.pensionReference);
        linkedHashMap.put(TransferOnlyRoute.ARG_PROVIDER_ID, this.providerId);
        Map<String, Object> map = this.customProviderData;
        if (map != null) {
            String customProviderDataName = getCustomProviderDataName();
            if (customProviderDataName == null || customProviderDataName.length() == 0) {
                setCustomProviderDataName(this.providerName);
            }
            linkedHashMap.put("customProviderData", read.filterNotNullValues(map));
        }
        linkedHashMap.put("fullAmount", getPensionValue());
        linkedHashMap.put(TransferOnlyRoute.ARG_VALUATION_DATE, this.valuationDate);
        linkedHashMap.put("expirationDate", this.expirationDate);
        linkedHashMap.put(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, getTransferValue());
        linkedHashMap.put("isCrystallised", Boolean.valueOf(isCrystallised()));
        linkedHashMap.put("isFullTransfer", Boolean.valueOf(getFullTransfer()));
        return MapsKt.toMutableMap(read.filterNotNullValues(linkedHashMap));
    }

    /* compiled from: SIPPTransferIn.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B-\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\u000bJ%\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0001¢\u0006\u0002\b\u0019R0\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010\u0011\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/data/legacy/SIPPTransferIn$Response;", "", "<init>", "()V", "seen0", "", OnfidoLauncher.KEY_RESULT, "", "Lcom/moneyfarm/data/legacy/SIPPTransferIn;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(I[Lcom/moneyfarm/data/legacy/SIPPTransferIn;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getResult$annotations", "getResult", "()[Lcom/moneyfarm/data/legacy/SIPPTransferIn;", "setResult", "([Lcom/moneyfarm/data/legacy/SIPPTransferIn;)V", "[Lcom/moneyfarm/data/legacy/SIPPTransferIn;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final class Response {

        @SerializedName(OnfidoLauncher.KEY_RESULT)
        private SIPPTransferIn[] result;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.SIPPTransferIn$Response$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = SIPPTransferIn.Response._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ReferenceArraySerializer(Reflection.getOrCreateKotlinClass(SIPPTransferIn.class), BuiltinSerializersKt.getNullable(SIPPTransferIn$$serializer.INSTANCE));
        }

        @SerialName(OnfidoLauncher.KEY_RESULT)
        public static /* synthetic */ void getResult$annotations() {
        }

        /* compiled from: SIPPTransferIn.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/SIPPTransferIn$Response$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/SIPPTransferIn$Response;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Response> serializer() {
                return SIPPTransferIn$Response$$serializer.INSTANCE;
            }
        }

        public Response() {
        }

        public /* synthetic */ Response(int i, SIPPTransferIn[] sIPPTransferInArr, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.result = null;
            } else {
                this.result = sIPPTransferInArr;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Response self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (!output.shouldEncodeElementDefault(serialDesc, 0) && self.result == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.result);
        }

        public final SIPPTransferIn[] getResult() {
            return this.result;
        }

        public final void setResult(SIPPTransferIn[] sIPPTransferInArr) {
            this.result = sIPPTransferInArr;
        }
    }
}
