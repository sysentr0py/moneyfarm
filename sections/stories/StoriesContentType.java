package com.moneyfarm.sections.stories;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PlatformEntity;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoriesContentType.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\t\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u0082\u0001\t\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentType;", "", "AdviceAndExecution", "Esg", "IsaCash", "Jisa", "LifeInsurance", "LiquidityPlus", "RecurringInvestment", "ShareInvesting", "Thematics", "Lcom/moneyfarm/sections/stories/StoriesContentType$AdviceAndExecution;", "Lcom/moneyfarm/sections/stories/StoriesContentType$Esg;", "Lcom/moneyfarm/sections/stories/StoriesContentType$IsaCash;", "Lcom/moneyfarm/sections/stories/StoriesContentType$Jisa;", "Lcom/moneyfarm/sections/stories/StoriesContentType$LifeInsurance;", "Lcom/moneyfarm/sections/stories/StoriesContentType$LiquidityPlus;", "Lcom/moneyfarm/sections/stories/StoriesContentType$RecurringInvestment;", "Lcom/moneyfarm/sections/stories/StoriesContentType$ShareInvesting;", "Lcom/moneyfarm/sections/stories/StoriesContentType$Thematics;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface StoriesContentType {

    /* compiled from: StoriesContentType.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentType$AdviceAndExecution;", "Lcom/moneyfarm/sections/stories/StoriesContentType;", "portfolioApplicationId", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getPortfolioApplicationId", "()Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes11.dex */
    public static final class AdviceAndExecution implements StoriesContentType {
        private final String portfolioApplicationId;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ AdviceAndExecution m20893boximpl(String str) {
            return new AdviceAndExecution(str);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static String m20894constructorimpl(String str) {
            return str;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m20895equalsimpl(String str, Object obj) {
            return (obj instanceof AdviceAndExecution) && Intrinsics.areEqual(str, ((AdviceAndExecution) obj).m20899unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m20896equalsimpl0(String str, String str2) {
            return Intrinsics.areEqual(str, str2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m20897hashCodeimpl(String str) {
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m20898toStringimpl(String str) {
            return "AdviceAndExecution(portfolioApplicationId=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m20895equalsimpl(this.portfolioApplicationId, obj);
        }

        public int hashCode() {
            return m20897hashCodeimpl(this.portfolioApplicationId);
        }

        public String toString() {
            return m20898toStringimpl(this.portfolioApplicationId);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ String m20899unboximpl() {
            return this.portfolioApplicationId;
        }

        private /* synthetic */ AdviceAndExecution(String str) {
            this.portfolioApplicationId = str;
        }

        public final String getPortfolioApplicationId() {
            return this.portfolioApplicationId;
        }
    }

    /* compiled from: StoriesContentType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentType$Esg;", "Lcom/moneyfarm/sections/stories/StoriesContentType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Esg implements StoriesContentType {
        public static final int $stable = 0;
        public static final Esg INSTANCE = new Esg();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Esg)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -7504095;
        }

        public String toString() {
            return "Esg";
        }

        private Esg() {
        }
    }

    /* compiled from: StoriesContentType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentType$IsaCash;", "Lcom/moneyfarm/sections/stories/StoriesContentType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class IsaCash implements StoriesContentType {
        public static final int $stable = 0;
        public static final IsaCash INSTANCE = new IsaCash();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IsaCash)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1139496434;
        }

        public String toString() {
            return "IsaCash";
        }

        private IsaCash() {
        }
    }

    /* compiled from: StoriesContentType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentType$Jisa;", "Lcom/moneyfarm/sections/stories/StoriesContentType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Jisa implements StoriesContentType {
        public static final int $stable = 0;
        public static final Jisa INSTANCE = new Jisa();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Jisa)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -232487131;
        }

        public String toString() {
            return "Jisa";
        }

        private Jisa() {
        }
    }

    /* compiled from: StoriesContentType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentType$LifeInsurance;", "Lcom/moneyfarm/sections/stories/StoriesContentType;", "productIntroEnabled", "", "<init>", "(Z)V", "getProductIntroEnabled", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class LifeInsurance implements StoriesContentType {
        public static final int $stable = 0;
        private final boolean productIntroEnabled;

        public static /* synthetic */ LifeInsurance copy$default(LifeInsurance lifeInsurance, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = lifeInsurance.productIntroEnabled;
            }
            return lifeInsurance.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getProductIntroEnabled() {
            return this.productIntroEnabled;
        }

        public final LifeInsurance copy(boolean productIntroEnabled) {
            return new LifeInsurance(productIntroEnabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LifeInsurance) && this.productIntroEnabled == ((LifeInsurance) other).productIntroEnabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.productIntroEnabled);
        }

        public String toString() {
            return "LifeInsurance(productIntroEnabled=" + this.productIntroEnabled + ")";
        }

        public LifeInsurance(boolean z) {
            this.productIntroEnabled = z;
        }

        public final boolean getProductIntroEnabled() {
            return this.productIntroEnabled;
        }
    }

    /* compiled from: StoriesContentType.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentType$LiquidityPlus;", "Lcom/moneyfarm/sections/stories/StoriesContentType;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "portfolioId", "", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Ljava/lang/String;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getPortfolioId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class LiquidityPlus implements StoriesContentType {
        public static final int $stable = 0;
        private final PlatformEntity platform;
        private final String portfolioId;

        public static /* synthetic */ LiquidityPlus copy$default(LiquidityPlus liquidityPlus, PlatformEntity platformEntity, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                platformEntity = liquidityPlus.platform;
            }
            if ((i & 2) != 0) {
                str = liquidityPlus.portfolioId;
            }
            return liquidityPlus.copy(platformEntity, str);
        }

        /* renamed from: component1, reason: from getter */
        public final PlatformEntity getPlatform() {
            return this.platform;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final LiquidityPlus copy(PlatformEntity platform, String portfolioId) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            return new LiquidityPlus(platform, portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LiquidityPlus)) {
                return false;
            }
            LiquidityPlus liquidityPlus = (LiquidityPlus) other;
            return this.platform == liquidityPlus.platform && Intrinsics.areEqual(this.portfolioId, liquidityPlus.portfolioId);
        }

        public int hashCode() {
            int hashCode = this.platform.hashCode() * 31;
            String str = this.portfolioId;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "LiquidityPlus(platform=" + this.platform + ", portfolioId=" + this.portfolioId + ")";
        }

        public LiquidityPlus(PlatformEntity platform, String str) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.platform = platform;
            this.portfolioId = str;
        }

        public final PlatformEntity getPlatform() {
            return this.platform;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: StoriesContentType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentType$RecurringInvestment;", "Lcom/moneyfarm/sections/stories/StoriesContentType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class RecurringInvestment implements StoriesContentType {
        public static final int $stable = 0;
        public static final RecurringInvestment INSTANCE = new RecurringInvestment();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecurringInvestment)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 60846904;
        }

        public String toString() {
            return "RecurringInvestment";
        }

        private RecurringInvestment() {
        }
    }

    /* compiled from: StoriesContentType.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentType$ShareInvesting;", "Lcom/moneyfarm/sections/stories/StoriesContentType;", TypedValues.AttributesType.S_TARGET, "Lcom/moneyfarm/sections/stories/StoriesContentType$ShareInvesting$Target;", "<init>", "(Lcom/moneyfarm/sections/stories/StoriesContentType$ShareInvesting$Target;)V", "getTarget", "()Lcom/moneyfarm/sections/stories/StoriesContentType$ShareInvesting$Target;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "Target", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ShareInvesting implements StoriesContentType {
        public static final int $stable = 0;
        private final Target target;

        public static /* synthetic */ ShareInvesting copy$default(ShareInvesting shareInvesting, Target target, int i, Object obj) {
            if ((i & 1) != 0) {
                target = shareInvesting.target;
            }
            return shareInvesting.copy(target);
        }

        /* renamed from: component1, reason: from getter */
        public final Target getTarget() {
            return this.target;
        }

        public final ShareInvesting copy(Target target) {
            Intrinsics.checkNotNullParameter(target, "target");
            return new ShareInvesting(target);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShareInvesting) && this.target == ((ShareInvesting) other).target;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            return "ShareInvesting(target=" + this.target + ")";
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: StoriesContentType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentType$ShareInvesting$Target;", "", "<init>", "(Ljava/lang/String;I)V", "GiaIntro", "IsaIntro", "ShareInvestingIntroIt", "ShareInvestingIntroUk", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Target {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Target[] $VALUES;
            public static final Target GiaIntro = new Target("GiaIntro", 0);
            public static final Target IsaIntro = new Target("IsaIntro", 1);
            public static final Target ShareInvestingIntroIt = new Target("ShareInvestingIntroIt", 2);
            public static final Target ShareInvestingIntroUk = new Target("ShareInvestingIntroUk", 3);

            private static final /* synthetic */ Target[] $values() {
                return new Target[]{GiaIntro, IsaIntro, ShareInvestingIntroIt, ShareInvestingIntroUk};
            }

            public static EnumEntries<Target> getEntries() {
                return $ENTRIES;
            }

            public static Target valueOf(String str) {
                return (Target) Enum.valueOf(Target.class, str);
            }

            public static Target[] values() {
                return (Target[]) $VALUES.clone();
            }

            static {
                Target[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private Target(String str, int i) {
            }
        }

        public ShareInvesting(Target target) {
            Intrinsics.checkNotNullParameter(target, "target");
            this.target = target;
        }

        public final Target getTarget() {
            return this.target;
        }
    }

    /* compiled from: StoriesContentType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentType$Thematics;", "Lcom/moneyfarm/sections/stories/StoriesContentType;", "thematicJourneyEnabled", "", "thresholdMin", "Ljava/math/BigDecimal;", "<init>", "(ZLjava/math/BigDecimal;)V", "getThematicJourneyEnabled", "()Z", "getThresholdMin", "()Ljava/math/BigDecimal;", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Thematics implements StoriesContentType {
        public static final int $stable = 8;
        private final boolean thematicJourneyEnabled;
        private final BigDecimal thresholdMin;

        public static /* synthetic */ Thematics copy$default(Thematics thematics, boolean z, BigDecimal bigDecimal, int i, Object obj) {
            if ((i & 1) != 0) {
                z = thematics.thematicJourneyEnabled;
            }
            if ((i & 2) != 0) {
                bigDecimal = thematics.thresholdMin;
            }
            return thematics.copy(z, bigDecimal);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getThematicJourneyEnabled() {
            return this.thematicJourneyEnabled;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getThresholdMin() {
            return this.thresholdMin;
        }

        public final Thematics copy(boolean thematicJourneyEnabled, BigDecimal thresholdMin) {
            Intrinsics.checkNotNullParameter(thresholdMin, "thresholdMin");
            return new Thematics(thematicJourneyEnabled, thresholdMin);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Thematics)) {
                return false;
            }
            Thematics thematics = (Thematics) other;
            return this.thematicJourneyEnabled == thematics.thematicJourneyEnabled && Intrinsics.areEqual(this.thresholdMin, thematics.thresholdMin);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.thematicJourneyEnabled) * 31) + this.thresholdMin.hashCode();
        }

        public String toString() {
            return "Thematics(thematicJourneyEnabled=" + this.thematicJourneyEnabled + ", thresholdMin=" + this.thresholdMin + ")";
        }

        public Thematics(boolean z, BigDecimal thresholdMin) {
            Intrinsics.checkNotNullParameter(thresholdMin, "thresholdMin");
            this.thematicJourneyEnabled = z;
            this.thresholdMin = thresholdMin;
        }

        public final boolean getThematicJourneyEnabled() {
            return this.thematicJourneyEnabled;
        }

        public final BigDecimal getThresholdMin() {
            return this.thresholdMin;
        }
    }
}
