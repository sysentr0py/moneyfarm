package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioDefinition.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004:;<=B\u009f\u0001\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010*R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u0011\u0010\u0011\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010!R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b8\u00109\u0082\u0001\u0002>?¨\u0006@"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "", "id", "", "name", "account", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Account;", "canBeClosed", "", "marketValue", "", InvestmentStyleKt.CASH_KEY, "Ljava/math/BigDecimal;", "tradableCash", "reservedCash", "unsettledCash", "withdrawableCash", "netContribution", "assetClasses", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$AssetClass;", "holdings", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Status;", "portfolioType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "firstInvestmentOn", "investmentStrategy", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Account;ZLjava/lang/Number;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Number;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Status;Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;)V", "getId", "()Ljava/lang/String;", "getName", "getAccount", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Account;", "getCanBeClosed", "()Z", "getMarketValue", "()Ljava/lang/Number;", "getCash", "()Ljava/math/BigDecimal;", "getTradableCash", "getReservedCash", "getUnsettledCash", "getWithdrawableCash", "getNetContribution", "getAssetClasses", "()Ljava/util/List;", "getHoldings", "getStatus", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Status;", "getPortfolioType", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "getFirstInvestmentOn", "getInvestmentStrategy", "()Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "Status", "Account", "AssetClass", "Holding", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;", "Lcom/moneyfarm/domain/entities/portfolio/XoPortfolioEntity;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class PortfolioDefinition {
    private final Account account;
    private final List<AssetClass> assetClasses;
    private final boolean canBeClosed;
    private final BigDecimal cash;
    private final String firstInvestmentOn;
    private final List<Holding> holdings;
    private final String id;
    private final InvestmentStrategyEntity investmentStrategy;
    private final Number marketValue;
    private final String name;
    private final Number netContribution;
    private final PortfolioTypeEntity portfolioType;
    private final BigDecimal reservedCash;
    private final Status status;
    private final BigDecimal tradableCash;
    private final BigDecimal unsettledCash;
    private final BigDecimal withdrawableCash;

    public /* synthetic */ PortfolioDefinition(String str, String str2, Account account, boolean z, Number number, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, Number number2, List list, List list2, Status status, PortfolioTypeEntity portfolioTypeEntity, String str3, InvestmentStrategyEntity investmentStrategyEntity, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, account, z, number, bigDecimal, bigDecimal2, bigDecimal3, bigDecimal4, bigDecimal5, number2, list, list2, status, portfolioTypeEntity, str3, investmentStrategyEntity);
    }

    private PortfolioDefinition(String str, String str2, Account account, boolean z, Number number, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, Number number2, List<AssetClass> list, List<Holding> list2, Status status, PortfolioTypeEntity portfolioTypeEntity, String str3, InvestmentStrategyEntity investmentStrategyEntity) {
        this.id = str;
        this.name = str2;
        this.account = account;
        this.canBeClosed = z;
        this.marketValue = number;
        this.cash = bigDecimal;
        this.tradableCash = bigDecimal2;
        this.reservedCash = bigDecimal3;
        this.unsettledCash = bigDecimal4;
        this.withdrawableCash = bigDecimal5;
        this.netContribution = number2;
        this.assetClasses = list;
        this.holdings = list2;
        this.status = status;
        this.portfolioType = portfolioTypeEntity;
        this.firstInvestmentOn = str3;
        this.investmentStrategy = investmentStrategyEntity;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Account getAccount() {
        return this.account;
    }

    public final boolean getCanBeClosed() {
        return this.canBeClosed;
    }

    public final Number getMarketValue() {
        return this.marketValue;
    }

    public final BigDecimal getCash() {
        return this.cash;
    }

    public final BigDecimal getTradableCash() {
        return this.tradableCash;
    }

    public final BigDecimal getReservedCash() {
        return this.reservedCash;
    }

    public final BigDecimal getUnsettledCash() {
        return this.unsettledCash;
    }

    public final BigDecimal getWithdrawableCash() {
        return this.withdrawableCash;
    }

    public final Number getNetContribution() {
        return this.netContribution;
    }

    public final List<AssetClass> getAssetClasses() {
        return this.assetClasses;
    }

    public final List<Holding> getHoldings() {
        return this.holdings;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final PortfolioTypeEntity getPortfolioType() {
        return this.portfolioType;
    }

    public final String getFirstInvestmentOn() {
        return this.firstInvestmentOn;
    }

    public final InvestmentStrategyEntity getInvestmentStrategy() {
        return this.investmentStrategy;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioDefinition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Undefined", "Active", "Inactive", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Undefined = new Status("Undefined", 0);
        public static final Status Active = new Status("Active", 1);
        public static final Status Inactive = new Status("Inactive", 2);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Undefined, Active, Inactive};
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

        private Status(String str, int i) {
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: PortfolioDefinition.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Account;", "", "id", "", "product", "Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "currency", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/account/AccountProductEntity;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getProduct", "()Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "getCurrency", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Account {
        private final String currency;
        private final String id;
        private final AccountProductEntity product;

        public static /* synthetic */ Account copy$default(Account account, String str, AccountProductEntity accountProductEntity, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = account.id;
            }
            if ((i & 2) != 0) {
                accountProductEntity = account.product;
            }
            if ((i & 4) != 0) {
                str2 = account.currency;
            }
            return account.copy(str, accountProductEntity, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final AccountProductEntity getProduct() {
            return this.product;
        }

        /* renamed from: component3, reason: from getter */
        public final String getCurrency() {
            return this.currency;
        }

        public final Account copy(String id, AccountProductEntity product, String currency) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new Account(id, product, currency);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Account)) {
                return false;
            }
            Account account = (Account) other;
            return Intrinsics.areEqual(this.id, account.id) && Intrinsics.areEqual(this.product, account.product) && Intrinsics.areEqual(this.currency, account.currency);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.product.hashCode()) * 31) + this.currency.hashCode();
        }

        public String toString() {
            return "Account(id=" + this.id + ", product=" + this.product + ", currency=" + this.currency + ")";
        }

        public Account(String id, AccountProductEntity product, String currency) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.id = id;
            this.product = product;
            this.currency = currency;
        }

        public final String getCurrency() {
            return this.currency;
        }

        public final String getId() {
            return this.id;
        }

        public final AccountProductEntity getProduct() {
            return this.product;
        }
    }

    /* compiled from: PortfolioDefinition.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$AssetClass;", "", "id", "", "weight", "", "<init>", "(Ljava/lang/String;Ljava/lang/Number;)V", "getId", "()Ljava/lang/String;", "getWeight", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class AssetClass {
        private final String id;
        private final Number weight;

        public static /* synthetic */ AssetClass copy$default(AssetClass assetClass, String str, Number number, int i, Object obj) {
            if ((i & 1) != 0) {
                str = assetClass.id;
            }
            if ((i & 2) != 0) {
                number = assetClass.weight;
            }
            return assetClass.copy(str, number);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getWeight() {
            return this.weight;
        }

        public final AssetClass copy(String id, Number weight) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(weight, "weight");
            return new AssetClass(id, weight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssetClass)) {
                return false;
            }
            AssetClass assetClass = (AssetClass) other;
            return Intrinsics.areEqual(this.id, assetClass.id) && Intrinsics.areEqual(this.weight, assetClass.weight);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.weight.hashCode();
        }

        public String toString() {
            return "AssetClass(id=" + this.id + ", weight=" + this.weight + ")";
        }

        public AssetClass(String id, Number weight) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(weight, "weight");
            this.id = id;
            this.weight = weight;
        }

        public final String getId() {
            return this.id;
        }

        public final Number getWeight() {
            return this.weight;
        }
    }

    /* compiled from: PortfolioDefinition.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00018Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u008f\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u00069"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "", "instrument", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding$Instrument;", "quantity", "", "tradableQuantity", "price", "marketValue", "volumeWeightedAveragePriceNet", "volumeWeightedAveragePriceGross", "performanceNet", "performanceGross", "profitOrLossGross", "currency", "", "accruedInterest", "averageFxRate", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding$Instrument;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;)V", "getInstrument", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding$Instrument;", "getQuantity", "()Ljava/lang/Number;", "getTradableQuantity", "getPrice", "getMarketValue", "getVolumeWeightedAveragePriceNet", "getVolumeWeightedAveragePriceGross", "getPerformanceNet", "getPerformanceGross", "getProfitOrLossGross", "getCurrency", "()Ljava/lang/String;", "getAccruedInterest", "getAverageFxRate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Instrument", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Holding {
        private final Number accruedInterest;
        private final Number averageFxRate;
        private final String currency;
        private final Instrument instrument;
        private final Number marketValue;
        private final Number performanceGross;
        private final Number performanceNet;
        private final Number price;
        private final Number profitOrLossGross;
        private final Number quantity;
        private final Number tradableQuantity;
        private final Number volumeWeightedAveragePriceGross;
        private final Number volumeWeightedAveragePriceNet;

        public static /* synthetic */ Holding copy$default(Holding holding, Instrument instrument, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, Number number8, Number number9, String str, Number number10, Number number11, int i, Object obj) {
            if ((i & 1) != 0) {
                instrument = holding.instrument;
            }
            return holding.copy(instrument, (i & 2) != 0 ? holding.quantity : number, (i & 4) != 0 ? holding.tradableQuantity : number2, (i & 8) != 0 ? holding.price : number3, (i & 16) != 0 ? holding.marketValue : number4, (i & 32) != 0 ? holding.volumeWeightedAveragePriceNet : number5, (i & 64) != 0 ? holding.volumeWeightedAveragePriceGross : number6, (i & 128) != 0 ? holding.performanceNet : number7, (i & 256) != 0 ? holding.performanceGross : number8, (i & 512) != 0 ? holding.profitOrLossGross : number9, (i & 1024) != 0 ? holding.currency : str, (i & 2048) != 0 ? holding.accruedInterest : number10, (i & 4096) != 0 ? holding.averageFxRate : number11);
        }

        /* renamed from: component1, reason: from getter */
        public final Instrument getInstrument() {
            return this.instrument;
        }

        /* renamed from: component10, reason: from getter */
        public final Number getProfitOrLossGross() {
            return this.profitOrLossGross;
        }

        /* renamed from: component11, reason: from getter */
        public final String getCurrency() {
            return this.currency;
        }

        /* renamed from: component12, reason: from getter */
        public final Number getAccruedInterest() {
            return this.accruedInterest;
        }

        /* renamed from: component13, reason: from getter */
        public final Number getAverageFxRate() {
            return this.averageFxRate;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getQuantity() {
            return this.quantity;
        }

        /* renamed from: component3, reason: from getter */
        public final Number getTradableQuantity() {
            return this.tradableQuantity;
        }

        /* renamed from: component4, reason: from getter */
        public final Number getPrice() {
            return this.price;
        }

        /* renamed from: component5, reason: from getter */
        public final Number getMarketValue() {
            return this.marketValue;
        }

        /* renamed from: component6, reason: from getter */
        public final Number getVolumeWeightedAveragePriceNet() {
            return this.volumeWeightedAveragePriceNet;
        }

        /* renamed from: component7, reason: from getter */
        public final Number getVolumeWeightedAveragePriceGross() {
            return this.volumeWeightedAveragePriceGross;
        }

        /* renamed from: component8, reason: from getter */
        public final Number getPerformanceNet() {
            return this.performanceNet;
        }

        /* renamed from: component9, reason: from getter */
        public final Number getPerformanceGross() {
            return this.performanceGross;
        }

        public final Holding copy(Instrument instrument, Number quantity, Number tradableQuantity, Number price, Number marketValue, Number volumeWeightedAveragePriceNet, Number volumeWeightedAveragePriceGross, Number performanceNet, Number performanceGross, Number profitOrLossGross, String currency, Number accruedInterest, Number averageFxRate) {
            Intrinsics.checkNotNullParameter(instrument, "instrument");
            Intrinsics.checkNotNullParameter(quantity, "quantity");
            Intrinsics.checkNotNullParameter(tradableQuantity, "tradableQuantity");
            Intrinsics.checkNotNullParameter(price, "price");
            Intrinsics.checkNotNullParameter(marketValue, "marketValue");
            Intrinsics.checkNotNullParameter(volumeWeightedAveragePriceNet, "volumeWeightedAveragePriceNet");
            Intrinsics.checkNotNullParameter(volumeWeightedAveragePriceGross, "volumeWeightedAveragePriceGross");
            Intrinsics.checkNotNullParameter(performanceNet, "performanceNet");
            Intrinsics.checkNotNullParameter(performanceGross, "performanceGross");
            Intrinsics.checkNotNullParameter(profitOrLossGross, "profitOrLossGross");
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new Holding(instrument, quantity, tradableQuantity, price, marketValue, volumeWeightedAveragePriceNet, volumeWeightedAveragePriceGross, performanceNet, performanceGross, profitOrLossGross, currency, accruedInterest, averageFxRate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Holding)) {
                return false;
            }
            Holding holding = (Holding) other;
            return Intrinsics.areEqual(this.instrument, holding.instrument) && Intrinsics.areEqual(this.quantity, holding.quantity) && Intrinsics.areEqual(this.tradableQuantity, holding.tradableQuantity) && Intrinsics.areEqual(this.price, holding.price) && Intrinsics.areEqual(this.marketValue, holding.marketValue) && Intrinsics.areEqual(this.volumeWeightedAveragePriceNet, holding.volumeWeightedAveragePriceNet) && Intrinsics.areEqual(this.volumeWeightedAveragePriceGross, holding.volumeWeightedAveragePriceGross) && Intrinsics.areEqual(this.performanceNet, holding.performanceNet) && Intrinsics.areEqual(this.performanceGross, holding.performanceGross) && Intrinsics.areEqual(this.profitOrLossGross, holding.profitOrLossGross) && Intrinsics.areEqual(this.currency, holding.currency) && Intrinsics.areEqual(this.accruedInterest, holding.accruedInterest) && Intrinsics.areEqual(this.averageFxRate, holding.averageFxRate);
        }

        public int hashCode() {
            int hashCode = ((((((((((((((((((((this.instrument.hashCode() * 31) + this.quantity.hashCode()) * 31) + this.tradableQuantity.hashCode()) * 31) + this.price.hashCode()) * 31) + this.marketValue.hashCode()) * 31) + this.volumeWeightedAveragePriceNet.hashCode()) * 31) + this.volumeWeightedAveragePriceGross.hashCode()) * 31) + this.performanceNet.hashCode()) * 31) + this.performanceGross.hashCode()) * 31) + this.profitOrLossGross.hashCode()) * 31) + this.currency.hashCode()) * 31;
            Number number = this.accruedInterest;
            int hashCode2 = (hashCode + (number == null ? 0 : number.hashCode())) * 31;
            Number number2 = this.averageFxRate;
            return hashCode2 + (number2 != null ? number2.hashCode() : 0);
        }

        public String toString() {
            return "Holding(instrument=" + this.instrument + ", quantity=" + this.quantity + ", tradableQuantity=" + this.tradableQuantity + ", price=" + this.price + ", marketValue=" + this.marketValue + ", volumeWeightedAveragePriceNet=" + this.volumeWeightedAveragePriceNet + ", volumeWeightedAveragePriceGross=" + this.volumeWeightedAveragePriceGross + ", performanceNet=" + this.performanceNet + ", performanceGross=" + this.performanceGross + ", profitOrLossGross=" + this.profitOrLossGross + ", currency=" + this.currency + ", accruedInterest=" + this.accruedInterest + ", averageFxRate=" + this.averageFxRate + ")";
        }

        public Holding(Instrument instrument, Number quantity, Number tradableQuantity, Number price, Number marketValue, Number volumeWeightedAveragePriceNet, Number volumeWeightedAveragePriceGross, Number performanceNet, Number performanceGross, Number profitOrLossGross, String currency, Number number, Number number2) {
            Intrinsics.checkNotNullParameter(instrument, "instrument");
            Intrinsics.checkNotNullParameter(quantity, "quantity");
            Intrinsics.checkNotNullParameter(tradableQuantity, "tradableQuantity");
            Intrinsics.checkNotNullParameter(price, "price");
            Intrinsics.checkNotNullParameter(marketValue, "marketValue");
            Intrinsics.checkNotNullParameter(volumeWeightedAveragePriceNet, "volumeWeightedAveragePriceNet");
            Intrinsics.checkNotNullParameter(volumeWeightedAveragePriceGross, "volumeWeightedAveragePriceGross");
            Intrinsics.checkNotNullParameter(performanceNet, "performanceNet");
            Intrinsics.checkNotNullParameter(performanceGross, "performanceGross");
            Intrinsics.checkNotNullParameter(profitOrLossGross, "profitOrLossGross");
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.instrument = instrument;
            this.quantity = quantity;
            this.tradableQuantity = tradableQuantity;
            this.price = price;
            this.marketValue = marketValue;
            this.volumeWeightedAveragePriceNet = volumeWeightedAveragePriceNet;
            this.volumeWeightedAveragePriceGross = volumeWeightedAveragePriceGross;
            this.performanceNet = performanceNet;
            this.performanceGross = performanceGross;
            this.profitOrLossGross = profitOrLossGross;
            this.currency = currency;
            this.accruedInterest = number;
            this.averageFxRate = number2;
        }

        public final Instrument getInstrument() {
            return this.instrument;
        }

        public final Number getQuantity() {
            return this.quantity;
        }

        public final Number getTradableQuantity() {
            return this.tradableQuantity;
        }

        public final Number getPrice() {
            return this.price;
        }

        public final Number getMarketValue() {
            return this.marketValue;
        }

        public final Number getVolumeWeightedAveragePriceNet() {
            return this.volumeWeightedAveragePriceNet;
        }

        public final Number getVolumeWeightedAveragePriceGross() {
            return this.volumeWeightedAveragePriceGross;
        }

        public final Number getPerformanceNet() {
            return this.performanceNet;
        }

        public final Number getPerformanceGross() {
            return this.performanceGross;
        }

        public final Number getProfitOrLossGross() {
            return this.profitOrLossGross;
        }

        public final String getCurrency() {
            return this.currency;
        }

        public final Number getAccruedInterest() {
            return this.accruedInterest;
        }

        public final Number getAverageFxRate() {
            return this.averageFxRate;
        }

        /* compiled from: PortfolioDefinition.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J_\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding$Instrument;", "", "id", "", "name", "displayName", "isin", "assetClassId", "logo", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "currency", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getDisplayName", "getIsin", "getAssetClassId", "getLogo", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getCurrency", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Instrument {
            private final String assetClassId;
            private final AssetTypeEntity assetType;
            private final String currency;
            private final String displayName;
            private final String id;
            private final String isin;
            private final String logo;
            private final String name;

            public static /* synthetic */ Instrument copy$default(Instrument instrument, String str, String str2, String str3, String str4, String str5, String str6, AssetTypeEntity assetTypeEntity, String str7, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = instrument.id;
                }
                if ((i & 2) != 0) {
                    str2 = instrument.name;
                }
                if ((i & 4) != 0) {
                    str3 = instrument.displayName;
                }
                if ((i & 8) != 0) {
                    str4 = instrument.isin;
                }
                if ((i & 16) != 0) {
                    str5 = instrument.assetClassId;
                }
                if ((i & 32) != 0) {
                    str6 = instrument.logo;
                }
                if ((i & 64) != 0) {
                    assetTypeEntity = instrument.assetType;
                }
                if ((i & 128) != 0) {
                    str7 = instrument.currency;
                }
                AssetTypeEntity assetTypeEntity2 = assetTypeEntity;
                String str8 = str7;
                String str9 = str5;
                String str10 = str6;
                return instrument.copy(str, str2, str3, str4, str9, str10, assetTypeEntity2, str8);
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
            public final String getDisplayName() {
                return this.displayName;
            }

            /* renamed from: component4, reason: from getter */
            public final String getIsin() {
                return this.isin;
            }

            /* renamed from: component5, reason: from getter */
            public final String getAssetClassId() {
                return this.assetClassId;
            }

            /* renamed from: component6, reason: from getter */
            public final String getLogo() {
                return this.logo;
            }

            /* renamed from: component7, reason: from getter */
            public final AssetTypeEntity getAssetType() {
                return this.assetType;
            }

            /* renamed from: component8, reason: from getter */
            public final String getCurrency() {
                return this.currency;
            }

            public final Instrument copy(String id, String name, String displayName, String isin, String assetClassId, String logo, AssetTypeEntity assetType, String currency) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(isin, "isin");
                Intrinsics.checkNotNullParameter(assetClassId, "assetClassId");
                Intrinsics.checkNotNullParameter(assetType, "assetType");
                return new Instrument(id, name, displayName, isin, assetClassId, logo, assetType, currency);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Instrument)) {
                    return false;
                }
                Instrument instrument = (Instrument) other;
                return Intrinsics.areEqual(this.id, instrument.id) && Intrinsics.areEqual(this.name, instrument.name) && Intrinsics.areEqual(this.displayName, instrument.displayName) && Intrinsics.areEqual(this.isin, instrument.isin) && Intrinsics.areEqual(this.assetClassId, instrument.assetClassId) && Intrinsics.areEqual(this.logo, instrument.logo) && this.assetType == instrument.assetType && Intrinsics.areEqual(this.currency, instrument.currency);
            }

            public int hashCode() {
                int hashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
                String str = this.displayName;
                int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.isin.hashCode()) * 31) + this.assetClassId.hashCode()) * 31;
                String str2 = this.logo;
                int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.assetType.hashCode()) * 31;
                String str3 = this.currency;
                return hashCode3 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                return "Instrument(id=" + this.id + ", name=" + this.name + ", displayName=" + this.displayName + ", isin=" + this.isin + ", assetClassId=" + this.assetClassId + ", logo=" + this.logo + ", assetType=" + this.assetType + ", currency=" + this.currency + ")";
            }

            public Instrument(String id, String name, String str, String isin, String assetClassId, String str2, AssetTypeEntity assetType, String str3) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(isin, "isin");
                Intrinsics.checkNotNullParameter(assetClassId, "assetClassId");
                Intrinsics.checkNotNullParameter(assetType, "assetType");
                this.id = id;
                this.name = name;
                this.displayName = str;
                this.isin = isin;
                this.assetClassId = assetClassId;
                this.logo = str2;
                this.assetType = assetType;
                this.currency = str3;
            }

            public final String getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public final String getDisplayName() {
                return this.displayName;
            }

            public final String getIsin() {
                return this.isin;
            }

            public final String getAssetClassId() {
                return this.assetClassId;
            }

            public final String getLogo() {
                return this.logo;
            }

            public final AssetTypeEntity getAssetType() {
                return this.assetType;
            }

            public final String getCurrency() {
                return this.currency;
            }
        }
    }
}
