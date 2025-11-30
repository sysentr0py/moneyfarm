package com.moneyfarm.data.publicApi.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaSource;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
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
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: TransferIsaSource.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0004%&'(B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006)"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource;", "", "provider", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$Provider;", "accountDetails", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails;", "<init>", "(Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$Provider;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$Provider;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProvider$annotations", "()V", "getProvider", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$Provider;", "getAccountDetails$annotations", "getAccountDetails", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Provider", "AccountDetails", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TransferIsaSource {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("accountDetails")
    private final AccountDetails accountDetails;

    @SerializedName("provider")
    private final Provider provider;

    public static /* synthetic */ TransferIsaSource copy$default(TransferIsaSource transferIsaSource, Provider provider, AccountDetails accountDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            provider = transferIsaSource.provider;
        }
        if ((i & 2) != 0) {
            accountDetails = transferIsaSource.accountDetails;
        }
        return transferIsaSource.copy(provider, accountDetails);
    }

    @SerialName("accountDetails")
    public static /* synthetic */ void getAccountDetails$annotations() {
    }

    @SerialName("provider")
    public static /* synthetic */ void getProvider$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Provider getProvider() {
        return this.provider;
    }

    /* renamed from: component2, reason: from getter */
    public final AccountDetails getAccountDetails() {
        return this.accountDetails;
    }

    public final TransferIsaSource copy(Provider provider, AccountDetails accountDetails) {
        Intrinsics.checkNotNullParameter(accountDetails, "accountDetails");
        return new TransferIsaSource(provider, accountDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaSource)) {
            return false;
        }
        TransferIsaSource transferIsaSource = (TransferIsaSource) other;
        return Intrinsics.areEqual(this.provider, transferIsaSource.provider) && Intrinsics.areEqual(this.accountDetails, transferIsaSource.accountDetails);
    }

    public int hashCode() {
        Provider provider = this.provider;
        return ((provider == null ? 0 : provider.hashCode()) * 31) + this.accountDetails.hashCode();
    }

    public String toString() {
        return "TransferIsaSource(provider=" + this.provider + ", accountDetails=" + this.accountDetails + ")";
    }

    /* compiled from: TransferIsaSource.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TransferIsaSource> serializer() {
            return TransferIsaSource$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TransferIsaSource(int i, Provider provider, AccountDetails accountDetails, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, TransferIsaSource$$serializer.INSTANCE.getDescriptor());
        }
        this.provider = provider;
        this.accountDetails = accountDetails;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TransferIsaSource self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeNullableSerializableElement(serialDesc, 0, TransferIsaSource$Provider$$serializer.INSTANCE, self.provider);
        output.encodeSerializableElement(serialDesc, 1, TransferIsaSource$AccountDetails$$serializer.INSTANCE, self.accountDetails);
    }

    public TransferIsaSource(Provider provider, AccountDetails accountDetails) {
        Intrinsics.checkNotNullParameter(accountDetails, "accountDetails");
        this.provider = provider;
        this.accountDetails = accountDetails;
    }

    public final Provider getProvider() {
        return this.provider;
    }

    public final AccountDetails getAccountDetails() {
        return this.accountDetails;
    }

    /* compiled from: TransferIsaSource.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006$"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$Provider;", "", "id", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getName$annotations", "getName", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Provider {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("id")
        private final String id;

        @SerializedName("name")
        private final String name;

        public static /* synthetic */ Provider copy$default(Provider provider, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = provider.id;
            }
            if ((i & 2) != 0) {
                str2 = provider.name;
            }
            return provider.copy(str, str2);
        }

        @SerialName("id")
        public static /* synthetic */ void getId$annotations() {
        }

        @SerialName("name")
        public static /* synthetic */ void getName$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final Provider copy(String id, String name) {
            return new Provider(id, name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Provider)) {
                return false;
            }
            Provider provider = (Provider) other;
            return Intrinsics.areEqual(this.id, provider.id) && Intrinsics.areEqual(this.name, provider.name);
        }

        public int hashCode() {
            String str = this.id;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.name;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Provider(id=" + this.id + ", name=" + this.name + ")";
        }

        /* compiled from: TransferIsaSource.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$Provider$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$Provider;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Provider> serializer() {
                return TransferIsaSource$Provider$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Provider(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, TransferIsaSource$Provider$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.name = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Provider self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.id);
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.name);
        }

        public Provider(String str, String str2) {
            this.id = str;
            this.name = str2;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* compiled from: TransferIsaSource.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0003./0B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J1\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\fHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u001b¨\u00061"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails;", "", "accountIdentifier", "", "currentValue", "", "currentYearContribution", "type", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails$Type;", "<init>", "(Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails$Type;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails$Type;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAccountIdentifier$annotations", "()V", "getAccountIdentifier", "()Ljava/lang/String;", "getCurrentValue$annotations", "getCurrentValue", "()Ljava/lang/Number;", "getCurrentYearContribution$annotations", "getCurrentYearContribution", "getType$annotations", "getType", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails$Type;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Type", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class AccountDetails {

        @SerializedName("accountIdentifier")
        private final String accountIdentifier;

        @SerializedName("currentValue")
        private final Number currentValue;

        @SerializedName("currentYearContribution")
        private final Number currentYearContribution;

        @SerializedName("type")
        private final Type type;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.transferisa.TransferIsaSource$AccountDetails$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = TransferIsaSource.AccountDetails._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.transferisa.TransferIsaSource$AccountDetails$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = TransferIsaSource.AccountDetails._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.transferisa.TransferIsaSource$AccountDetails$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$1;
                _childSerializers$_anonymous_$1 = TransferIsaSource.AccountDetails._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.transferisa.TransferIsaSource.AccountDetails.Type", Type.values(), new String[]{"stocks-and-shares", InvestmentStyleKt.CASH_KEY}, new Annotation[][]{null, null}, null);
        }

        public static /* synthetic */ AccountDetails copy$default(AccountDetails accountDetails, String str, Number number, Number number2, Type type, int i, Object obj) {
            if ((i & 1) != 0) {
                str = accountDetails.accountIdentifier;
            }
            if ((i & 2) != 0) {
                number = accountDetails.currentValue;
            }
            if ((i & 4) != 0) {
                number2 = accountDetails.currentYearContribution;
            }
            if ((i & 8) != 0) {
                type = accountDetails.type;
            }
            return accountDetails.copy(str, number, number2, type);
        }

        @SerialName("accountIdentifier")
        public static /* synthetic */ void getAccountIdentifier$annotations() {
        }

        @SerialName("currentValue")
        public static /* synthetic */ void getCurrentValue$annotations() {
        }

        @SerialName("currentYearContribution")
        public static /* synthetic */ void getCurrentYearContribution$annotations() {
        }

        @SerialName("type")
        public static /* synthetic */ void getType$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getAccountIdentifier() {
            return this.accountIdentifier;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getCurrentValue() {
            return this.currentValue;
        }

        /* renamed from: component3, reason: from getter */
        public final Number getCurrentYearContribution() {
            return this.currentYearContribution;
        }

        /* renamed from: component4, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        public final AccountDetails copy(String accountIdentifier, Number currentValue, Number currentYearContribution, Type type) {
            Intrinsics.checkNotNullParameter(accountIdentifier, "accountIdentifier");
            Intrinsics.checkNotNullParameter(currentValue, "currentValue");
            Intrinsics.checkNotNullParameter(currentYearContribution, "currentYearContribution");
            Intrinsics.checkNotNullParameter(type, "type");
            return new AccountDetails(accountIdentifier, currentValue, currentYearContribution, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccountDetails)) {
                return false;
            }
            AccountDetails accountDetails = (AccountDetails) other;
            return Intrinsics.areEqual(this.accountIdentifier, accountDetails.accountIdentifier) && Intrinsics.areEqual(this.currentValue, accountDetails.currentValue) && Intrinsics.areEqual(this.currentYearContribution, accountDetails.currentYearContribution) && this.type == accountDetails.type;
        }

        public int hashCode() {
            return (((((this.accountIdentifier.hashCode() * 31) + this.currentValue.hashCode()) * 31) + this.currentYearContribution.hashCode()) * 31) + this.type.hashCode();
        }

        public String toString() {
            return "AccountDetails(accountIdentifier=" + this.accountIdentifier + ", currentValue=" + this.currentValue + ", currentYearContribution=" + this.currentYearContribution + ", type=" + this.type + ")";
        }

        /* compiled from: TransferIsaSource.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<AccountDetails> serializer() {
                return TransferIsaSource$AccountDetails$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ AccountDetails(int i, String str, Number number, Number number2, Type type, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (i & 15)) {
                PluginExceptionsKt.throwMissingFieldException(i, 15, TransferIsaSource$AccountDetails$$serializer.INSTANCE.getDescriptor());
            }
            this.accountIdentifier = str;
            this.currentValue = number;
            this.currentYearContribution = number2;
            this.type = type;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(AccountDetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.accountIdentifier);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.currentValue);
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.currentYearContribution);
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.type);
        }

        public AccountDetails(String accountIdentifier, Number currentValue, Number currentYearContribution, Type type) {
            Intrinsics.checkNotNullParameter(accountIdentifier, "accountIdentifier");
            Intrinsics.checkNotNullParameter(currentValue, "currentValue");
            Intrinsics.checkNotNullParameter(currentYearContribution, "currentYearContribution");
            Intrinsics.checkNotNullParameter(type, "type");
            this.accountIdentifier = accountIdentifier;
            this.currentValue = currentValue;
            this.currentYearContribution = currentYearContribution;
            this.type = type;
        }

        public final String getAccountIdentifier() {
            return this.accountIdentifier;
        }

        public final Number getCurrentValue() {
            return this.currentValue;
        }

        public final Number getCurrentYearContribution() {
            return this.currentYearContribution;
        }

        public final Type getType() {
            return this.type;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: TransferIsaSource.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails$Type;", "", "<init>", "(Ljava/lang/String;I)V", "StocksAndShares", "Cash", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;

            @SerializedName("stocks-and-shares")
            @SerialName("stocks-and-shares")
            public static final Type StocksAndShares = new Type("StocksAndShares", 0);

            @SerializedName(InvestmentStyleKt.CASH_KEY)
            @SerialName(InvestmentStyleKt.CASH_KEY)
            public static final Type Cash = new Type("Cash", 1);

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{StocksAndShares, Cash};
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

            private Type(String str, int i) {
            }

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }
}
