package com.moneyfarm.data.publicApi.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.KeyEnum;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import io.sentry.protocol.Request;
import io.sentry.protocol.ViewHierarchyNode;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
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
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: BankAccount.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0003@ABBO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011Bm\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\r0\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000fHÆ\u0003J]\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0013HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001J%\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0001¢\u0006\u0002\b?R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\"R\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010%R\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010%R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010*¨\u0006C"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/BankAccount;", "", "id", "", "name", ViewHierarchyNode.JsonKeys.IDENTIFIER, "Lcom/moneyfarm/data/publicApi/payment/BankAccountIdentifier;", "status", "Lcom/moneyfarm/data/publicApi/payment/BankAccount$Status;", ECommerceParamNames.PRODUCTS, "", "Lcom/moneyfarm/data/publicApi/Product;", "availablePaymentMethods", "Lcom/moneyfarm/data/publicApi/payment/PaymentMethodType;", "bank", "Lcom/moneyfarm/data/publicApi/payment/Bank;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/payment/BankAccountIdentifier;Lcom/moneyfarm/data/publicApi/payment/BankAccount$Status;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/publicApi/payment/Bank;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/payment/BankAccountIdentifier;Lcom/moneyfarm/data/publicApi/payment/BankAccount$Status;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/publicApi/payment/Bank;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getName$annotations", "getName", "getIdentifier$annotations", "getIdentifier", "()Lcom/moneyfarm/data/publicApi/payment/BankAccountIdentifier;", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/payment/BankAccount$Status;", "getProducts$annotations", "getProducts", "()Ljava/util/List;", "getAvailablePaymentMethods$annotations", "getAvailablePaymentMethods", "getBank$annotations", "getBank", "()Lcom/moneyfarm/data/publicApi/payment/Bank;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Status", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class BankAccount {

    @SerializedName("availablePaymentMethods")
    private final List<PaymentMethodType> availablePaymentMethods;

    @SerializedName("bank")
    private final Bank bank;

    @SerializedName("id")
    private final String id;

    @SerializedName(ViewHierarchyNode.JsonKeys.IDENTIFIER)
    private final BankAccountIdentifier identifier;

    @SerializedName("name")
    private final String name;

    @SerializedName(ECommerceParamNames.PRODUCTS)
    private final List<Product> products;

    @SerializedName("status")
    private final Status status;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.payment.BankAccount$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = BankAccount._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.payment.BankAccount$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = BankAccount._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.payment.BankAccount.Status", Status.values(), new String[]{"pending", "action-required", "validated"}, new Annotation[][]{null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.payment.PaymentMethodType", PaymentMethodType.values(), new String[]{"direct-debit", "psd2", "bank-transfer", "third-party-direct-debit"}, new Annotation[][]{null, null, null, null}, null));
    }

    public static /* synthetic */ BankAccount copy$default(BankAccount bankAccount, String str, String str2, BankAccountIdentifier bankAccountIdentifier, Status status, List list, List list2, Bank bank, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bankAccount.id;
        }
        if ((i & 2) != 0) {
            str2 = bankAccount.name;
        }
        if ((i & 4) != 0) {
            bankAccountIdentifier = bankAccount.identifier;
        }
        if ((i & 8) != 0) {
            status = bankAccount.status;
        }
        if ((i & 16) != 0) {
            list = bankAccount.products;
        }
        if ((i & 32) != 0) {
            list2 = bankAccount.availablePaymentMethods;
        }
        if ((i & 64) != 0) {
            bank = bankAccount.bank;
        }
        List list3 = list2;
        Bank bank2 = bank;
        List list4 = list;
        BankAccountIdentifier bankAccountIdentifier2 = bankAccountIdentifier;
        return bankAccount.copy(str, str2, bankAccountIdentifier2, status, list4, list3, bank2);
    }

    @SerialName("availablePaymentMethods")
    public static /* synthetic */ void getAvailablePaymentMethods$annotations() {
    }

    @SerialName("bank")
    public static /* synthetic */ void getBank$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName(ViewHierarchyNode.JsonKeys.IDENTIFIER)
    public static /* synthetic */ void getIdentifier$annotations() {
    }

    @SerialName("name")
    public static /* synthetic */ void getName$annotations() {
    }

    @SerialName(ECommerceParamNames.PRODUCTS)
    @Serializable(with = SafeProductListSerializer.class)
    public static /* synthetic */ void getProducts$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final BankAccountIdentifier getIdentifier() {
        return this.identifier;
    }

    /* renamed from: component4, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    public final List<Product> component5() {
        return this.products;
    }

    public final List<PaymentMethodType> component6() {
        return this.availablePaymentMethods;
    }

    /* renamed from: component7, reason: from getter */
    public final Bank getBank() {
        return this.bank;
    }

    public final BankAccount copy(String id, String name, BankAccountIdentifier identifier, Status status, List<? extends Product> products, List<? extends PaymentMethodType> availablePaymentMethods, Bank bank) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(availablePaymentMethods, "availablePaymentMethods");
        return new BankAccount(id, name, identifier, status, products, availablePaymentMethods, bank);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankAccount)) {
            return false;
        }
        BankAccount bankAccount = (BankAccount) other;
        return Intrinsics.areEqual(this.id, bankAccount.id) && Intrinsics.areEqual(this.name, bankAccount.name) && Intrinsics.areEqual(this.identifier, bankAccount.identifier) && this.status == bankAccount.status && Intrinsics.areEqual(this.products, bankAccount.products) && Intrinsics.areEqual(this.availablePaymentMethods, bankAccount.availablePaymentMethods) && Intrinsics.areEqual(this.bank, bankAccount.bank);
    }

    public int hashCode() {
        int hashCode = ((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.identifier.hashCode()) * 31) + this.status.hashCode()) * 31) + this.products.hashCode()) * 31) + this.availablePaymentMethods.hashCode()) * 31;
        Bank bank = this.bank;
        return hashCode + (bank == null ? 0 : bank.hashCode());
    }

    public String toString() {
        return "BankAccount(id=" + this.id + ", name=" + this.name + ", identifier=" + this.identifier + ", status=" + this.status + ", products=" + this.products + ", availablePaymentMethods=" + this.availablePaymentMethods + ", bank=" + this.bank + ")";
    }

    /* compiled from: BankAccount.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/BankAccount$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/payment/BankAccount;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<BankAccount> serializer() {
            return BankAccount$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ BankAccount(int i, String str, String str2, BankAccountIdentifier bankAccountIdentifier, Status status, List list, List list2, Bank bank, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, BankAccount$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.name = str2;
        this.identifier = bankAccountIdentifier;
        this.status = status;
        this.products = list;
        this.availablePaymentMethods = list2;
        if ((i & 64) == 0) {
            this.bank = null;
        } else {
            this.bank = bank;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(BankAccount self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeSerializableElement(serialDesc, 2, BankAccountIdentifier$$serializer.INSTANCE, self.identifier);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.status);
        output.encodeSerializableElement(serialDesc, 4, SafeProductListSerializer.INSTANCE, self.products);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.availablePaymentMethods);
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.bank == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 6, Bank$$serializer.INSTANCE, self.bank);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BankAccount(String id, String name, BankAccountIdentifier identifier, Status status, List<? extends Product> products, List<? extends PaymentMethodType> availablePaymentMethods, Bank bank) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(availablePaymentMethods, "availablePaymentMethods");
        this.id = id;
        this.name = name;
        this.identifier = identifier;
        this.status = status;
        this.products = products;
        this.availablePaymentMethods = availablePaymentMethods;
        this.bank = bank;
    }

    public /* synthetic */ BankAccount(String str, String str2, BankAccountIdentifier bankAccountIdentifier, Status status, List list, List list2, Bank bank, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bankAccountIdentifier, status, list, list2, (i & 64) != 0 ? null : bank);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final BankAccountIdentifier getIdentifier() {
        return this.identifier;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final List<Product> getProducts() {
        return this.products;
    }

    public final List<PaymentMethodType> getAvailablePaymentMethods() {
        return this.availablePaymentMethods;
    }

    public final Bank getBank() {
        return this.bank;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: BankAccount.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/BankAccount$Status;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Pending", "ActionRequired", "Validated", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        private final String key;

        @SerializedName("pending")
        @SerialName("pending")
        public static final Status Pending = new Status("Pending", 0, "pending");

        @SerializedName("action-required")
        @SerialName("action-required")
        public static final Status ActionRequired = new Status("ActionRequired", 1, "action-required");

        @SerializedName("validated")
        @SerialName("validated")
        public static final Status Validated = new Status("Validated", 2, "validated");

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Pending, ActionRequired, Validated};
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        private Status(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
