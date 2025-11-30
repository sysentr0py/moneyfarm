package com.moneyfarm.sections.activities.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.activities.models.ActivityData;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Marker;

/* compiled from: Entry.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \b2\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry;", "Ljava/io/Serializable;", "<init>", "()V", "LoadMore", "Header", "InviteAFriendDiscount", "EntriesGroup", "Companion", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "Lcom/moneyfarm/sections/activities/models/Entry$Header;", "Lcom/moneyfarm/sections/activities/models/Entry$InviteAFriendDiscount;", "Lcom/moneyfarm/sections/activities/models/Entry$LoadMore;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class Entry implements Serializable {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    public /* synthetic */ Entry(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Entry() {
    }

    /* compiled from: Entry.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$LoadMore;", "Lcom/moneyfarm/sections/activities/models/Entry;", "text", "", "<init>", "(Ljava/lang/CharSequence;)V", "getText", "()Ljava/lang/CharSequence;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class LoadMore extends Entry {
        public static final int $stable = 8;
        private final CharSequence text;

        public static /* synthetic */ LoadMore copy$default(LoadMore loadMore, CharSequence charSequence, int i, Object obj) {
            if ((i & 1) != 0) {
                charSequence = loadMore.text;
            }
            return loadMore.copy(charSequence);
        }

        /* renamed from: component1, reason: from getter */
        public final CharSequence getText() {
            return this.text;
        }

        public final LoadMore copy(CharSequence text) {
            return new LoadMore(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadMore) && Intrinsics.areEqual(this.text, ((LoadMore) other).text);
        }

        public int hashCode() {
            CharSequence charSequence = this.text;
            if (charSequence == null) {
                return 0;
            }
            return charSequence.hashCode();
        }

        public String toString() {
            return "LoadMore(text=" + ((Object) this.text) + ")";
        }

        public LoadMore(CharSequence charSequence) {
            super(null);
            this.text = charSequence;
        }

        public final CharSequence getText() {
            return this.text;
        }
    }

    /* compiled from: Entry.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$Header;", "Lcom/moneyfarm/sections/activities/models/Entry;", "text", "", "<init>", "(Ljava/lang/CharSequence;)V", "getText", "()Ljava/lang/CharSequence;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Header extends Entry {
        public static final int $stable = 8;
        private final CharSequence text;

        public static /* synthetic */ Header copy$default(Header header, CharSequence charSequence, int i, Object obj) {
            if ((i & 1) != 0) {
                charSequence = header.text;
            }
            return header.copy(charSequence);
        }

        /* renamed from: component1, reason: from getter */
        public final CharSequence getText() {
            return this.text;
        }

        public final Header copy(CharSequence text) {
            return new Header(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Header) && Intrinsics.areEqual(this.text, ((Header) other).text);
        }

        public int hashCode() {
            CharSequence charSequence = this.text;
            if (charSequence == null) {
                return 0;
            }
            return charSequence.hashCode();
        }

        public String toString() {
            return "Header(text=" + ((Object) this.text) + ")";
        }

        public Header(CharSequence charSequence) {
            super(null);
            this.text = charSequence;
        }

        public final CharSequence getText() {
            return this.text;
        }
    }

    /* compiled from: Entry.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$InviteAFriendDiscount;", "Lcom/moneyfarm/sections/activities/models/Entry;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class InviteAFriendDiscount extends Entry {
        public static final int $stable = 0;

        public InviteAFriendDiscount() {
            super(null);
        }
    }

    /* compiled from: Entry.kt */
    @Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0018()*+,-./0123456789:;<=>?B3\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\b\u0010&\u001a\u00020$H\u0002J\f\u0010'\u001a\u00020$*\u00020\bH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\u001f\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0001\u0018@ABCDEFGHIJKLMNOPQRSTUVW¨\u0006X"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "Lcom/moneyfarm/sections/activities/models/Entry;", "category", "Lcom/moneyfarm/sections/activities/models/Category;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "cta", "Lcom/moneyfarm/sections/activities/models/CTA;", "<init>", "(Lcom/moneyfarm/sections/activities/models/Category;Ljava/lang/CharSequence;Ljava/util/List;Lcom/moneyfarm/sections/activities/models/CTA;)V", "getCategory", "()Lcom/moneyfarm/sections/activities/models/Category;", "getSubtitle", "()Ljava/lang/CharSequence;", "getActivities", "()Ljava/util/List;", "getCta", "()Lcom/moneyfarm/sections/activities/models/CTA;", "value", "", "getValue", "()Ljava/lang/String;", "purchasedAmountFormatted", "getPurchasedAmountFormatted", "soldAmountFormatted", "getSoldAmountFormatted", "amountFormatted", "getAmountFormatted", "amountLabelColorRes", "", "getAmountLabelColorRes", "()I", "getAmount", "Ljava/math/BigDecimal;", "getPurchaseAmount", "getSoldAmount", "calcFxRate", Profile.DEFAULT_PROFILE_NAME, "DefaultFee", "BondAccruedInterest", "BondCoupon", "BonusPayment", "CurrencyConversionFee", "AdvisoryFee", "CustodyFee", "Deposit", "Disinvestment", "Dividend", "Fee", "Investment", "Tax", "Trade", "AssetTransferIn", "AssetTransferOut", "CorporateActionCashFlow", "CorporateActionTrade", "TradingFees", "Withdrawal", "EarlyMaturity", "FinalMaturity", "PartialMaturity", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$AdvisoryFee;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$AssetTransferIn;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$AssetTransferOut;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$BondAccruedInterest;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$BondCoupon;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$BonusPayment;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$CorporateActionCashFlow;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$CorporateActionTrade;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$CurrencyConversionFee;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$CustodyFee;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Default;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$DefaultFee;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Deposit;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Disinvestment;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Dividend;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$EarlyMaturity;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Fee;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$FinalMaturity;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Investment;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$PartialMaturity;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Trade;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$TradingFees;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Withdrawal;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class EntriesGroup extends Entry {
        public static final int $stable = 8;
        private final List<ActivityData> activities;
        private final Category category;
        private final CTA cta;
        private final String purchasedAmountFormatted;
        private final String soldAmountFormatted;
        private final CharSequence subtitle;
        private final String value;

        /* compiled from: Entry.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ActivityData.Side.values().length];
                try {
                    iArr[ActivityData.Side.Sell.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ActivityData.Side.Buy.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ EntriesGroup(Category category, CharSequence charSequence, List list, CTA cta, DefaultConstructorMarker defaultConstructorMarker) {
            this(category, charSequence, list, cta);
        }

        private EntriesGroup(Category category, CharSequence charSequence, List<ActivityData> list, CTA cta) {
            super(null);
            String str;
            this.category = category;
            this.subtitle = charSequence;
            this.activities = list;
            this.cta = cta;
            this.purchasedAmountFormatted = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, getPurchaseAmount().abs(), false, null, 6, null);
            this.soldAmountFormatted = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, getSoldAmount().abs(), false, null, 6, null);
            BigDecimal amount = getAmount();
            boolean z = this instanceof Deposit;
            String str2 = Marker.ANY_NON_NULL_MARKER;
            if (z || (this instanceof Investment) || (this instanceof AssetTransferIn) || (this instanceof BonusPayment)) {
                str = Marker.ANY_NON_NULL_MARKER + MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, amount.abs(), false, null, 6, null);
            } else if ((this instanceof Dividend) || (this instanceof BondAccruedInterest) || (this instanceof BondCoupon) || (this instanceof Disinvestment) || (this instanceof Withdrawal) || (this instanceof AssetTransferOut) || (this instanceof Default) || (this instanceof DefaultFee) || (this instanceof CurrencyConversionFee) || (this instanceof CustodyFee) || (this instanceof Fee) || (this instanceof AdvisoryFee) || (this instanceof Tax) || (this instanceof TradingFees)) {
                str = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, amount, false, null, 6, null);
            } else if (this instanceof Trade) {
                if (Intrinsics.areEqual(getPurchaseAmount().abs(), BigDecimal.valueOf(0.0d))) {
                    str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12935getActivityItemTradeSellJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, getSoldAmount().abs(), false, null, 6, null)));
                } else if (Intrinsics.areEqual(getSoldAmount().abs(), BigDecimal.valueOf(0.0d))) {
                    str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12934getActivityItemTradeBuyJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, getPurchaseAmount().abs(), false, null, 6, null)));
                } else {
                    str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12935getActivityItemTradeSellJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, getSoldAmount().abs(), false, null, 6, null))) + StringUtils.LF + MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12934getActivityItemTradeBuyJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, getPurchaseAmount().abs(), false, null, 6, null)));
                }
            } else if ((this instanceof EarlyMaturity) || (this instanceof FinalMaturity) || (this instanceof PartialMaturity) || (this instanceof CorporateActionTrade)) {
                str = "";
            } else {
                if (!(this instanceof CorporateActionCashFlow)) {
                    throw new NoWhenBranchMatchedException();
                }
                str2 = amount.compareTo(BigDecimal.valueOf(0.0d)) < 0 ? InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER : str2;
                str = str2 + MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, amount.abs(), false, null, 6, null);
            }
            this.value = str;
        }

        public final List<ActivityData> getActivities() {
            return this.activities;
        }

        public final Category getCategory() {
            return this.category;
        }

        public final CTA getCta() {
            return this.cta;
        }

        public final CharSequence getSubtitle() {
            return this.subtitle;
        }

        public final String getValue() {
            return this.value;
        }

        public final String getPurchasedAmountFormatted() {
            return this.purchasedAmountFormatted;
        }

        public final String getSoldAmountFormatted() {
            return this.soldAmountFormatted;
        }

        public final String getAmountFormatted() {
            return MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, getAmount().abs(), false, null, 6, null);
        }

        public final int getAmountLabelColorRes() {
            if ((this instanceof Deposit) || (this instanceof Investment) || (this instanceof AssetTransferIn) || (this instanceof BonusPayment)) {
                return R.color.TextLabelPositive;
            }
            if ((this instanceof Disinvestment) || (this instanceof Withdrawal) || (this instanceof AssetTransferOut)) {
                return R.color.TextLabelNegative;
            }
            if ((this instanceof BondAccruedInterest) || (this instanceof BondCoupon) || (this instanceof CurrencyConversionFee) || (this instanceof CustodyFee) || (this instanceof Default) || (this instanceof DefaultFee) || (this instanceof Dividend) || (this instanceof Fee) || (this instanceof Tax) || (this instanceof Trade) || (this instanceof CorporateActionTrade) || (this instanceof AdvisoryFee) || (this instanceof TradingFees) || (this instanceof EarlyMaturity) || (this instanceof FinalMaturity) || (this instanceof PartialMaturity)) {
                return R.color.TextLabelRegular;
            }
            if (!(this instanceof CorporateActionCashFlow)) {
                throw new NoWhenBranchMatchedException();
            }
            if (getAmount().compareTo(BigDecimal.valueOf(0.0d)) < 0) {
                return R.color.TextLabelNegative;
            }
            return R.color.TextLabelPositive;
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Default;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Default extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Default(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.Default, charSequence, activities, null, null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$DefaultFee;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "category", "Lcom/moneyfarm/sections/activities/models/Category;", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Lcom/moneyfarm/sections/activities/models/Category;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class DefaultFee extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DefaultFee(CharSequence charSequence, Category category, List<ActivityData> activities) {
                super(category, charSequence, activities, null, null);
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$BondAccruedInterest;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class BondAccruedInterest extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BondAccruedInterest(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.BondAccruedInterest, charSequence, activities, null, null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$BondCoupon;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class BondCoupon extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BondCoupon(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.BondCoupon, charSequence, activities, null, null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$BonusPayment;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class BonusPayment extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BonusPayment(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.BonusPayment, charSequence, activities, null, null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$CurrencyConversionFee;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class CurrencyConversionFee extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CurrencyConversionFee(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.CurrencyConversionFee, charSequence, activities, Entry.Companion.getBillingCta(), null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$AdvisoryFee;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class AdvisoryFee extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AdvisoryFee(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.AdvisoryFee, charSequence, activities, Entry.Companion.getBillingCta(), null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$CustodyFee;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class CustodyFee extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CustodyFee(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.CustodyFee, charSequence, activities, Entry.Companion.getBillingCta(), null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Deposit;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Deposit extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Deposit(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.Deposit, charSequence, activities, null, null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Disinvestment;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Disinvestment extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Disinvestment(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.Disinvestment, charSequence, activities, null, null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Dividend;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Dividend extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Dividend(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.Dividend, charSequence, activities, null, null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Fee;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "category", "Lcom/moneyfarm/sections/activities/models/Category;", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Lcom/moneyfarm/sections/activities/models/Category;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Fee extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Fee(CharSequence charSequence, Category category, List<ActivityData> activities) {
                super(category, charSequence, activities, Entry.Companion.getBillingCta(), null);
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Investment;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Investment extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Investment(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.Investment, charSequence, activities, null, null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u000b\f\r\u000e\u000f\u0010B)\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\n\u0082\u0001\u0006\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "subCategory", "Lcom/moneyfarm/sections/activities/models/Category;", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Lcom/moneyfarm/sections/activities/models/Category;Ljava/util/List;)V", "CapitalGainsTax", "StampDutyTax", "DividendTax", "WithholdingAccruedInterestTax", "WithholdingCouponTax", "WithholdingIssueDiscountTax", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax$CapitalGainsTax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax$DividendTax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax$StampDutyTax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax$WithholdingAccruedInterestTax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax$WithholdingCouponTax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax$WithholdingIssueDiscountTax;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static abstract class Tax extends EntriesGroup {
            public static final int $stable = 8;

            public /* synthetic */ Tax(CharSequence charSequence, Category category, List list, DefaultConstructorMarker defaultConstructorMarker) {
                this(charSequence, category, list);
            }

            /* compiled from: Entry.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax$CapitalGainsTax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax;", "subtitle", "", "category", "Lcom/moneyfarm/sections/activities/models/Category;", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Lcom/moneyfarm/sections/activities/models/Category;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class CapitalGainsTax extends Tax {
                public static final int $stable = 8;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public CapitalGainsTax(CharSequence charSequence, Category category, List<ActivityData> activities) {
                    super(charSequence, category, activities, null);
                    Intrinsics.checkNotNullParameter(category, "category");
                    Intrinsics.checkNotNullParameter(activities, "activities");
                }
            }

            private Tax(CharSequence charSequence, Category category, List<ActivityData> list) {
                super(category, charSequence, list, null, null);
            }

            /* compiled from: Entry.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax$StampDutyTax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax;", "subtitle", "", "category", "Lcom/moneyfarm/sections/activities/models/Category;", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Lcom/moneyfarm/sections/activities/models/Category;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class StampDutyTax extends Tax {
                public static final int $stable = 8;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public StampDutyTax(CharSequence charSequence, Category category, List<ActivityData> activities) {
                    super(charSequence, category, activities, null);
                    Intrinsics.checkNotNullParameter(category, "category");
                    Intrinsics.checkNotNullParameter(activities, "activities");
                }
            }

            /* compiled from: Entry.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax$DividendTax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax;", "subtitle", "", "category", "Lcom/moneyfarm/sections/activities/models/Category;", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Lcom/moneyfarm/sections/activities/models/Category;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class DividendTax extends Tax {
                public static final int $stable = 8;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public DividendTax(CharSequence charSequence, Category category, List<ActivityData> activities) {
                    super(charSequence, category, activities, null);
                    Intrinsics.checkNotNullParameter(category, "category");
                    Intrinsics.checkNotNullParameter(activities, "activities");
                }
            }

            /* compiled from: Entry.kt */
            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax$WithholdingAccruedInterestTax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class WithholdingAccruedInterestTax extends Tax {
                public static final int $stable = 8;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public WithholdingAccruedInterestTax(CharSequence charSequence, List<ActivityData> activities) {
                    super(charSequence, Category.WithholdingAccruedInterestTax, activities, null);
                    Intrinsics.checkNotNullParameter(activities, "activities");
                }
            }

            /* compiled from: Entry.kt */
            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax$WithholdingCouponTax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class WithholdingCouponTax extends Tax {
                public static final int $stable = 8;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public WithholdingCouponTax(CharSequence charSequence, List<ActivityData> activities) {
                    super(charSequence, Category.WithholdingCouponTax, activities, null);
                    Intrinsics.checkNotNullParameter(activities, "activities");
                }
            }

            /* compiled from: Entry.kt */
            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax$WithholdingIssueDiscountTax;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Tax;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class WithholdingIssueDiscountTax extends Tax {
                public static final int $stable = 8;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public WithholdingIssueDiscountTax(CharSequence charSequence, List<ActivityData> activities) {
                    super(charSequence, Category.WithholdingIssueDiscountTax, activities, null);
                    Intrinsics.checkNotNullParameter(activities, "activities");
                }
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Trade;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Trade extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Trade(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.Trade, charSequence, activities, Entry.Companion.getTradeCta(), null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$AssetTransferIn;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class AssetTransferIn extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AssetTransferIn(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.AssetTransferIn, charSequence, activities, Entry.Companion.getTradeCta(), null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$AssetTransferOut;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class AssetTransferOut extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AssetTransferOut(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.AssetTransferOut, charSequence, activities, Entry.Companion.getTradeCta(), null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$CorporateActionCashFlow;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activity", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Lcom/moneyfarm/sections/activities/models/ActivityData;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class CorporateActionCashFlow extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CorporateActionCashFlow(CharSequence charSequence, ActivityData activity) {
                super(Category.CorporateAction, charSequence, CollectionsKt.listOf(activity), null, null);
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$CorporateActionTrade;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class CorporateActionTrade extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CorporateActionTrade(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.CorporateAction, charSequence, activities, Entry.Companion.getTradeCta(), null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$TradingFees;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class TradingFees extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TradingFees(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.TradingFees, charSequence, activities, null, null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$Withdrawal;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activities", "", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Withdrawal extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Withdrawal(CharSequence charSequence, List<ActivityData> activities) {
                super(Category.Withdrawal, charSequence, activities, Entry.Companion.getWithdrawalCta(), null);
                Intrinsics.checkNotNullParameter(activities, "activities");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$EarlyMaturity;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activity", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Lcom/moneyfarm/sections/activities/models/ActivityData;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class EarlyMaturity extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EarlyMaturity(CharSequence charSequence, ActivityData activity) {
                super(Category.EarlyMaturity, charSequence, CollectionsKt.listOf(activity), Entry.Companion.getTradeCta(), null);
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$FinalMaturity;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activity", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Lcom/moneyfarm/sections/activities/models/ActivityData;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class FinalMaturity extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FinalMaturity(CharSequence charSequence, ActivityData activity) {
                super(Category.FinalMaturity, charSequence, CollectionsKt.listOf(activity), Entry.Companion.getTradeCta(), null);
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        }

        /* compiled from: Entry.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup$PartialMaturity;", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "subtitle", "", "activity", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "<init>", "(Ljava/lang/CharSequence;Lcom/moneyfarm/sections/activities/models/ActivityData;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class PartialMaturity extends EntriesGroup {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PartialMaturity(CharSequence charSequence, ActivityData activity) {
                super(Category.PartialMaturity, charSequence, CollectionsKt.listOf(activity), Entry.Companion.getTradeCta(), null);
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        }

        private final BigDecimal getAmount() {
            List<ActivityData> list = this.activities;
            BigDecimal valueOf = BigDecimal.valueOf(0.0d);
            for (ActivityData activityData : list) {
                ActivityData.Side side = activityData.getSide();
                if ((side == null ? -1 : WhenMappings.$EnumSwitchMapping$0[side.ordinal()]) == 1) {
                    Intrinsics.checkNotNull(valueOf);
                    BigDecimal multiply = activityData.getAmount().multiply(calcFxRate(activityData));
                    Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
                    valueOf = valueOf.subtract(multiply);
                    Intrinsics.checkNotNullExpressionValue(valueOf, "subtract(...)");
                } else {
                    Intrinsics.checkNotNull(valueOf);
                    BigDecimal multiply2 = activityData.getAmount().multiply(calcFxRate(activityData));
                    Intrinsics.checkNotNullExpressionValue(multiply2, "multiply(...)");
                    valueOf = valueOf.add(multiply2);
                    Intrinsics.checkNotNullExpressionValue(valueOf, "add(...)");
                }
            }
            Intrinsics.checkNotNullExpressionValue(valueOf, "fold(...)");
            return valueOf;
        }

        private final BigDecimal getPurchaseAmount() {
            List<ActivityData> list = this.activities;
            BigDecimal valueOf = BigDecimal.valueOf(0.0d);
            for (ActivityData activityData : list) {
                ActivityData.Side side = activityData.getSide();
                if ((side == null ? -1 : WhenMappings.$EnumSwitchMapping$0[side.ordinal()]) == 2) {
                    Intrinsics.checkNotNull(valueOf);
                    BigDecimal multiply = activityData.getAmount().multiply(calcFxRate(activityData));
                    Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
                    valueOf = valueOf.add(multiply);
                    Intrinsics.checkNotNullExpressionValue(valueOf, "add(...)");
                }
            }
            Intrinsics.checkNotNullExpressionValue(valueOf, "fold(...)");
            return valueOf;
        }

        private final BigDecimal getSoldAmount() {
            List<ActivityData> list = this.activities;
            BigDecimal valueOf = BigDecimal.valueOf(0.0d);
            for (ActivityData activityData : list) {
                ActivityData.Side side = activityData.getSide();
                if ((side == null ? -1 : WhenMappings.$EnumSwitchMapping$0[side.ordinal()]) == 1) {
                    Intrinsics.checkNotNull(valueOf);
                    BigDecimal multiply = activityData.getAmount().multiply(calcFxRate(activityData));
                    Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
                    valueOf = valueOf.add(multiply);
                    Intrinsics.checkNotNullExpressionValue(valueOf, "add(...)");
                }
            }
            Intrinsics.checkNotNullExpressionValue(valueOf, "fold(...)");
            return valueOf;
        }

        private final BigDecimal calcFxRate(ActivityData activityData) {
            Number fxRate = activityData.getFxRate();
            if (fxRate == null) {
                fxRate = (Number) 1;
            }
            return new BigDecimal(String.valueOf(fxRate.doubleValue()));
        }
    }

    /* compiled from: Entry.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/activities/models/Entry$Companion;", "", "<init>", "()V", "BillingCta", "Lcom/moneyfarm/sections/activities/models/CTA;", "getBillingCta", "()Lcom/moneyfarm/sections/activities/models/CTA;", "TradeCta", "getTradeCta", "WithdrawalCta", "getWithdrawalCta", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CTA getBillingCta() {
            return new CTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12933getActivityItemMoreJxLJQgU(), new MfSParam[0]), CTAStyle.Link, CTAType.OnBillingClick);
        }

        public final CTA getTradeCta() {
            return new CTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12933getActivityItemMoreJxLJQgU(), new MfSParam[0]), CTAStyle.Link, CTAType.OnTradeClick);
        }

        public final CTA getWithdrawalCta() {
            return new CTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12933getActivityItemMoreJxLJQgU(), new MfSParam[0]), CTAStyle.Link, CTAType.OnWithdrawalClick);
        }
    }
}
