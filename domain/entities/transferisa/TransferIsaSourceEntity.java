package com.moneyfarm.domain.entities.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaSourceEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity;", "", "provider", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$Provider;", "accountDetails", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails;", "<init>", "(Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$Provider;Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails;)V", "getProvider", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$Provider;", "getAccountDetails", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Provider", "AccountDetails", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TransferIsaSourceEntity {
    private final AccountDetails accountDetails;
    private final Provider provider;

    public static /* synthetic */ TransferIsaSourceEntity copy$default(TransferIsaSourceEntity transferIsaSourceEntity, Provider provider, AccountDetails accountDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            provider = transferIsaSourceEntity.provider;
        }
        if ((i & 2) != 0) {
            accountDetails = transferIsaSourceEntity.accountDetails;
        }
        return transferIsaSourceEntity.copy(provider, accountDetails);
    }

    /* renamed from: component1, reason: from getter */
    public final Provider getProvider() {
        return this.provider;
    }

    /* renamed from: component2, reason: from getter */
    public final AccountDetails getAccountDetails() {
        return this.accountDetails;
    }

    public final TransferIsaSourceEntity copy(Provider provider, AccountDetails accountDetails) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(accountDetails, "accountDetails");
        return new TransferIsaSourceEntity(provider, accountDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaSourceEntity)) {
            return false;
        }
        TransferIsaSourceEntity transferIsaSourceEntity = (TransferIsaSourceEntity) other;
        return Intrinsics.areEqual(this.provider, transferIsaSourceEntity.provider) && Intrinsics.areEqual(this.accountDetails, transferIsaSourceEntity.accountDetails);
    }

    public int hashCode() {
        return (this.provider.hashCode() * 31) + this.accountDetails.hashCode();
    }

    public String toString() {
        return "TransferIsaSourceEntity(provider=" + this.provider + ", accountDetails=" + this.accountDetails + ")";
    }

    public TransferIsaSourceEntity(Provider provider, AccountDetails accountDetails) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(accountDetails, "accountDetails");
        this.provider = provider;
        this.accountDetails = accountDetails;
    }

    public final AccountDetails getAccountDetails() {
        return this.accountDetails;
    }

    public final Provider getProvider() {
        return this.provider;
    }

    /* compiled from: TransferIsaSourceEntity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$Provider;", "", "id", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Provider {
        private final String id;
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

    /* compiled from: TransferIsaSourceEntity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails;", "", "accountIdentifier", "", "currentValue", "", "currentYearContribution", "type", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails$Type;", "<init>", "(Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails$Type;)V", "getAccountIdentifier", "()Ljava/lang/String;", "getCurrentValue", "()Ljava/lang/Number;", "getCurrentYearContribution", "getType", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails$Type;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Type", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class AccountDetails {
        private final String accountIdentifier;
        private final Number currentValue;
        private final Number currentYearContribution;
        private final Type type;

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
        /* compiled from: TransferIsaSourceEntity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails$Type;", "", "<init>", "(Ljava/lang/String;I)V", "StocksAndShares", "Cash", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            public static final Type StocksAndShares = new Type("StocksAndShares", 0);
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

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private Type(String str, int i) {
            }
        }
    }
}
