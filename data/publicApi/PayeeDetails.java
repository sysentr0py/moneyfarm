package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PayeeDetails.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0003)*+B*\u0012\u0019\u0010\u0002\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bB=\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u001c\u0010\u0019\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u00050\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J0\u0010\u001b\u001a\u00020\u00002\u001b\b\u0002\u0010\u0002\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\nHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R/\u0010\u0002\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u00050\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006,"}, d2 = {"Lcom/moneyfarm/data/publicApi/PayeeDetails;", "", "details", "", "", "Lkotlinx/serialization/Contextual;", "payeeName", "<init>", "(Ljava/util/Map;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/Map;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDetails$annotations", "()V", "getDetails", "()Ljava/util/Map;", "getPayeeName$annotations", "getPayeeName", "()Ljava/lang/String;", "accountNumber", "Lcom/moneyfarm/data/publicApi/PayeeDetails$AccountNumber;", "getAccountNumber", "()Lcom/moneyfarm/data/publicApi/PayeeDetails$AccountNumber;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "AccountNumber", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PayeeDetails {

    @SerializedName("accountNumber")
    private final Map<String, Object> details;

    @SerializedName("payeeName")
    private final String payeeName;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PayeeDetails$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = PayeeDetails._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(new ContextualSerializer(Reflection.getOrCreateKotlinClass(Object.class), null, new KSerializer[0])));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayeeDetails copy$default(PayeeDetails payeeDetails, Map map, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            map = payeeDetails.details;
        }
        if ((i & 2) != 0) {
            str = payeeDetails.payeeName;
        }
        return payeeDetails.copy(map, str);
    }

    @SerialName("accountNumber")
    public static /* synthetic */ void getDetails$annotations() {
    }

    @SerialName("payeeName")
    public static /* synthetic */ void getPayeeName$annotations() {
    }

    public final Map<String, Object> component1() {
        return this.details;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    public final PayeeDetails copy(Map<String, ? extends Object> details, String payeeName) {
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        return new PayeeDetails(details, payeeName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayeeDetails)) {
            return false;
        }
        PayeeDetails payeeDetails = (PayeeDetails) other;
        return Intrinsics.areEqual(this.details, payeeDetails.details) && Intrinsics.areEqual(this.payeeName, payeeDetails.payeeName);
    }

    public int hashCode() {
        return (this.details.hashCode() * 31) + this.payeeName.hashCode();
    }

    public String toString() {
        return "PayeeDetails(details=" + this.details + ", payeeName=" + this.payeeName + ")";
    }

    /* compiled from: PayeeDetails.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PayeeDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PayeeDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PayeeDetails> serializer() {
            return PayeeDetails$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PayeeDetails(int i, Map map, String str, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, PayeeDetails$$serializer.INSTANCE.getDescriptor());
        }
        this.details = map;
        this.payeeName = str;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PayeeDetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.details);
        output.encodeStringElement(serialDesc, 1, self.payeeName);
    }

    public PayeeDetails(Map<String, ? extends Object> details, String payeeName) {
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        this.details = details;
        this.payeeName = payeeName;
    }

    public final Map<String, Object> getDetails() {
        return this.details;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    /* compiled from: PayeeDetails.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/data/publicApi/PayeeDetails$AccountNumber;", "", "<init>", "()V", "Iban", "SortCodeAccountNumber", "Lcom/moneyfarm/data/publicApi/PayeeDetails$AccountNumber$Iban;", "Lcom/moneyfarm/data/publicApi/PayeeDetails$AccountNumber$SortCodeAccountNumber;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class AccountNumber {
        public /* synthetic */ AccountNumber(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: PayeeDetails.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/data/publicApi/PayeeDetails$AccountNumber$Iban;", "Lcom/moneyfarm/data/publicApi/PayeeDetails$AccountNumber;", "iban", "", "<init>", "(Ljava/lang/String;)V", "getIban", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Iban extends AccountNumber {
            private final String iban;

            public static /* synthetic */ Iban copy$default(Iban iban, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = iban.iban;
                }
                return iban.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getIban() {
                return this.iban;
            }

            public final Iban copy(String iban) {
                Intrinsics.checkNotNullParameter(iban, "iban");
                return new Iban(iban);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Iban) && Intrinsics.areEqual(this.iban, ((Iban) other).iban);
            }

            public int hashCode() {
                return this.iban.hashCode();
            }

            public String toString() {
                return "Iban(iban=" + this.iban + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Iban(String iban) {
                super(null);
                Intrinsics.checkNotNullParameter(iban, "iban");
                this.iban = iban;
            }

            public final String getIban() {
                return this.iban;
            }
        }

        private AccountNumber() {
        }

        /* compiled from: PayeeDetails.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/data/publicApi/PayeeDetails$AccountNumber$SortCodeAccountNumber;", "Lcom/moneyfarm/data/publicApi/PayeeDetails$AccountNumber;", "accountNumber", "", "sortCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccountNumber", "()Ljava/lang/String;", "getSortCode", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class SortCodeAccountNumber extends AccountNumber {
            private final String accountNumber;
            private final String sortCode;

            public static /* synthetic */ SortCodeAccountNumber copy$default(SortCodeAccountNumber sortCodeAccountNumber, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sortCodeAccountNumber.accountNumber;
                }
                if ((i & 2) != 0) {
                    str2 = sortCodeAccountNumber.sortCode;
                }
                return sortCodeAccountNumber.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getAccountNumber() {
                return this.accountNumber;
            }

            /* renamed from: component2, reason: from getter */
            public final String getSortCode() {
                return this.sortCode;
            }

            public final SortCodeAccountNumber copy(String accountNumber, String sortCode) {
                Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
                Intrinsics.checkNotNullParameter(sortCode, "sortCode");
                return new SortCodeAccountNumber(accountNumber, sortCode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SortCodeAccountNumber)) {
                    return false;
                }
                SortCodeAccountNumber sortCodeAccountNumber = (SortCodeAccountNumber) other;
                return Intrinsics.areEqual(this.accountNumber, sortCodeAccountNumber.accountNumber) && Intrinsics.areEqual(this.sortCode, sortCodeAccountNumber.sortCode);
            }

            public int hashCode() {
                return (this.accountNumber.hashCode() * 31) + this.sortCode.hashCode();
            }

            public String toString() {
                return "SortCodeAccountNumber(accountNumber=" + this.accountNumber + ", sortCode=" + this.sortCode + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SortCodeAccountNumber(String accountNumber, String sortCode) {
                super(null);
                Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
                Intrinsics.checkNotNullParameter(sortCode, "sortCode");
                this.accountNumber = accountNumber;
                this.sortCode = sortCode;
            }

            public final String getAccountNumber() {
                return this.accountNumber;
            }

            public final String getSortCode() {
                return this.sortCode;
            }
        }
    }

    public final AccountNumber getAccountNumber() {
        Object obj = this.details.get("iban");
        Object obj2 = this.details.get("accountNumber");
        Object obj3 = this.details.get("sortCode");
        if (obj instanceof String) {
            return new AccountNumber.Iban((String) obj);
        }
        if ((obj2 instanceof String) && (obj3 instanceof String)) {
            return new AccountNumber.SortCodeAccountNumber((String) obj2, (String) obj3);
        }
        return null;
    }
}
