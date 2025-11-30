package com.moneyfarm.sections.activities.trade.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.activities.models.ActivityData;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: TradeDetailsSection.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection;", "", "Header", "Trades", "CorporateActionsInfo", "InfoCta", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$CorporateActionsInfo;", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$Header;", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$InfoCta;", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$Trades;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface TradeDetailsSection {

    /* compiled from: TradeDetailsSection.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\b\tR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\u0082\u0001\u0002\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$Header;", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection;", "portfolioName", "", "getPortfolioName", "()Ljava/lang/String;", StringLookupFactory.KEY_DATE, "getDate", "WithAmount", "WithBoughtAndSold", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$Header$WithAmount;", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$Header$WithBoughtAndSold;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Header extends TradeDetailsSection {
        String getDate();

        String getPortfolioName();

        /* compiled from: TradeDetailsSection.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$Header$WithAmount;", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$Header;", "portfolioName", "", StringLookupFactory.KEY_DATE, "label", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPortfolioName", "()Ljava/lang/String;", "getDate", "getLabel", "getAmount", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class WithAmount implements Header {
            public static final int $stable = 0;
            private final String amount;
            private final String date;
            private final String label;
            private final String portfolioName;

            public static /* synthetic */ WithAmount copy$default(WithAmount withAmount, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = withAmount.portfolioName;
                }
                if ((i & 2) != 0) {
                    str2 = withAmount.date;
                }
                if ((i & 4) != 0) {
                    str3 = withAmount.label;
                }
                if ((i & 8) != 0) {
                    str4 = withAmount.amount;
                }
                return withAmount.copy(str, str2, str3, str4);
            }

            /* renamed from: component1, reason: from getter */
            public final String getPortfolioName() {
                return this.portfolioName;
            }

            /* renamed from: component2, reason: from getter */
            public final String getDate() {
                return this.date;
            }

            /* renamed from: component3, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component4, reason: from getter */
            public final String getAmount() {
                return this.amount;
            }

            public final WithAmount copy(String portfolioName, String date, String label, String amount) {
                Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
                Intrinsics.checkNotNullParameter(date, "date");
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(amount, "amount");
                return new WithAmount(portfolioName, date, label, amount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WithAmount)) {
                    return false;
                }
                WithAmount withAmount = (WithAmount) other;
                return Intrinsics.areEqual(this.portfolioName, withAmount.portfolioName) && Intrinsics.areEqual(this.date, withAmount.date) && Intrinsics.areEqual(this.label, withAmount.label) && Intrinsics.areEqual(this.amount, withAmount.amount);
            }

            public int hashCode() {
                return (((((this.portfolioName.hashCode() * 31) + this.date.hashCode()) * 31) + this.label.hashCode()) * 31) + this.amount.hashCode();
            }

            public String toString() {
                return "WithAmount(portfolioName=" + this.portfolioName + ", date=" + this.date + ", label=" + this.label + ", amount=" + this.amount + ")";
            }

            public WithAmount(String portfolioName, String date, String label, String amount) {
                Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
                Intrinsics.checkNotNullParameter(date, "date");
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(amount, "amount");
                this.portfolioName = portfolioName;
                this.date = date;
                this.label = label;
                this.amount = amount;
            }

            public final String getAmount() {
                return this.amount;
            }

            @Override // com.moneyfarm.sections.activities.trade.models.TradeDetailsSection.Header
            public String getDate() {
                return this.date;
            }

            public final String getLabel() {
                return this.label;
            }

            @Override // com.moneyfarm.sections.activities.trade.models.TradeDetailsSection.Header
            public String getPortfolioName() {
                return this.portfolioName;
            }
        }

        /* compiled from: TradeDetailsSection.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$Header$WithBoughtAndSold;", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$Header;", "portfolioName", "", StringLookupFactory.KEY_DATE, "boughtLabel", "boughtAmount", "soldLabel", "soldAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPortfolioName", "()Ljava/lang/String;", "getDate", "getBoughtLabel", "getBoughtAmount", "getSoldLabel", "getSoldAmount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class WithBoughtAndSold implements Header {
            public static final int $stable = 0;
            private final String boughtAmount;
            private final String boughtLabel;
            private final String date;
            private final String portfolioName;
            private final String soldAmount;
            private final String soldLabel;

            public static /* synthetic */ WithBoughtAndSold copy$default(WithBoughtAndSold withBoughtAndSold, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = withBoughtAndSold.portfolioName;
                }
                if ((i & 2) != 0) {
                    str2 = withBoughtAndSold.date;
                }
                if ((i & 4) != 0) {
                    str3 = withBoughtAndSold.boughtLabel;
                }
                if ((i & 8) != 0) {
                    str4 = withBoughtAndSold.boughtAmount;
                }
                if ((i & 16) != 0) {
                    str5 = withBoughtAndSold.soldLabel;
                }
                if ((i & 32) != 0) {
                    str6 = withBoughtAndSold.soldAmount;
                }
                String str7 = str5;
                String str8 = str6;
                return withBoughtAndSold.copy(str, str2, str3, str4, str7, str8);
            }

            /* renamed from: component1, reason: from getter */
            public final String getPortfolioName() {
                return this.portfolioName;
            }

            /* renamed from: component2, reason: from getter */
            public final String getDate() {
                return this.date;
            }

            /* renamed from: component3, reason: from getter */
            public final String getBoughtLabel() {
                return this.boughtLabel;
            }

            /* renamed from: component4, reason: from getter */
            public final String getBoughtAmount() {
                return this.boughtAmount;
            }

            /* renamed from: component5, reason: from getter */
            public final String getSoldLabel() {
                return this.soldLabel;
            }

            /* renamed from: component6, reason: from getter */
            public final String getSoldAmount() {
                return this.soldAmount;
            }

            public final WithBoughtAndSold copy(String portfolioName, String date, String boughtLabel, String boughtAmount, String soldLabel, String soldAmount) {
                Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
                Intrinsics.checkNotNullParameter(date, "date");
                Intrinsics.checkNotNullParameter(boughtLabel, "boughtLabel");
                Intrinsics.checkNotNullParameter(boughtAmount, "boughtAmount");
                Intrinsics.checkNotNullParameter(soldLabel, "soldLabel");
                Intrinsics.checkNotNullParameter(soldAmount, "soldAmount");
                return new WithBoughtAndSold(portfolioName, date, boughtLabel, boughtAmount, soldLabel, soldAmount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WithBoughtAndSold)) {
                    return false;
                }
                WithBoughtAndSold withBoughtAndSold = (WithBoughtAndSold) other;
                return Intrinsics.areEqual(this.portfolioName, withBoughtAndSold.portfolioName) && Intrinsics.areEqual(this.date, withBoughtAndSold.date) && Intrinsics.areEqual(this.boughtLabel, withBoughtAndSold.boughtLabel) && Intrinsics.areEqual(this.boughtAmount, withBoughtAndSold.boughtAmount) && Intrinsics.areEqual(this.soldLabel, withBoughtAndSold.soldLabel) && Intrinsics.areEqual(this.soldAmount, withBoughtAndSold.soldAmount);
            }

            public int hashCode() {
                return (((((((((this.portfolioName.hashCode() * 31) + this.date.hashCode()) * 31) + this.boughtLabel.hashCode()) * 31) + this.boughtAmount.hashCode()) * 31) + this.soldLabel.hashCode()) * 31) + this.soldAmount.hashCode();
            }

            public String toString() {
                return "WithBoughtAndSold(portfolioName=" + this.portfolioName + ", date=" + this.date + ", boughtLabel=" + this.boughtLabel + ", boughtAmount=" + this.boughtAmount + ", soldLabel=" + this.soldLabel + ", soldAmount=" + this.soldAmount + ")";
            }

            public WithBoughtAndSold(String portfolioName, String date, String boughtLabel, String boughtAmount, String soldLabel, String soldAmount) {
                Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
                Intrinsics.checkNotNullParameter(date, "date");
                Intrinsics.checkNotNullParameter(boughtLabel, "boughtLabel");
                Intrinsics.checkNotNullParameter(boughtAmount, "boughtAmount");
                Intrinsics.checkNotNullParameter(soldLabel, "soldLabel");
                Intrinsics.checkNotNullParameter(soldAmount, "soldAmount");
                this.portfolioName = portfolioName;
                this.date = date;
                this.boughtLabel = boughtLabel;
                this.boughtAmount = boughtAmount;
                this.soldLabel = soldLabel;
                this.soldAmount = soldAmount;
            }

            public final String getBoughtAmount() {
                return this.boughtAmount;
            }

            public final String getBoughtLabel() {
                return this.boughtLabel;
            }

            @Override // com.moneyfarm.sections.activities.trade.models.TradeDetailsSection.Header
            public String getDate() {
                return this.date;
            }

            @Override // com.moneyfarm.sections.activities.trade.models.TradeDetailsSection.Header
            public String getPortfolioName() {
                return this.portfolioName;
            }

            public final String getSoldAmount() {
                return this.soldAmount;
            }

            public final String getSoldLabel() {
                return this.soldLabel;
            }
        }
    }

    /* compiled from: TradeDetailsSection.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$Trades;", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection;", "title", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Trades implements TradeDetailsSection {
        public static final int $stable = 8;
        private final List<ActivityData> entries;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Trades copy$default(Trades trades, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = trades.title;
            }
            if ((i & 2) != 0) {
                list = trades.entries;
            }
            return trades.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final List<ActivityData> component2() {
            return this.entries;
        }

        public final Trades copy(String title, List<ActivityData> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new Trades(title, entries);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Trades)) {
                return false;
            }
            Trades trades = (Trades) other;
            return Intrinsics.areEqual(this.title, trades.title) && Intrinsics.areEqual(this.entries, trades.entries);
        }

        public int hashCode() {
            String str = this.title;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.entries.hashCode();
        }

        public String toString() {
            return "Trades(title=" + this.title + ", entries=" + this.entries + ")";
        }

        public Trades(String str, List<ActivityData> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.title = str;
            this.entries = entries;
        }

        public final List<ActivityData> getEntries() {
            return this.entries;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: TradeDetailsSection.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$CorporateActionsInfo;", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CorporateActionsInfo implements TradeDetailsSection {
        public static final int $stable = 0;
        public static final CorporateActionsInfo INSTANCE = new CorporateActionsInfo();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CorporateActionsInfo)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1093439295;
        }

        public String toString() {
            return "CorporateActionsInfo";
        }

        private CorporateActionsInfo() {
        }
    }

    /* compiled from: TradeDetailsSection.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$InfoCta;", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection;", "label", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "sheetTitle", "sheetContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLabel-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getSheetTitle-JxLJQgU", "getSheetContent-JxLJQgU", "component1", "component1-JxLJQgU", "component2", "component2-JxLJQgU", "component3", "component3-JxLJQgU", "copy", "copy-zPC9UQk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$InfoCta;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class InfoCta implements TradeDetailsSection {
        public static final int $stable = 0;
        private final String label;
        private final String sheetContent;
        private final String sheetTitle;

        public /* synthetic */ InfoCta(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3);
        }

        /* renamed from: copy-zPC9UQk$default, reason: not valid java name */
        public static /* synthetic */ InfoCta m18175copyzPC9UQk$default(InfoCta infoCta, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = infoCta.label;
            }
            if ((i & 2) != 0) {
                str2 = infoCta.sheetTitle;
            }
            if ((i & 4) != 0) {
                str3 = infoCta.sheetContent;
            }
            return infoCta.m18179copyzPC9UQk(str, str2, str3);
        }

        /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2-JxLJQgU, reason: not valid java name and from getter */
        public final String getSheetTitle() {
            return this.sheetTitle;
        }

        /* renamed from: component3-JxLJQgU, reason: not valid java name and from getter */
        public final String getSheetContent() {
            return this.sheetContent;
        }

        /* renamed from: copy-zPC9UQk, reason: not valid java name */
        public final InfoCta m18179copyzPC9UQk(String label, String sheetTitle, String sheetContent) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(sheetTitle, "sheetTitle");
            Intrinsics.checkNotNullParameter(sheetContent, "sheetContent");
            return new InfoCta(label, sheetTitle, sheetContent, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InfoCta)) {
                return false;
            }
            InfoCta infoCta = (InfoCta) other;
            return MfSSmithersKey.m12706equalsimpl0(this.label, infoCta.label) && MfSSmithersKey.m12706equalsimpl0(this.sheetTitle, infoCta.sheetTitle) && MfSSmithersKey.m12706equalsimpl0(this.sheetContent, infoCta.sheetContent);
        }

        public int hashCode() {
            return (((MfSSmithersKey.m12707hashCodeimpl(this.label) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.sheetTitle)) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.sheetContent);
        }

        public String toString() {
            return "InfoCta(label=" + MfSSmithersKey.m12708toStringimpl(this.label) + ", sheetTitle=" + MfSSmithersKey.m12708toStringimpl(this.sheetTitle) + ", sheetContent=" + MfSSmithersKey.m12708toStringimpl(this.sheetContent) + ")";
        }

        private InfoCta(String label, String sheetTitle, String sheetContent) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(sheetTitle, "sheetTitle");
            Intrinsics.checkNotNullParameter(sheetContent, "sheetContent");
            this.label = label;
            this.sheetTitle = sheetTitle;
            this.sheetContent = sheetContent;
        }

        /* renamed from: getLabel-JxLJQgU, reason: not valid java name */
        public final String m18180getLabelJxLJQgU() {
            return this.label;
        }

        /* renamed from: getSheetContent-JxLJQgU, reason: not valid java name */
        public final String m18181getSheetContentJxLJQgU() {
            return this.sheetContent;
        }

        /* renamed from: getSheetTitle-JxLJQgU, reason: not valid java name */
        public final String m18182getSheetTitleJxLJQgU() {
            return this.sheetTitle;
        }
    }
}
