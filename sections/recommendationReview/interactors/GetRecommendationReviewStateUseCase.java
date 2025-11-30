package com.moneyfarm.sections.recommendationReview.interactors;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.AbsUseCase;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.PaymentMethodTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderFrequencyTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderStatusEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioSuitabilityTypeEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.recommendations.ModelPortfolioComponentsEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: GetRecommendationReviewStateUseCase.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 !2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u0010J*\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0014H\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001d\u001a\u00020\u001a*\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/interactors/GetRecommendationReviewStateUseCase;", "Lcom/moneyfarm/core/interactors/AbsUseCase;", "", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "portfolioRecommendationRepository", "Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;", "paymentRepository", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;Lcom/moneyfarm/domain/repository/PaymentRepository;)V", "execute", "input", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deprecatedSatellites", "", "selectedSatellites", "", "availableSatellites", "Lcom/moneyfarm/domain/entities/recommendations/ModelPortfolioComponentsEntity$Component;", "getTimeHorizon", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "timeHorizonYears", "", "portfolioType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "timeHorizonYearsFirstRecommendation", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;", "getTimeHorizonYearsFirstRecommendation", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;)I", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GetRecommendationReviewStateUseCase extends AbsUseCase<String, Either<? extends MfErrorEntity, ? extends RecommendationReviewState>> {
    public static final int MIN_SIPP_RECOMMENDATION_TIME_HORIZON_YEARS = 5;
    private final PaymentRepository paymentRepository;
    private final PortfolioRecommendationRepository portfolioRecommendationRepository;
    private final UserDataSource userDataSource;
    public static final int $stable = 8;

    /* compiled from: GetRecommendationReviewStateUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[PortfolioSuitabilityTypeEntity.values().length];
            try {
                iArr[PortfolioSuitabilityTypeEntity.UnsuitableConservative.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioSuitabilityTypeEntity.SuitableLowerRisk.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioSuitabilityTypeEntity.SuitableConservative.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PortfolioSuitabilityTypeEntity.SuitableRecommendedRisk.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PortfolioSuitabilityTypeEntity.SuitableHigherRisk.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PortfolioSuitabilityTypeEntity.SuitableAggressive.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PortfolioSuitabilityTypeEntity.UnsuitableAggressive.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ProductEntity.values().length];
            try {
                iArr2[ProductEntity.SIPPDiscretionaryV2FAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PortfolioTypeEntity.values().length];
            try {
                iArr3[PortfolioTypeEntity.SIPP.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[PortfolioTypeEntity.PIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[PortfolioTypeEntity.ISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[PortfolioTypeEntity.JISA.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[PortfolioTypeEntity.GIA.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[PortfolioTypeEntity.LIFE_INSURANCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Override // com.moneyfarm.core.interactors.AbsUseCase
    public /* bridge */ /* synthetic */ Object execute(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends RecommendationReviewState>> continuation) {
        return execute2(str, (Continuation<? super Either<? extends MfErrorEntity, RecommendationReviewState>>) continuation);
    }

    public GetRecommendationReviewStateUseCase(UserDataSource userDataSource, PortfolioRecommendationRepository portfolioRecommendationRepository, PaymentRepository paymentRepository) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(portfolioRecommendationRepository, "portfolioRecommendationRepository");
        Intrinsics.checkNotNullParameter(paymentRepository, "paymentRepository");
        this.userDataSource = userDataSource;
        this.portfolioRecommendationRepository = portfolioRecommendationRepository;
        this.paymentRepository = paymentRepository;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0026. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x064f A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0652 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x05f0 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x045d A[Catch: all -> 0x0933, RaiseCancellationException -> 0x0938, LOOP:4: B:121:0x0457->B:123:0x045d, LOOP_END, TryCatch #11 {RaiseCancellationException -> 0x0938, all -> 0x0933, blocks: (B:115:0x040c, B:117:0x0431, B:120:0x043c, B:121:0x0457, B:123:0x045d, B:125:0x046b, B:127:0x0477, B:130:0x0492, B:131:0x04b8, B:133:0x04be, B:135:0x04e4, B:139:0x0517, B:165:0x048e, B:166:0x0438, B:181:0x03c1), top: B:180:0x03c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04be A[Catch: all -> 0x0933, RaiseCancellationException -> 0x0938, LOOP:5: B:131:0x04b8->B:133:0x04be, LOOP_END, TryCatch #11 {RaiseCancellationException -> 0x0938, all -> 0x0933, blocks: (B:115:0x040c, B:117:0x0431, B:120:0x043c, B:121:0x0457, B:123:0x045d, B:125:0x046b, B:127:0x0477, B:130:0x0492, B:131:0x04b8, B:133:0x04be, B:135:0x04e4, B:139:0x0517, B:165:0x048e, B:166:0x0438, B:181:0x03c1), top: B:180:0x03c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03a3 A[Catch: all -> 0x010d, RaiseCancellationException -> 0x0111, TryCatch #13 {RaiseCancellationException -> 0x0111, all -> 0x010d, blocks: (B:141:0x0582, B:174:0x00fb, B:176:0x035e, B:178:0x03a3, B:179:0x03b9), top: B:173:0x00fb }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x05a6 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0249 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0268 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0642 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0646 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x07ef A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, LOOP:1: B:44:0x07e9->B:46:0x07ef, LOOP_END, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0824 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0828 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x08cd A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, LOOP:2: B:56:0x08c7->B:58:0x08cd, LOOP_END, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x08ed A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, LOOP:3: B:61:0x08e7->B:63:0x08ed, LOOP_END, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x082d A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x086f A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0876 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x06fc A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0700 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0729 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x074f A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0775 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0649 A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x064c A[Catch: all -> 0x0949, RaiseCancellationException -> 0x0952, TryCatch #15 {RaiseCancellationException -> 0x0952, all -> 0x0949, blocks: (B:13:0x0071, B:15:0x05a0, B:17:0x05a6, B:18:0x05b8, B:20:0x05be, B:24:0x05d5, B:26:0x05d9, B:27:0x0603, B:28:0x063f, B:29:0x0642, B:30:0x0921, B:31:0x0924, B:32:0x0646, B:33:0x0654, B:36:0x0669, B:37:0x0679, B:38:0x067c, B:39:0x06e4, B:40:0x06e7, B:41:0x067f, B:43:0x07a9, B:44:0x07e9, B:46:0x07ef, B:48:0x0801, B:49:0x0821, B:50:0x0824, B:51:0x0919, B:52:0x091c, B:53:0x0828, B:55:0x08aa, B:56:0x08c7, B:58:0x08cd, B:60:0x08dd, B:61:0x08e7, B:63:0x08ed, B:65:0x08fd, B:67:0x082d, B:68:0x086f, B:69:0x0876, B:70:0x068f, B:71:0x069f, B:72:0x06b2, B:73:0x06e8, B:74:0x06f9, B:75:0x06fc, B:76:0x091d, B:77:0x0920, B:78:0x0700, B:81:0x071e, B:83:0x0729, B:86:0x0745, B:88:0x074f, B:91:0x076b, B:93:0x0775, B:96:0x0791, B:98:0x0649, B:99:0x064c, B:100:0x064f, B:101:0x0652, B:102:0x05e5, B:106:0x05f0, B:108:0x05f4, B:109:0x0925, B:110:0x092a, B:191:0x0324, B:221:0x0243, B:223:0x0249, B:225:0x0255, B:226:0x027b, B:229:0x025d, B:230:0x0268, B:232:0x026c, B:233:0x0943, B:234:0x0948, B:253:0x01ec), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v47, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r15v13, types: [arrow.core.Either] */
    /* JADX WARN: Type inference failed for: r3v65, types: [arrow.core.Either] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r7v5, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r8v3, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r8v8, types: [arrow.core.raise.Raise] */
    /* renamed from: execute, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute2(String str, Continuation<? super Either<? extends MfErrorEntity, RecommendationReviewState>> continuation) {
        GetRecommendationReviewStateUseCase$execute$1 getRecommendationReviewStateUseCase$execute$1;
        GetRecommendationReviewStateUseCase$execute$1 getRecommendationReviewStateUseCase$execute$12;
        String str2;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        int i;
        int i2;
        int i3;
        int i4;
        Object portfolioDetail;
        String str3;
        int i5;
        DefaultRaise defaultRaise4;
        UserEntity userEntity;
        Raise raise;
        Either either;
        Either.Left left;
        Object account;
        DefaultRaise defaultRaise5;
        int i6;
        PortfolioEntity portfolioEntity;
        String str4;
        int i7;
        int i8;
        int i9;
        UserEntity userEntity2;
        Raise raise2;
        Object paymentOrders$default;
        AccountEntity accountEntity;
        int i10;
        DefaultRaise defaultRaise6;
        UserEntity userEntity3;
        PortfolioEntity portfolioEntity2;
        int i11;
        Raise raise3;
        Raise raise4;
        int i12;
        String str5;
        int i13;
        Object investmentOrders;
        PaginateEntity paginateEntity;
        AccountEntity accountEntity2;
        Raise raise5;
        DefaultRaise defaultRaise7;
        int i14;
        String str6;
        UserEntity userEntity4;
        int i15;
        PortfolioEntity portfolioEntity3;
        Raise raise6;
        InvestmentOrdersEntity investmentOrdersEntity;
        RecommendationReviewState.PortfolioProfile portfolioProfile;
        RecommendationReviewState.PortfolioProfile portfolioProfile2;
        Object modelPortfolioSatellites;
        String str7;
        int i16;
        Raise raise7;
        AccountEntity accountEntity3;
        InvestmentOrdersEntity investmentOrdersEntity2;
        PaginateEntity paginateEntity2;
        int i17;
        UserEntity userEntity5;
        RecommendationReviewState.PortfolioProfile portfolioProfile3;
        PortfolioEntity portfolioEntity4;
        Raise raise8;
        Object obj;
        Feature.ThematicSortedThemes.SortedThemesContract sortedThemesContract;
        Iterator it;
        Iterator it2;
        List<ModelPortfolioComponentsEntity.Component> sortedWith;
        int i18;
        Object askPortfolioRecommendations$default;
        List<ModelPortfolioComponentsEntity.Component> list;
        Set<String> set;
        String str8;
        DefaultRaise defaultRaise8;
        PortfolioEntity portfolioEntity5;
        Raise raise9;
        RecommendationReviewState.PortfolioProfile portfolioProfile4;
        PaginateEntity paginateEntity3;
        UserEntity userEntity6;
        AccountEntity accountEntity4;
        InvestmentOrdersEntity investmentOrdersEntity3;
        Either either2;
        Either.Left left2;
        PortfolioRecommendationsEntity.AvailablePortfolio availablePortfolio;
        RecommendationReviewState.PortfolioSuitabilityType portfolioSuitabilityType;
        int i19;
        char c;
        String m12700smithersCeaDx_A;
        Iterator it3;
        List listOf;
        Iterator it4;
        Iterator it5;
        char c2;
        Object obj2;
        GetRecommendationReviewStateUseCase getRecommendationReviewStateUseCase = this;
        try {
            if (continuation instanceof GetRecommendationReviewStateUseCase$execute$1) {
                getRecommendationReviewStateUseCase$execute$1 = (GetRecommendationReviewStateUseCase$execute$1) continuation;
                ?? r4 = -2147483648;
                ?? r42 = -2147483648;
                if ((getRecommendationReviewStateUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                    getRecommendationReviewStateUseCase$execute$1.label -= Integer.MIN_VALUE;
                    getRecommendationReviewStateUseCase$execute$12 = getRecommendationReviewStateUseCase$execute$1;
                    Object obj3 = getRecommendationReviewStateUseCase$execute$12.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (getRecommendationReviewStateUseCase$execute$12.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj3);
                            DefaultRaise defaultRaise9 = new DefaultRaise(false);
                            DefaultRaise defaultRaise10 = defaultRaise9;
                            UserDataSource userDataSource = getRecommendationReviewStateUseCase.userDataSource;
                            str2 = str;
                            getRecommendationReviewStateUseCase$execute$12.L$0 = str2;
                            getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise9;
                            getRecommendationReviewStateUseCase$execute$12.L$2 = defaultRaise10;
                            getRecommendationReviewStateUseCase$execute$12.L$3 = defaultRaise10;
                            getRecommendationReviewStateUseCase$execute$12.I$0 = 0;
                            getRecommendationReviewStateUseCase$execute$12.I$1 = 0;
                            getRecommendationReviewStateUseCase$execute$12.I$2 = 0;
                            getRecommendationReviewStateUseCase$execute$12.I$3 = 0;
                            getRecommendationReviewStateUseCase$execute$12.label = 1;
                            obj3 = userDataSource.getUser(getRecommendationReviewStateUseCase$execute$12);
                            if (obj3 != coroutine_suspended) {
                                defaultRaise = defaultRaise9;
                                defaultRaise2 = defaultRaise10;
                                defaultRaise3 = defaultRaise2;
                                i = 0;
                                i2 = 0;
                                i3 = 0;
                                i4 = 0;
                                UserEntity userEntity7 = (UserEntity) defaultRaise2.bind((Either) obj3);
                                UserDataSource userDataSource2 = getRecommendationReviewStateUseCase.userDataSource;
                                getRecommendationReviewStateUseCase$execute$12.L$0 = str2;
                                getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise;
                                getRecommendationReviewStateUseCase$execute$12.L$2 = defaultRaise3;
                                getRecommendationReviewStateUseCase$execute$12.L$3 = defaultRaise3;
                                getRecommendationReviewStateUseCase$execute$12.L$4 = userEntity7;
                                getRecommendationReviewStateUseCase$execute$12.I$0 = i4;
                                getRecommendationReviewStateUseCase$execute$12.I$1 = i3;
                                getRecommendationReviewStateUseCase$execute$12.I$2 = i2;
                                getRecommendationReviewStateUseCase$execute$12.I$3 = i;
                                getRecommendationReviewStateUseCase$execute$12.label = 2;
                                portfolioDetail = userDataSource2.getPortfolioDetail(str2, getRecommendationReviewStateUseCase$execute$12);
                                if (portfolioDetail != coroutine_suspended) {
                                    str3 = str2;
                                    i5 = i;
                                    defaultRaise4 = defaultRaise;
                                    userEntity = userEntity7;
                                    obj3 = portfolioDetail;
                                    raise = defaultRaise3;
                                    either = (Either) obj3;
                                    if (!(either instanceof Either.Right)) {
                                        PortfolioDefinition portfolioDefinition = (PortfolioDefinition) ((Either.Right) either).getValue();
                                        left = portfolioDefinition instanceof PortfolioEntity ? new Either.Right(portfolioDefinition) : new Either.Left(MfErrorEntity.IncompatiblePortfolio.INSTANCE);
                                    } else {
                                        if (!(either instanceof Either.Left)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        left = new Either.Left((MfErrorEntity) ((Either.Left) either).getValue());
                                    }
                                    PortfolioEntity portfolioEntity6 = (PortfolioEntity) defaultRaise3.bind(left);
                                    UserDataSource userDataSource3 = getRecommendationReviewStateUseCase.userDataSource;
                                    String id = portfolioEntity6.getAccount().getId();
                                    getRecommendationReviewStateUseCase$execute$12.L$0 = str3;
                                    getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise4;
                                    getRecommendationReviewStateUseCase$execute$12.L$2 = raise;
                                    getRecommendationReviewStateUseCase$execute$12.L$3 = raise;
                                    getRecommendationReviewStateUseCase$execute$12.L$4 = userEntity;
                                    getRecommendationReviewStateUseCase$execute$12.L$5 = portfolioEntity6;
                                    getRecommendationReviewStateUseCase$execute$12.I$0 = i4;
                                    getRecommendationReviewStateUseCase$execute$12.I$1 = i3;
                                    getRecommendationReviewStateUseCase$execute$12.I$2 = i2;
                                    getRecommendationReviewStateUseCase$execute$12.I$3 = i5;
                                    getRecommendationReviewStateUseCase$execute$12.label = 3;
                                    account = userDataSource3.getAccount(id, getRecommendationReviewStateUseCase$execute$12);
                                    if (account != coroutine_suspended) {
                                        defaultRaise5 = defaultRaise4;
                                        i6 = i3;
                                        portfolioEntity = portfolioEntity6;
                                        obj3 = account;
                                        str4 = str3;
                                        i7 = i5;
                                        i8 = i2;
                                        i9 = i4;
                                        userEntity2 = userEntity;
                                        raise2 = raise;
                                        try {
                                            AccountEntity accountEntity5 = (AccountEntity) raise2.bind((Either) obj3);
                                            PaymentRepository paymentRepository = getRecommendationReviewStateUseCase.paymentRepository;
                                            Integer boxInt = Boxing.boxInt(0);
                                            Set of = SetsKt.setOf(PaymentOrderStatusEntity.Accepted);
                                            Set of2 = SetsKt.setOf(PaymentOrderFrequencyTypeEntity.Monthly);
                                            Set of3 = SetsKt.setOf(PaymentMethodTypeEntity.DirectDebit);
                                            getRecommendationReviewStateUseCase$execute$12.L$0 = str4;
                                            getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise5;
                                            getRecommendationReviewStateUseCase$execute$12.L$2 = raise;
                                            getRecommendationReviewStateUseCase$execute$12.L$3 = raise;
                                            getRecommendationReviewStateUseCase$execute$12.L$4 = userEntity2;
                                            getRecommendationReviewStateUseCase$execute$12.L$5 = accountEntity5;
                                            getRecommendationReviewStateUseCase$execute$12.L$6 = portfolioEntity;
                                            getRecommendationReviewStateUseCase$execute$12.I$0 = i9;
                                            getRecommendationReviewStateUseCase$execute$12.I$1 = i6;
                                            getRecommendationReviewStateUseCase$execute$12.I$2 = i8;
                                            getRecommendationReviewStateUseCase$execute$12.I$3 = i7;
                                            getRecommendationReviewStateUseCase$execute$12.label = 4;
                                            Raise raise10 = raise;
                                            int i20 = i9;
                                            String str9 = str4;
                                            PortfolioEntity portfolioEntity7 = portfolioEntity;
                                            int i21 = i8;
                                            int i22 = i6;
                                            UserEntity userEntity8 = userEntity2;
                                            paymentOrders$default = PaymentRepository.getPaymentOrders$default(paymentRepository, boxInt, null, str9, of, of2, of3, getRecommendationReviewStateUseCase$execute$12, 2, null);
                                            if (paymentOrders$default != coroutine_suspended) {
                                                accountEntity = accountEntity5;
                                                obj3 = paymentOrders$default;
                                                i10 = i7;
                                                defaultRaise6 = defaultRaise5;
                                                userEntity3 = userEntity8;
                                                portfolioEntity2 = portfolioEntity7;
                                                i11 = i21;
                                                raise3 = raise10;
                                                raise4 = raise3;
                                                i12 = i20;
                                                str5 = str9;
                                                i13 = i22;
                                                PaginateEntity paginateEntity4 = (PaginateEntity) raise3.bind((Either) obj3);
                                                PaymentRepository paymentRepository2 = getRecommendationReviewStateUseCase.paymentRepository;
                                                getRecommendationReviewStateUseCase$execute$12.L$0 = str5;
                                                getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise6;
                                                getRecommendationReviewStateUseCase$execute$12.L$2 = raise4;
                                                getRecommendationReviewStateUseCase$execute$12.L$3 = raise4;
                                                getRecommendationReviewStateUseCase$execute$12.L$4 = userEntity3;
                                                getRecommendationReviewStateUseCase$execute$12.L$5 = accountEntity;
                                                getRecommendationReviewStateUseCase$execute$12.L$6 = paginateEntity4;
                                                getRecommendationReviewStateUseCase$execute$12.L$7 = portfolioEntity2;
                                                getRecommendationReviewStateUseCase$execute$12.I$0 = i12;
                                                getRecommendationReviewStateUseCase$execute$12.I$1 = i13;
                                                getRecommendationReviewStateUseCase$execute$12.I$2 = i11;
                                                getRecommendationReviewStateUseCase$execute$12.I$3 = i10;
                                                getRecommendationReviewStateUseCase$execute$12.label = 5;
                                                investmentOrders = paymentRepository2.getInvestmentOrders(true, str5, getRecommendationReviewStateUseCase$execute$12);
                                                if (investmentOrders != coroutine_suspended) {
                                                    AccountEntity accountEntity6 = accountEntity;
                                                    paginateEntity = paginateEntity4;
                                                    obj3 = investmentOrders;
                                                    accountEntity2 = accountEntity6;
                                                    raise5 = raise4;
                                                    defaultRaise7 = defaultRaise6;
                                                    i14 = i10;
                                                    str6 = str5;
                                                    userEntity4 = userEntity3;
                                                    i15 = i12;
                                                    portfolioEntity3 = portfolioEntity2;
                                                    raise6 = raise5;
                                                    investmentOrdersEntity = (InvestmentOrdersEntity) raise5.bind((Either) obj3);
                                                    portfolioProfile = new RecommendationReviewState.PortfolioProfile(getRecommendationReviewStateUseCase.getTimeHorizon(portfolioEntity3.getTimeHorizonYears(), accountEntity2.getProduct().getInvestmentType()), portfolioEntity3.getRecommendation().getRiskLevel(), portfolioEntity3.getRecommendation().getInvestmentStyle(), portfolioEntity3.getRecommendation().getInvestmentAllocation(), portfolioEntity3.getRecommendation().getSatellites());
                                                    if (!portfolioProfile.isSuitableForThematics()) {
                                                        portfolioProfile = RecommendationReviewState.PortfolioProfile.copy$default(portfolioProfile, null, 0, null, null, CollectionsKt.emptyList(), 15, null);
                                                    }
                                                    portfolioProfile2 = portfolioProfile;
                                                    PortfolioRecommendationRepository portfolioRecommendationRepository = getRecommendationReviewStateUseCase.portfolioRecommendationRepository;
                                                    try {
                                                        String id2 = accountEntity2.getProduct().getId();
                                                        PlatformEntity platform = userEntity4.getPlatform();
                                                        getRecommendationReviewStateUseCase$execute$12.L$0 = str6;
                                                        getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise7;
                                                        getRecommendationReviewStateUseCase$execute$12.L$2 = raise6;
                                                        getRecommendationReviewStateUseCase$execute$12.L$3 = raise6;
                                                        getRecommendationReviewStateUseCase$execute$12.L$4 = userEntity4;
                                                        getRecommendationReviewStateUseCase$execute$12.L$5 = accountEntity2;
                                                        getRecommendationReviewStateUseCase$execute$12.L$6 = paginateEntity;
                                                        getRecommendationReviewStateUseCase$execute$12.L$7 = investmentOrdersEntity;
                                                        getRecommendationReviewStateUseCase$execute$12.L$8 = portfolioProfile2;
                                                        getRecommendationReviewStateUseCase$execute$12.L$9 = portfolioEntity3;
                                                        getRecommendationReviewStateUseCase$execute$12.I$0 = i15;
                                                        getRecommendationReviewStateUseCase$execute$12.I$1 = i13;
                                                        getRecommendationReviewStateUseCase$execute$12.I$2 = i11;
                                                        getRecommendationReviewStateUseCase$execute$12.I$3 = i14;
                                                        getRecommendationReviewStateUseCase$execute$12.label = 6;
                                                        modelPortfolioSatellites = portfolioRecommendationRepository.getModelPortfolioSatellites(id2, platform, getRecommendationReviewStateUseCase$execute$12);
                                                        coroutine_suspended = coroutine_suspended;
                                                        if (modelPortfolioSatellites == coroutine_suspended) {
                                                            int i23 = i14;
                                                            str7 = str6;
                                                            i16 = i23;
                                                            raise7 = raise6;
                                                            accountEntity3 = accountEntity2;
                                                            investmentOrdersEntity2 = investmentOrdersEntity;
                                                            obj3 = modelPortfolioSatellites;
                                                            paginateEntity2 = paginateEntity;
                                                            i17 = i15;
                                                            userEntity5 = userEntity4;
                                                            portfolioProfile3 = portfolioProfile2;
                                                            portfolioEntity4 = portfolioEntity3;
                                                            raise8 = raise7;
                                                            ModelPortfolioComponentsEntity modelPortfolioComponentsEntity = (ModelPortfolioComponentsEntity) raise8.bind((Either) obj3);
                                                            obj = coroutine_suspended;
                                                            int i24 = i16;
                                                            sortedThemesContract = (Feature.ThematicSortedThemes.SortedThemesContract) FeatureProviders.INSTANCE.getBehaviourConfigOrNull(new Feature.ThematicSortedThemes(), Reflection.getOrCreateKotlinClass(Feature.ThematicSortedThemes.SortedThemesContract.class));
                                                            if (sortedThemesContract != null || (r2 = sortedThemesContract.getThemes()) == null) {
                                                                List<String> emptyList = CollectionsKt.emptyList();
                                                            }
                                                            List<ModelPortfolioComponentsEntity.Component> components = modelPortfolioComponentsEntity.getComponents();
                                                            List<String> list2 = emptyList;
                                                            int i25 = i11;
                                                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(components, 10));
                                                            it = components.iterator();
                                                            while (it.hasNext()) {
                                                                arrayList.add(((ModelPortfolioComponentsEntity.Component) it.next()).getId());
                                                            }
                                                            ArrayList arrayList2 = arrayList;
                                                            List<String> emptyList2 = (arrayList2.size() == list2.size() || !Intrinsics.areEqual(CollectionsKt.toSet(list2), CollectionsKt.toSet(arrayList2))) ? CollectionsKt.emptyList() : list2;
                                                            List<ModelPortfolioComponentsEntity.Component> components2 = modelPortfolioComponentsEntity.getComponents();
                                                            Iterable withIndex = CollectionsKt.withIndex(emptyList2);
                                                            List<String> list3 = emptyList2;
                                                            final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(withIndex, 10)), 16));
                                                            it2 = withIndex.iterator();
                                                            while (it2.hasNext()) {
                                                                IndexedValue indexedValue = (IndexedValue) it2.next();
                                                                Iterator it6 = it2;
                                                                Pair pair = TuplesKt.to(indexedValue.component2(), Boxing.boxInt(indexedValue.getIndex()));
                                                                linkedHashMap.put(pair.getFirst(), pair.getSecond());
                                                                it2 = it6;
                                                            }
                                                            final Comparator nullsLast = ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder());
                                                            sortedWith = CollectionsKt.sortedWith(components2, new Comparator() { // from class: com.moneyfarm.sections.recommendationReview.interactors.GetRecommendationReviewStateUseCase$execute$lambda$13$$inlined$sortByList$1
                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                @Override // java.util.Comparator
                                                                public final int compare(T t, T t2) {
                                                                    return nullsLast.compare((Integer) linkedHashMap.get(((ModelPortfolioComponentsEntity.Component) t).getId()), (Integer) linkedHashMap.get(((ModelPortfolioComponentsEntity.Component) t2).getId()));
                                                                }
                                                            });
                                                            try {
                                                                Set<String> deprecatedSatellites = deprecatedSatellites(portfolioProfile3.getSelectedSatellites(), sortedWith);
                                                                PortfolioRecommendationRepository portfolioRecommendationRepository2 = this.portfolioRecommendationRepository;
                                                                int timeHorizonYearsFirstRecommendation = getTimeHorizonYearsFirstRecommendation(portfolioEntity4);
                                                                InvestmentAllocationEntity investmentAllocation = portfolioProfile3.getInvestmentAllocation();
                                                                InvestmentStyleEntity investmentStyle = portfolioProfile3.getInvestmentStyle();
                                                                List minus = CollectionsKt.minus((Iterable) portfolioProfile3.getSelectedSatellites(), (Iterable) deprecatedSatellites);
                                                                getRecommendationReviewStateUseCase$execute$12.L$0 = str7;
                                                                getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise7;
                                                                getRecommendationReviewStateUseCase$execute$12.L$2 = SpillingKt.nullOutSpilledVariable(raise7);
                                                                Raise raise11 = raise7;
                                                                getRecommendationReviewStateUseCase$execute$12.L$3 = raise11;
                                                                getRecommendationReviewStateUseCase$execute$12.L$4 = userEntity5;
                                                                getRecommendationReviewStateUseCase$execute$12.L$5 = accountEntity3;
                                                                getRecommendationReviewStateUseCase$execute$12.L$6 = paginateEntity2;
                                                                getRecommendationReviewStateUseCase$execute$12.L$7 = investmentOrdersEntity2;
                                                                getRecommendationReviewStateUseCase$execute$12.L$8 = portfolioProfile3;
                                                                getRecommendationReviewStateUseCase$execute$12.L$9 = SpillingKt.nullOutSpilledVariable(modelPortfolioComponentsEntity);
                                                                getRecommendationReviewStateUseCase$execute$12.L$10 = portfolioEntity4;
                                                                getRecommendationReviewStateUseCase$execute$12.L$11 = SpillingKt.nullOutSpilledVariable(list3);
                                                                getRecommendationReviewStateUseCase$execute$12.L$12 = sortedWith;
                                                                getRecommendationReviewStateUseCase$execute$12.L$13 = deprecatedSatellites;
                                                                getRecommendationReviewStateUseCase$execute$12.I$0 = i17;
                                                                getRecommendationReviewStateUseCase$execute$12.I$1 = i13;
                                                                getRecommendationReviewStateUseCase$execute$12.I$2 = i25;
                                                                getRecommendationReviewStateUseCase$execute$12.I$3 = i24;
                                                                getRecommendationReviewStateUseCase$execute$12.label = 7;
                                                                InvestmentOrdersEntity investmentOrdersEntity4 = investmentOrdersEntity2;
                                                                UserEntity userEntity9 = userEntity5;
                                                                AccountEntity accountEntity7 = accountEntity3;
                                                                PaginateEntity paginateEntity5 = paginateEntity2;
                                                                i18 = 1;
                                                                getRecommendationReviewStateUseCase = this;
                                                                RecommendationReviewState.PortfolioProfile portfolioProfile5 = portfolioProfile3;
                                                                askPortfolioRecommendations$default = PortfolioRecommendationRepository.askPortfolioRecommendations$default(portfolioRecommendationRepository2, str7, timeHorizonYearsFirstRecommendation, investmentStyle, investmentAllocation, minus, null, null, getRecommendationReviewStateUseCase$execute$12, 96, null);
                                                                if (askPortfolioRecommendations$default != obj) {
                                                                    return obj;
                                                                }
                                                                list = sortedWith;
                                                                set = deprecatedSatellites;
                                                                obj3 = askPortfolioRecommendations$default;
                                                                str8 = str7;
                                                                defaultRaise8 = defaultRaise7;
                                                                portfolioEntity5 = portfolioEntity4;
                                                                raise9 = raise11;
                                                                portfolioProfile4 = portfolioProfile5;
                                                                paginateEntity3 = paginateEntity5;
                                                                userEntity6 = userEntity9;
                                                                accountEntity4 = accountEntity7;
                                                                investmentOrdersEntity3 = investmentOrdersEntity4;
                                                                either2 = (Either) obj3;
                                                                if (!(either2 instanceof Either.Right)) {
                                                                    PortfolioRecommendationsEntity portfolioRecommendationsEntity = (PortfolioRecommendationsEntity) ((Either.Right) either2).getValue();
                                                                    Iterator it7 = portfolioRecommendationsEntity.getAvailablePortfolios().iterator();
                                                                    while (true) {
                                                                        if (it7.hasNext()) {
                                                                            obj2 = it7.next();
                                                                            if (((PortfolioRecommendationsEntity.AvailablePortfolio) obj2).getRiskLevel() == portfolioEntity5.getRecommendation().getRiskLevel()) {
                                                                            }
                                                                        } else {
                                                                            obj2 = null;
                                                                        }
                                                                    }
                                                                    PortfolioRecommendationsEntity.AvailablePortfolio availablePortfolio2 = (PortfolioRecommendationsEntity.AvailablePortfolio) obj2;
                                                                    left2 = availablePortfolio2 != null ? new Either.Right(TuplesKt.to(portfolioRecommendationsEntity, availablePortfolio2)) : new Either.Left(MfErrorEntity.IncompatiblePortfolio.INSTANCE);
                                                                } else {
                                                                    if (!(either2 instanceof Either.Left)) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    left2 = new Either.Left((MfErrorEntity) ((Either.Left) either2).getValue());
                                                                }
                                                                Pair pair2 = (Pair) raise9.bind(left2);
                                                                PortfolioRecommendationsEntity portfolioRecommendationsEntity2 = (PortfolioRecommendationsEntity) pair2.component1();
                                                                availablePortfolio = (PortfolioRecommendationsEntity.AvailablePortfolio) pair2.component2();
                                                                TimeHorizonEntity timeHorizon = getRecommendationReviewStateUseCase.getTimeHorizon(portfolioEntity5.getRecommendation().getTimeHorizonYears(), accountEntity4.getProduct().getInvestmentType());
                                                                ProductEntity productEntity = DomainmodelExtensionsKt.toProductEntity(accountEntity4.getProduct());
                                                                switch (WhenMappings.$EnumSwitchMapping$0[availablePortfolio.getStatus().ordinal()]) {
                                                                    case 1:
                                                                        portfolioSuitabilityType = RecommendationReviewState.PortfolioSuitabilityType.UnsuitableConservative;
                                                                        break;
                                                                    case 2:
                                                                    case 3:
                                                                        portfolioSuitabilityType = RecommendationReviewState.PortfolioSuitabilityType.SuitableConservative;
                                                                        break;
                                                                    case 4:
                                                                        portfolioSuitabilityType = RecommendationReviewState.PortfolioSuitabilityType.Suitable;
                                                                        break;
                                                                    case 5:
                                                                        portfolioSuitabilityType = RecommendationReviewState.PortfolioSuitabilityType.SuitableAggressive;
                                                                        break;
                                                                    case 6:
                                                                    case 7:
                                                                        portfolioSuitabilityType = RecommendationReviewState.PortfolioSuitabilityType.UnsuitableAggressive;
                                                                        break;
                                                                    default:
                                                                        throw new NoWhenBranchMatchedException();
                                                                }
                                                                i19 = WhenMappings.$EnumSwitchMapping$1[DomainmodelExtensionsKt.toProductEntity(accountEntity4.getProduct()).ordinal()];
                                                                if (i19 != i18 || i19 == 2) {
                                                                    switch (WhenMappings.$EnumSwitchMapping$0[portfolioEntity5.getRecommendation().getSuitabilityStatus().ordinal()]) {
                                                                        case 1:
                                                                        case 7:
                                                                            c = 0;
                                                                            MfS.Companion companion = MfS.INSTANCE;
                                                                            String m15872getPortfolioRecommendationsCurrentStatusNotAppropriateJxLJQgU = MfSSmithersKey.INSTANCE.m15872getPortfolioRecommendationsCurrentStatusNotAppropriateJxLJQgU();
                                                                            MfSParam[] mfSParamArr = new MfSParam[2];
                                                                            mfSParamArr[0] = new MfSParam(MfSParam.Key.Value.INSTANCE, (boolean) (userEntity6.getInvestorProfile() != null ? i18 : 0));
                                                                            mfSParamArr[i18] = new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, portfolioEntity5.getTimeHorizonYears());
                                                                            m12700smithersCeaDx_A = companion.m12700smithersCeaDx_A(m15872getPortfolioRecommendationsCurrentStatusNotAppropriateJxLJQgU, mfSParamArr);
                                                                            break;
                                                                        case 2:
                                                                        case 4:
                                                                        case 5:
                                                                            c = 0;
                                                                            MfS.Companion companion2 = MfS.INSTANCE;
                                                                            String m15869getPortfolioRecommendationsCurrentStatusAppropriateJxLJQgU = MfSSmithersKey.INSTANCE.m15869getPortfolioRecommendationsCurrentStatusAppropriateJxLJQgU();
                                                                            MfSParam[] mfSParamArr2 = new MfSParam[i18];
                                                                            mfSParamArr2[0] = new MfSParam(MfSParam.Key.Value.INSTANCE, (boolean) (userEntity6.getInvestorProfile() != null ? i18 : 0));
                                                                            m12700smithersCeaDx_A = companion2.m12700smithersCeaDx_A(m15869getPortfolioRecommendationsCurrentStatusAppropriateJxLJQgU, mfSParamArr2);
                                                                            break;
                                                                        case 3:
                                                                            c = 0;
                                                                            MfS.Companion companion3 = MfS.INSTANCE;
                                                                            String m15871xf1a1f2d9 = MfSSmithersKey.INSTANCE.m15871xf1a1f2d9();
                                                                            MfSParam[] mfSParamArr3 = new MfSParam[i18];
                                                                            mfSParamArr3[0] = new MfSParam(MfSParam.Key.Value.INSTANCE, (boolean) (userEntity6.getInvestorProfile() != null ? i18 : 0));
                                                                            m12700smithersCeaDx_A = companion3.m12700smithersCeaDx_A(m15871xf1a1f2d9, mfSParamArr3);
                                                                            break;
                                                                        case 6:
                                                                            MfS.Companion companion4 = MfS.INSTANCE;
                                                                            String m15870x33b85730 = MfSSmithersKey.INSTANCE.m15870x33b85730();
                                                                            MfSParam[] mfSParamArr4 = new MfSParam[i18];
                                                                            c = 0;
                                                                            mfSParamArr4[0] = new MfSParam(MfSParam.Key.Value.INSTANCE, (boolean) (userEntity6.getInvestorProfile() != null ? i18 : 0));
                                                                            m12700smithersCeaDx_A = companion4.m12700smithersCeaDx_A(m15870x33b85730, mfSParamArr4);
                                                                            break;
                                                                        default:
                                                                            throw new NoWhenBranchMatchedException();
                                                                    }
                                                                } else {
                                                                    switch (WhenMappings.$EnumSwitchMapping$0[portfolioEntity5.getRecommendation().getSuitabilityStatus().ordinal()]) {
                                                                        case 1:
                                                                        case 7:
                                                                            c2 = 0;
                                                                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15876getPortfolioRecommendationsCurrentStatusUnsuitableJxLJQgU(), new MfSParam[0]) + "\n\n" + MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15914x477986e6(), new MfSParam[0]);
                                                                            break;
                                                                        case 2:
                                                                        case 4:
                                                                        case 5:
                                                                            c2 = 0;
                                                                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15873getPortfolioRecommendationsCurrentStatusSuitableJxLJQgU(), new MfSParam[0]);
                                                                            break;
                                                                        case 3:
                                                                            c2 = 0;
                                                                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15875xfbb7d53d(), new MfSParam[0]);
                                                                            break;
                                                                        case 6:
                                                                            c2 = 0;
                                                                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15874xfdeb8294(), new MfSParam[0]);
                                                                            break;
                                                                        default:
                                                                            throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    c = c2;
                                                                }
                                                                RecommendationReviewState.PortfolioProfile portfolioProfile6 = new RecommendationReviewState.PortfolioProfile(timeHorizon, portfolioEntity5.getRecommendation().getRiskLevel(), portfolioEntity5.getRecommendation().getInvestmentStyle(), portfolioEntity5.getRecommendation().getInvestmentAllocation(), portfolioEntity5.getRecommendation().getSatellites());
                                                                int timeHorizonYearsFirstRecommendation2 = getRecommendationReviewStateUseCase.getTimeHorizonYearsFirstRecommendation(portfolioEntity5);
                                                                List<PortfolioRecommendationsEntity.AvailablePortfolio> availablePortfolios = portfolioRecommendationsEntity2.getAvailablePortfolios();
                                                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(availablePortfolios, 10));
                                                                it3 = availablePortfolios.iterator();
                                                                while (it3.hasNext()) {
                                                                    arrayList3.add(Boxing.boxInt(((PortfolioRecommendationsEntity.AvailablePortfolio) it3.next()).getRiskLevel()));
                                                                }
                                                                List sorted = CollectionsKt.sorted(arrayList3);
                                                                int intValue = portfolioEntity5.getMaxPortfolioLevels().intValue();
                                                                switch (WhenMappings.$EnumSwitchMapping$2[accountEntity4.getProduct().getInvestmentType().ordinal()]) {
                                                                    case 1:
                                                                        TimeHorizonEntity[] timeHorizonEntityArr = new TimeHorizonEntity[3];
                                                                        timeHorizonEntityArr[c] = new TimeHorizonEntity.Short(5, Companion.SIPPTimeHorizonEntity.INSTANCE.getSHORT());
                                                                        timeHorizonEntityArr[i18] = new TimeHorizonEntity.Medium(15, Companion.SIPPTimeHorizonEntity.INSTANCE.getMEDIUM());
                                                                        timeHorizonEntityArr[2] = new TimeHorizonEntity.Long(25, Companion.SIPPTimeHorizonEntity.INSTANCE.getLONG());
                                                                        listOf = CollectionsKt.listOf((Object[]) timeHorizonEntityArr);
                                                                        break;
                                                                    case 2:
                                                                        listOf = CollectionsKt.emptyList();
                                                                        break;
                                                                    case 3:
                                                                    case 4:
                                                                    case 5:
                                                                        TimeHorizonEntity[] timeHorizonEntityArr2 = new TimeHorizonEntity[4];
                                                                        timeHorizonEntityArr2[c] = new TimeHorizonEntity.Short(2, Companion.DefaultTimeHorizonEntity.INSTANCE.getSHORT());
                                                                        timeHorizonEntityArr2[i18] = new TimeHorizonEntity.Medium(6, Companion.DefaultTimeHorizonEntity.INSTANCE.getMEDIUM());
                                                                        timeHorizonEntityArr2[2] = new TimeHorizonEntity.Long(10, Companion.DefaultTimeHorizonEntity.INSTANCE.getLONG());
                                                                        timeHorizonEntityArr2[3] = new TimeHorizonEntity.VeryLong(20, Companion.DefaultTimeHorizonEntity.INSTANCE.getVERY_LONG());
                                                                        listOf = CollectionsKt.listOfNotNull((Object[]) timeHorizonEntityArr2);
                                                                        break;
                                                                    case 6:
                                                                        listOf = CollectionsKt.emptyList();
                                                                        break;
                                                                    default:
                                                                        throw new NoWhenBranchMatchedException();
                                                                }
                                                                List list4 = listOf;
                                                                double doubleValue = portfolioEntity5.getMarketValue().doubleValue();
                                                                double doubleValue2 = portfolioEntity5.getNetContribution().doubleValue();
                                                                it4 = paginateEntity3.getItems().iterator();
                                                                double d = 0.0d;
                                                                double d2 = 0.0d;
                                                                while (it4.hasNext()) {
                                                                    d2 += ((PaymentOrderEntity) it4.next()).getAmount().doubleValue();
                                                                }
                                                                it5 = investmentOrdersEntity3.getItems().iterator();
                                                                while (it5.hasNext()) {
                                                                    d += ((InvestmentOrdersEntity.InvestmentOrder) it5.next()).getAmount().doubleValue();
                                                                }
                                                                RecommendationReviewState recommendationReviewState = new RecommendationReviewState(str8, productEntity, portfolioSuitabilityType, m12700smithersCeaDx_A, timeHorizonYearsFirstRecommendation2, sorted, intValue, portfolioProfile6, list4, portfolioRecommendationsEntity2, portfolioProfile4, doubleValue, doubleValue2, d2 + d, list, set);
                                                                defaultRaise8.complete();
                                                                return new Either.Right(recommendationReviewState);
                                                            } catch (RaiseCancellationException e) {
                                                                e = e;
                                                                r42 = defaultRaise7;
                                                                r42.complete();
                                                                return new Either.Left(RaiseKt.raisedOrRethrow(e, r42));
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                r4 = defaultRaise7;
                                                                r4.complete();
                                                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                                            }
                                                        }
                                                    } catch (RaiseCancellationException e2) {
                                                        e = e2;
                                                        r42 = defaultRaise7;
                                                        r42.complete();
                                                        return new Either.Left(RaiseKt.raisedOrRethrow(e, r42));
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        r4 = defaultRaise7;
                                                        r4.complete();
                                                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                                    }
                                                }
                                            }
                                        } catch (RaiseCancellationException e3) {
                                            e = e3;
                                            r42 = defaultRaise5;
                                            r42.complete();
                                            return new Either.Left(RaiseKt.raisedOrRethrow(e, r42));
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r4 = defaultRaise5;
                                            r4.complete();
                                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                        }
                                    }
                                }
                            }
                            return coroutine_suspended;
                        case 1:
                            int i26 = getRecommendationReviewStateUseCase$execute$12.I$3;
                            int i27 = getRecommendationReviewStateUseCase$execute$12.I$2;
                            int i28 = getRecommendationReviewStateUseCase$execute$12.I$1;
                            int i29 = getRecommendationReviewStateUseCase$execute$12.I$0;
                            ?? r7 = (Raise) getRecommendationReviewStateUseCase$execute$12.L$3;
                            ?? r8 = (Raise) getRecommendationReviewStateUseCase$execute$12.L$2;
                            defaultRaise = (DefaultRaise) getRecommendationReviewStateUseCase$execute$12.L$1;
                            String str10 = (String) getRecommendationReviewStateUseCase$execute$12.L$0;
                            try {
                                ResultKt.throwOnFailure(obj3);
                                defaultRaise3 = r8;
                                i4 = i29;
                                i2 = i27;
                                i = i26;
                                str2 = str10;
                                defaultRaise2 = r7;
                                i3 = i28;
                                UserEntity userEntity72 = (UserEntity) defaultRaise2.bind((Either) obj3);
                                UserDataSource userDataSource22 = getRecommendationReviewStateUseCase.userDataSource;
                                getRecommendationReviewStateUseCase$execute$12.L$0 = str2;
                                getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise;
                                getRecommendationReviewStateUseCase$execute$12.L$2 = defaultRaise3;
                                getRecommendationReviewStateUseCase$execute$12.L$3 = defaultRaise3;
                                getRecommendationReviewStateUseCase$execute$12.L$4 = userEntity72;
                                getRecommendationReviewStateUseCase$execute$12.I$0 = i4;
                                getRecommendationReviewStateUseCase$execute$12.I$1 = i3;
                                getRecommendationReviewStateUseCase$execute$12.I$2 = i2;
                                getRecommendationReviewStateUseCase$execute$12.I$3 = i;
                                getRecommendationReviewStateUseCase$execute$12.label = 2;
                                portfolioDetail = userDataSource22.getPortfolioDetail(str2, getRecommendationReviewStateUseCase$execute$12);
                                if (portfolioDetail != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            } catch (RaiseCancellationException e4) {
                                e = e4;
                                r42 = defaultRaise;
                                r42.complete();
                                return new Either.Left(RaiseKt.raisedOrRethrow(e, r42));
                            } catch (Throwable th4) {
                                th = th4;
                                r4 = defaultRaise;
                                r4.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                        case 2:
                            i5 = getRecommendationReviewStateUseCase$execute$12.I$3;
                            int i30 = getRecommendationReviewStateUseCase$execute$12.I$2;
                            int i31 = getRecommendationReviewStateUseCase$execute$12.I$1;
                            int i32 = getRecommendationReviewStateUseCase$execute$12.I$0;
                            UserEntity userEntity10 = (UserEntity) getRecommendationReviewStateUseCase$execute$12.L$4;
                            ?? r82 = (Raise) getRecommendationReviewStateUseCase$execute$12.L$3;
                            Raise raise12 = (Raise) getRecommendationReviewStateUseCase$execute$12.L$2;
                            DefaultRaise defaultRaise11 = (DefaultRaise) getRecommendationReviewStateUseCase$execute$12.L$1;
                            String str11 = (String) getRecommendationReviewStateUseCase$execute$12.L$0;
                            try {
                                ResultKt.throwOnFailure(obj3);
                                str3 = str11;
                                defaultRaise3 = r82;
                                i4 = i32;
                                i2 = i30;
                                defaultRaise4 = defaultRaise11;
                                raise = raise12;
                                userEntity = userEntity10;
                                i3 = i31;
                                either = (Either) obj3;
                                if (!(either instanceof Either.Right)) {
                                }
                                PortfolioEntity portfolioEntity62 = (PortfolioEntity) defaultRaise3.bind(left);
                                UserDataSource userDataSource32 = getRecommendationReviewStateUseCase.userDataSource;
                                String id3 = portfolioEntity62.getAccount().getId();
                                getRecommendationReviewStateUseCase$execute$12.L$0 = str3;
                                getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise4;
                                getRecommendationReviewStateUseCase$execute$12.L$2 = raise;
                                getRecommendationReviewStateUseCase$execute$12.L$3 = raise;
                                getRecommendationReviewStateUseCase$execute$12.L$4 = userEntity;
                                getRecommendationReviewStateUseCase$execute$12.L$5 = portfolioEntity62;
                                getRecommendationReviewStateUseCase$execute$12.I$0 = i4;
                                getRecommendationReviewStateUseCase$execute$12.I$1 = i3;
                                getRecommendationReviewStateUseCase$execute$12.I$2 = i2;
                                getRecommendationReviewStateUseCase$execute$12.I$3 = i5;
                                getRecommendationReviewStateUseCase$execute$12.label = 3;
                                account = userDataSource32.getAccount(id3, getRecommendationReviewStateUseCase$execute$12);
                                if (account != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            } catch (RaiseCancellationException e5) {
                                e = e5;
                                r42 = defaultRaise11;
                                r42.complete();
                                return new Either.Left(RaiseKt.raisedOrRethrow(e, r42));
                            } catch (Throwable th5) {
                                th = th5;
                                r4 = defaultRaise11;
                                r4.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                        case 3:
                            int i33 = getRecommendationReviewStateUseCase$execute$12.I$3;
                            int i34 = getRecommendationReviewStateUseCase$execute$12.I$2;
                            int i35 = getRecommendationReviewStateUseCase$execute$12.I$1;
                            i9 = getRecommendationReviewStateUseCase$execute$12.I$0;
                            portfolioEntity = (PortfolioEntity) getRecommendationReviewStateUseCase$execute$12.L$5;
                            userEntity2 = (UserEntity) getRecommendationReviewStateUseCase$execute$12.L$4;
                            raise2 = (Raise) getRecommendationReviewStateUseCase$execute$12.L$3;
                            raise = (Raise) getRecommendationReviewStateUseCase$execute$12.L$2;
                            DefaultRaise defaultRaise12 = (DefaultRaise) getRecommendationReviewStateUseCase$execute$12.L$1;
                            String str12 = (String) getRecommendationReviewStateUseCase$execute$12.L$0;
                            try {
                                ResultKt.throwOnFailure(obj3);
                                i7 = i33;
                                i8 = i34;
                                i6 = i35;
                                defaultRaise5 = defaultRaise12;
                                str4 = str12;
                                AccountEntity accountEntity52 = (AccountEntity) raise2.bind((Either) obj3);
                                PaymentRepository paymentRepository3 = getRecommendationReviewStateUseCase.paymentRepository;
                                Integer boxInt2 = Boxing.boxInt(0);
                                Set of4 = SetsKt.setOf(PaymentOrderStatusEntity.Accepted);
                                Set of22 = SetsKt.setOf(PaymentOrderFrequencyTypeEntity.Monthly);
                                Set of32 = SetsKt.setOf(PaymentMethodTypeEntity.DirectDebit);
                                getRecommendationReviewStateUseCase$execute$12.L$0 = str4;
                                getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise5;
                                getRecommendationReviewStateUseCase$execute$12.L$2 = raise;
                                getRecommendationReviewStateUseCase$execute$12.L$3 = raise;
                                getRecommendationReviewStateUseCase$execute$12.L$4 = userEntity2;
                                getRecommendationReviewStateUseCase$execute$12.L$5 = accountEntity52;
                                getRecommendationReviewStateUseCase$execute$12.L$6 = portfolioEntity;
                                getRecommendationReviewStateUseCase$execute$12.I$0 = i9;
                                getRecommendationReviewStateUseCase$execute$12.I$1 = i6;
                                getRecommendationReviewStateUseCase$execute$12.I$2 = i8;
                                getRecommendationReviewStateUseCase$execute$12.I$3 = i7;
                                getRecommendationReviewStateUseCase$execute$12.label = 4;
                                Raise raise102 = raise;
                                int i202 = i9;
                                String str92 = str4;
                                PortfolioEntity portfolioEntity72 = portfolioEntity;
                                int i212 = i8;
                                int i222 = i6;
                                UserEntity userEntity82 = userEntity2;
                                paymentOrders$default = PaymentRepository.getPaymentOrders$default(paymentRepository3, boxInt2, null, str92, of4, of22, of32, getRecommendationReviewStateUseCase$execute$12, 2, null);
                                if (paymentOrders$default != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            } catch (RaiseCancellationException e6) {
                                e = e6;
                                r42 = defaultRaise12;
                                r42.complete();
                                return new Either.Left(RaiseKt.raisedOrRethrow(e, r42));
                            } catch (Throwable th6) {
                                th = th6;
                                r4 = defaultRaise12;
                                r4.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                        case 4:
                            i10 = getRecommendationReviewStateUseCase$execute$12.I$3;
                            int i36 = getRecommendationReviewStateUseCase$execute$12.I$2;
                            int i37 = getRecommendationReviewStateUseCase$execute$12.I$1;
                            int i38 = getRecommendationReviewStateUseCase$execute$12.I$0;
                            PortfolioEntity portfolioEntity8 = (PortfolioEntity) getRecommendationReviewStateUseCase$execute$12.L$6;
                            AccountEntity accountEntity8 = (AccountEntity) getRecommendationReviewStateUseCase$execute$12.L$5;
                            UserEntity userEntity11 = (UserEntity) getRecommendationReviewStateUseCase$execute$12.L$4;
                            raise3 = (Raise) getRecommendationReviewStateUseCase$execute$12.L$3;
                            Raise raise13 = (Raise) getRecommendationReviewStateUseCase$execute$12.L$2;
                            DefaultRaise defaultRaise13 = (DefaultRaise) getRecommendationReviewStateUseCase$execute$12.L$1;
                            String str13 = (String) getRecommendationReviewStateUseCase$execute$12.L$0;
                            try {
                                ResultKt.throwOnFailure(obj3);
                                str5 = str13;
                                raise4 = raise13;
                                userEntity3 = userEntity11;
                                accountEntity = accountEntity8;
                                portfolioEntity2 = portfolioEntity8;
                                i12 = i38;
                                i13 = i37;
                                i11 = i36;
                                defaultRaise6 = defaultRaise13;
                                PaginateEntity paginateEntity42 = (PaginateEntity) raise3.bind((Either) obj3);
                                PaymentRepository paymentRepository22 = getRecommendationReviewStateUseCase.paymentRepository;
                                getRecommendationReviewStateUseCase$execute$12.L$0 = str5;
                                getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise6;
                                getRecommendationReviewStateUseCase$execute$12.L$2 = raise4;
                                getRecommendationReviewStateUseCase$execute$12.L$3 = raise4;
                                getRecommendationReviewStateUseCase$execute$12.L$4 = userEntity3;
                                getRecommendationReviewStateUseCase$execute$12.L$5 = accountEntity;
                                getRecommendationReviewStateUseCase$execute$12.L$6 = paginateEntity42;
                                getRecommendationReviewStateUseCase$execute$12.L$7 = portfolioEntity2;
                                getRecommendationReviewStateUseCase$execute$12.I$0 = i12;
                                getRecommendationReviewStateUseCase$execute$12.I$1 = i13;
                                getRecommendationReviewStateUseCase$execute$12.I$2 = i11;
                                getRecommendationReviewStateUseCase$execute$12.I$3 = i10;
                                getRecommendationReviewStateUseCase$execute$12.label = 5;
                                investmentOrders = paymentRepository22.getInvestmentOrders(true, str5, getRecommendationReviewStateUseCase$execute$12);
                                if (investmentOrders != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            } catch (RaiseCancellationException e7) {
                                e = e7;
                                r42 = defaultRaise13;
                                r42.complete();
                                return new Either.Left(RaiseKt.raisedOrRethrow(e, r42));
                            } catch (Throwable th7) {
                                th = th7;
                                r4 = defaultRaise13;
                                r4.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                        case 5:
                            int i39 = getRecommendationReviewStateUseCase$execute$12.I$3;
                            int i40 = getRecommendationReviewStateUseCase$execute$12.I$2;
                            int i41 = getRecommendationReviewStateUseCase$execute$12.I$1;
                            int i42 = getRecommendationReviewStateUseCase$execute$12.I$0;
                            portfolioEntity3 = (PortfolioEntity) getRecommendationReviewStateUseCase$execute$12.L$7;
                            PaginateEntity paginateEntity6 = (PaginateEntity) getRecommendationReviewStateUseCase$execute$12.L$6;
                            AccountEntity accountEntity9 = (AccountEntity) getRecommendationReviewStateUseCase$execute$12.L$5;
                            UserEntity userEntity12 = (UserEntity) getRecommendationReviewStateUseCase$execute$12.L$4;
                            Raise raise14 = (Raise) getRecommendationReviewStateUseCase$execute$12.L$3;
                            Raise raise15 = (Raise) getRecommendationReviewStateUseCase$execute$12.L$2;
                            defaultRaise7 = (DefaultRaise) getRecommendationReviewStateUseCase$execute$12.L$1;
                            String str14 = (String) getRecommendationReviewStateUseCase$execute$12.L$0;
                            try {
                                ResultKt.throwOnFailure(obj3);
                                i14 = i39;
                                str6 = str14;
                                userEntity4 = userEntity12;
                                accountEntity2 = accountEntity9;
                                paginateEntity = paginateEntity6;
                                raise6 = raise15;
                                raise5 = raise14;
                                i15 = i42;
                                i13 = i41;
                                i11 = i40;
                                investmentOrdersEntity = (InvestmentOrdersEntity) raise5.bind((Either) obj3);
                                portfolioProfile = new RecommendationReviewState.PortfolioProfile(getRecommendationReviewStateUseCase.getTimeHorizon(portfolioEntity3.getTimeHorizonYears(), accountEntity2.getProduct().getInvestmentType()), portfolioEntity3.getRecommendation().getRiskLevel(), portfolioEntity3.getRecommendation().getInvestmentStyle(), portfolioEntity3.getRecommendation().getInvestmentAllocation(), portfolioEntity3.getRecommendation().getSatellites());
                                if (!portfolioProfile.isSuitableForThematics()) {
                                }
                                portfolioProfile2 = portfolioProfile;
                                PortfolioRecommendationRepository portfolioRecommendationRepository3 = getRecommendationReviewStateUseCase.portfolioRecommendationRepository;
                                String id22 = accountEntity2.getProduct().getId();
                                PlatformEntity platform2 = userEntity4.getPlatform();
                                getRecommendationReviewStateUseCase$execute$12.L$0 = str6;
                                getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise7;
                                getRecommendationReviewStateUseCase$execute$12.L$2 = raise6;
                                getRecommendationReviewStateUseCase$execute$12.L$3 = raise6;
                                getRecommendationReviewStateUseCase$execute$12.L$4 = userEntity4;
                                getRecommendationReviewStateUseCase$execute$12.L$5 = accountEntity2;
                                getRecommendationReviewStateUseCase$execute$12.L$6 = paginateEntity;
                                getRecommendationReviewStateUseCase$execute$12.L$7 = investmentOrdersEntity;
                                getRecommendationReviewStateUseCase$execute$12.L$8 = portfolioProfile2;
                                getRecommendationReviewStateUseCase$execute$12.L$9 = portfolioEntity3;
                                getRecommendationReviewStateUseCase$execute$12.I$0 = i15;
                                getRecommendationReviewStateUseCase$execute$12.I$1 = i13;
                                getRecommendationReviewStateUseCase$execute$12.I$2 = i11;
                                getRecommendationReviewStateUseCase$execute$12.I$3 = i14;
                                getRecommendationReviewStateUseCase$execute$12.label = 6;
                                modelPortfolioSatellites = portfolioRecommendationRepository3.getModelPortfolioSatellites(id22, platform2, getRecommendationReviewStateUseCase$execute$12);
                                coroutine_suspended = coroutine_suspended;
                                if (modelPortfolioSatellites == coroutine_suspended) {
                                }
                            } catch (RaiseCancellationException e8) {
                                e = e8;
                                r42 = defaultRaise7;
                                r42.complete();
                                return new Either.Left(RaiseKt.raisedOrRethrow(e, r42));
                            } catch (Throwable th8) {
                                th = th8;
                                r4 = defaultRaise7;
                                r4.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                            break;
                        case 6:
                            int i43 = getRecommendationReviewStateUseCase$execute$12.I$3;
                            int i44 = getRecommendationReviewStateUseCase$execute$12.I$2;
                            int i45 = getRecommendationReviewStateUseCase$execute$12.I$1;
                            i17 = getRecommendationReviewStateUseCase$execute$12.I$0;
                            PortfolioEntity portfolioEntity9 = (PortfolioEntity) getRecommendationReviewStateUseCase$execute$12.L$9;
                            RecommendationReviewState.PortfolioProfile portfolioProfile7 = (RecommendationReviewState.PortfolioProfile) getRecommendationReviewStateUseCase$execute$12.L$8;
                            InvestmentOrdersEntity investmentOrdersEntity5 = (InvestmentOrdersEntity) getRecommendationReviewStateUseCase$execute$12.L$7;
                            PaginateEntity paginateEntity7 = (PaginateEntity) getRecommendationReviewStateUseCase$execute$12.L$6;
                            AccountEntity accountEntity10 = (AccountEntity) getRecommendationReviewStateUseCase$execute$12.L$5;
                            UserEntity userEntity13 = (UserEntity) getRecommendationReviewStateUseCase$execute$12.L$4;
                            raise8 = (Raise) getRecommendationReviewStateUseCase$execute$12.L$3;
                            Raise raise16 = (Raise) getRecommendationReviewStateUseCase$execute$12.L$2;
                            DefaultRaise defaultRaise14 = (DefaultRaise) getRecommendationReviewStateUseCase$execute$12.L$1;
                            String str15 = (String) getRecommendationReviewStateUseCase$execute$12.L$0;
                            try {
                                ResultKt.throwOnFailure(obj3);
                                i16 = i43;
                                raise7 = raise16;
                                portfolioProfile3 = portfolioProfile7;
                                userEntity5 = userEntity13;
                                i13 = i45;
                                i11 = i44;
                                str7 = str15;
                                portfolioEntity4 = portfolioEntity9;
                                investmentOrdersEntity2 = investmentOrdersEntity5;
                                accountEntity3 = accountEntity10;
                                paginateEntity2 = paginateEntity7;
                                defaultRaise7 = defaultRaise14;
                                ModelPortfolioComponentsEntity modelPortfolioComponentsEntity2 = (ModelPortfolioComponentsEntity) raise8.bind((Either) obj3);
                                obj = coroutine_suspended;
                                int i242 = i16;
                                sortedThemesContract = (Feature.ThematicSortedThemes.SortedThemesContract) FeatureProviders.INSTANCE.getBehaviourConfigOrNull(new Feature.ThematicSortedThemes(), Reflection.getOrCreateKotlinClass(Feature.ThematicSortedThemes.SortedThemesContract.class));
                                if (sortedThemesContract != null) {
                                    break;
                                }
                                List<String> emptyList3 = CollectionsKt.emptyList();
                                List<ModelPortfolioComponentsEntity.Component> components3 = modelPortfolioComponentsEntity2.getComponents();
                                List<String> list22 = emptyList3;
                                int i252 = i11;
                                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(components3, 10));
                                it = components3.iterator();
                                while (it.hasNext()) {
                                }
                                ArrayList arrayList22 = arrayList4;
                                if (arrayList22.size() == list22.size()) {
                                    break;
                                }
                                List<ModelPortfolioComponentsEntity.Component> components22 = modelPortfolioComponentsEntity2.getComponents();
                                Iterable withIndex2 = CollectionsKt.withIndex(emptyList2);
                                List<String> list32 = emptyList2;
                                final Map linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(withIndex2, 10)), 16));
                                it2 = withIndex2.iterator();
                                while (it2.hasNext()) {
                                }
                                final Comparator nullsLast2 = ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder());
                                sortedWith = CollectionsKt.sortedWith(components22, new Comparator() { // from class: com.moneyfarm.sections.recommendationReview.interactors.GetRecommendationReviewStateUseCase$execute$lambda$13$$inlined$sortByList$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t, T t2) {
                                        return nullsLast2.compare((Integer) linkedHashMap2.get(((ModelPortfolioComponentsEntity.Component) t).getId()), (Integer) linkedHashMap2.get(((ModelPortfolioComponentsEntity.Component) t2).getId()));
                                    }
                                });
                                Set<String> deprecatedSatellites2 = deprecatedSatellites(portfolioProfile3.getSelectedSatellites(), sortedWith);
                                PortfolioRecommendationRepository portfolioRecommendationRepository22 = this.portfolioRecommendationRepository;
                                int timeHorizonYearsFirstRecommendation3 = getTimeHorizonYearsFirstRecommendation(portfolioEntity4);
                                InvestmentAllocationEntity investmentAllocation2 = portfolioProfile3.getInvestmentAllocation();
                                InvestmentStyleEntity investmentStyle2 = portfolioProfile3.getInvestmentStyle();
                                List minus2 = CollectionsKt.minus((Iterable) portfolioProfile3.getSelectedSatellites(), (Iterable) deprecatedSatellites2);
                                getRecommendationReviewStateUseCase$execute$12.L$0 = str7;
                                getRecommendationReviewStateUseCase$execute$12.L$1 = defaultRaise7;
                                getRecommendationReviewStateUseCase$execute$12.L$2 = SpillingKt.nullOutSpilledVariable(raise7);
                                Raise raise112 = raise7;
                                getRecommendationReviewStateUseCase$execute$12.L$3 = raise112;
                                getRecommendationReviewStateUseCase$execute$12.L$4 = userEntity5;
                                getRecommendationReviewStateUseCase$execute$12.L$5 = accountEntity3;
                                getRecommendationReviewStateUseCase$execute$12.L$6 = paginateEntity2;
                                getRecommendationReviewStateUseCase$execute$12.L$7 = investmentOrdersEntity2;
                                getRecommendationReviewStateUseCase$execute$12.L$8 = portfolioProfile3;
                                getRecommendationReviewStateUseCase$execute$12.L$9 = SpillingKt.nullOutSpilledVariable(modelPortfolioComponentsEntity2);
                                getRecommendationReviewStateUseCase$execute$12.L$10 = portfolioEntity4;
                                getRecommendationReviewStateUseCase$execute$12.L$11 = SpillingKt.nullOutSpilledVariable(list32);
                                getRecommendationReviewStateUseCase$execute$12.L$12 = sortedWith;
                                getRecommendationReviewStateUseCase$execute$12.L$13 = deprecatedSatellites2;
                                getRecommendationReviewStateUseCase$execute$12.I$0 = i17;
                                getRecommendationReviewStateUseCase$execute$12.I$1 = i13;
                                getRecommendationReviewStateUseCase$execute$12.I$2 = i252;
                                getRecommendationReviewStateUseCase$execute$12.I$3 = i242;
                                getRecommendationReviewStateUseCase$execute$12.label = 7;
                                InvestmentOrdersEntity investmentOrdersEntity42 = investmentOrdersEntity2;
                                UserEntity userEntity92 = userEntity5;
                                AccountEntity accountEntity72 = accountEntity3;
                                PaginateEntity paginateEntity52 = paginateEntity2;
                                i18 = 1;
                                getRecommendationReviewStateUseCase = this;
                                RecommendationReviewState.PortfolioProfile portfolioProfile52 = portfolioProfile3;
                                askPortfolioRecommendations$default = PortfolioRecommendationRepository.askPortfolioRecommendations$default(portfolioRecommendationRepository22, str7, timeHorizonYearsFirstRecommendation3, investmentStyle2, investmentAllocation2, minus2, null, null, getRecommendationReviewStateUseCase$execute$12, 96, null);
                                if (askPortfolioRecommendations$default != obj) {
                                }
                            } catch (RaiseCancellationException e9) {
                                e = e9;
                                r42 = defaultRaise14;
                                r42.complete();
                                return new Either.Left(RaiseKt.raisedOrRethrow(e, r42));
                            } catch (Throwable th9) {
                                th = th9;
                                r4 = defaultRaise14;
                                r4.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                            break;
                        case 7:
                            int i46 = getRecommendationReviewStateUseCase$execute$12.I$3;
                            int i47 = getRecommendationReviewStateUseCase$execute$12.I$2;
                            int i48 = getRecommendationReviewStateUseCase$execute$12.I$1;
                            int i49 = getRecommendationReviewStateUseCase$execute$12.I$0;
                            Set<String> set2 = (Set) getRecommendationReviewStateUseCase$execute$12.L$13;
                            List<ModelPortfolioComponentsEntity.Component> list5 = (List) getRecommendationReviewStateUseCase$execute$12.L$12;
                            portfolioEntity5 = (PortfolioEntity) getRecommendationReviewStateUseCase$execute$12.L$10;
                            RecommendationReviewState.PortfolioProfile portfolioProfile8 = (RecommendationReviewState.PortfolioProfile) getRecommendationReviewStateUseCase$execute$12.L$8;
                            investmentOrdersEntity3 = (InvestmentOrdersEntity) getRecommendationReviewStateUseCase$execute$12.L$7;
                            paginateEntity3 = (PaginateEntity) getRecommendationReviewStateUseCase$execute$12.L$6;
                            accountEntity4 = (AccountEntity) getRecommendationReviewStateUseCase$execute$12.L$5;
                            userEntity6 = (UserEntity) getRecommendationReviewStateUseCase$execute$12.L$4;
                            raise9 = (Raise) getRecommendationReviewStateUseCase$execute$12.L$3;
                            defaultRaise8 = (DefaultRaise) getRecommendationReviewStateUseCase$execute$12.L$1;
                            String str16 = (String) getRecommendationReviewStateUseCase$execute$12.L$0;
                            ResultKt.throwOnFailure(obj3);
                            set = set2;
                            list = list5;
                            str8 = str16;
                            portfolioProfile4 = portfolioProfile8;
                            i18 = 1;
                            either2 = (Either) obj3;
                            if (!(either2 instanceof Either.Right)) {
                            }
                            Pair pair22 = (Pair) raise9.bind(left2);
                            PortfolioRecommendationsEntity portfolioRecommendationsEntity22 = (PortfolioRecommendationsEntity) pair22.component1();
                            availablePortfolio = (PortfolioRecommendationsEntity.AvailablePortfolio) pair22.component2();
                            TimeHorizonEntity timeHorizon2 = getRecommendationReviewStateUseCase.getTimeHorizon(portfolioEntity5.getRecommendation().getTimeHorizonYears(), accountEntity4.getProduct().getInvestmentType());
                            ProductEntity productEntity2 = DomainmodelExtensionsKt.toProductEntity(accountEntity4.getProduct());
                            switch (WhenMappings.$EnumSwitchMapping$0[availablePortfolio.getStatus().ordinal()]) {
                            }
                            i19 = WhenMappings.$EnumSwitchMapping$1[DomainmodelExtensionsKt.toProductEntity(accountEntity4.getProduct()).ordinal()];
                            if (i19 != i18) {
                            }
                            switch (WhenMappings.$EnumSwitchMapping$0[portfolioEntity5.getRecommendation().getSuitabilityStatus().ordinal()]) {
                            }
                            RecommendationReviewState.PortfolioProfile portfolioProfile62 = new RecommendationReviewState.PortfolioProfile(timeHorizon2, portfolioEntity5.getRecommendation().getRiskLevel(), portfolioEntity5.getRecommendation().getInvestmentStyle(), portfolioEntity5.getRecommendation().getInvestmentAllocation(), portfolioEntity5.getRecommendation().getSatellites());
                            int timeHorizonYearsFirstRecommendation22 = getRecommendationReviewStateUseCase.getTimeHorizonYearsFirstRecommendation(portfolioEntity5);
                            List<PortfolioRecommendationsEntity.AvailablePortfolio> availablePortfolios2 = portfolioRecommendationsEntity22.getAvailablePortfolios();
                            ArrayList arrayList32 = new ArrayList(CollectionsKt.collectionSizeOrDefault(availablePortfolios2, 10));
                            it3 = availablePortfolios2.iterator();
                            while (it3.hasNext()) {
                            }
                            List sorted2 = CollectionsKt.sorted(arrayList32);
                            int intValue2 = portfolioEntity5.getMaxPortfolioLevels().intValue();
                            switch (WhenMappings.$EnumSwitchMapping$2[accountEntity4.getProduct().getInvestmentType().ordinal()]) {
                            }
                            List list42 = listOf;
                            double doubleValue3 = portfolioEntity5.getMarketValue().doubleValue();
                            double doubleValue22 = portfolioEntity5.getNetContribution().doubleValue();
                            it4 = paginateEntity3.getItems().iterator();
                            double d3 = 0.0d;
                            double d22 = 0.0d;
                            while (it4.hasNext()) {
                            }
                            it5 = investmentOrdersEntity3.getItems().iterator();
                            while (it5.hasNext()) {
                            }
                            RecommendationReviewState recommendationReviewState2 = new RecommendationReviewState(str8, productEntity2, portfolioSuitabilityType, m12700smithersCeaDx_A, timeHorizonYearsFirstRecommendation22, sorted2, intValue2, portfolioProfile62, list42, portfolioRecommendationsEntity22, portfolioProfile4, doubleValue3, doubleValue22, d22 + d3, list, set);
                            defaultRaise8.complete();
                            return new Either.Right(recommendationReviewState2);
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            switch (getRecommendationReviewStateUseCase$execute$12.label) {
            }
        } catch (RaiseCancellationException e10) {
            e = e10;
        } catch (Throwable th10) {
            th = th10;
        }
        getRecommendationReviewStateUseCase$execute$1 = new GetRecommendationReviewStateUseCase$execute$1(getRecommendationReviewStateUseCase, continuation);
        getRecommendationReviewStateUseCase$execute$12 = getRecommendationReviewStateUseCase$execute$1;
        Object obj32 = getRecommendationReviewStateUseCase$execute$12.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    }

    private final Set<String> deprecatedSatellites(List<String> selectedSatellites, List<ModelPortfolioComponentsEntity.Component> availableSatellites) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : selectedSatellites) {
            String str = (String) obj;
            List<ModelPortfolioComponentsEntity.Component> list = availableSatellites;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ModelPortfolioComponentsEntity.Component) it.next()).getId());
            }
            if (!arrayList2.contains(str)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSet(arrayList);
    }

    private final TimeHorizonEntity getTimeHorizon(int timeHorizonYears, PortfolioTypeEntity portfolioType) {
        switch (WhenMappings.$EnumSwitchMapping$2[portfolioType.ordinal()]) {
            case 1:
                IntRange intRange = Companion.SIPPTimeHorizonEntity.INSTANCE.getSHORT();
                int first = intRange.getFirst();
                if (timeHorizonYears <= intRange.getLast() && first <= timeHorizonYears) {
                    return new TimeHorizonEntity.Short(timeHorizonYears, Companion.SIPPTimeHorizonEntity.INSTANCE.getSHORT());
                }
                IntRange medium = Companion.SIPPTimeHorizonEntity.INSTANCE.getMEDIUM();
                int first2 = medium.getFirst();
                if (timeHorizonYears <= medium.getLast() && first2 <= timeHorizonYears) {
                    return new TimeHorizonEntity.Medium(timeHorizonYears, Companion.SIPPTimeHorizonEntity.INSTANCE.getMEDIUM());
                }
                IntRange intRange2 = Companion.SIPPTimeHorizonEntity.INSTANCE.getLONG();
                return (timeHorizonYears > intRange2.getLast() || intRange2.getFirst() > timeHorizonYears) ? TimeHorizonEntity.Undefined.INSTANCE : new TimeHorizonEntity.Long(timeHorizonYears, Companion.SIPPTimeHorizonEntity.INSTANCE.getLONG());
            case 2:
                return TimeHorizonEntity.Undefined.INSTANCE;
            case 3:
            case 4:
            case 5:
                IntRange intRange3 = Companion.DefaultTimeHorizonEntity.INSTANCE.getSHORT();
                int first3 = intRange3.getFirst();
                if (timeHorizonYears <= intRange3.getLast() && first3 <= timeHorizonYears) {
                    return new TimeHorizonEntity.Short(timeHorizonYears, Companion.DefaultTimeHorizonEntity.INSTANCE.getSHORT());
                }
                IntRange medium2 = Companion.DefaultTimeHorizonEntity.INSTANCE.getMEDIUM();
                int first4 = medium2.getFirst();
                if (timeHorizonYears <= medium2.getLast() && first4 <= timeHorizonYears) {
                    return new TimeHorizonEntity.Medium(timeHorizonYears, Companion.DefaultTimeHorizonEntity.INSTANCE.getMEDIUM());
                }
                IntRange intRange4 = Companion.DefaultTimeHorizonEntity.INSTANCE.getLONG();
                int first5 = intRange4.getFirst();
                if (timeHorizonYears <= intRange4.getLast() && first5 <= timeHorizonYears) {
                    return new TimeHorizonEntity.Long(timeHorizonYears, Companion.DefaultTimeHorizonEntity.INSTANCE.getLONG());
                }
                IntRange very_long = Companion.DefaultTimeHorizonEntity.INSTANCE.getVERY_LONG();
                return (timeHorizonYears > very_long.getLast() || very_long.getFirst() > timeHorizonYears) ? TimeHorizonEntity.Undefined.INSTANCE : new TimeHorizonEntity.VeryLong(timeHorizonYears, Companion.DefaultTimeHorizonEntity.INSTANCE.getVERY_LONG());
            case 6:
                return TimeHorizonEntity.Undefined.INSTANCE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final int getTimeHorizonYearsFirstRecommendation(PortfolioEntity portfolioEntity) {
        if (Intrinsics.areEqual(portfolioEntity.getAccount().getProduct().getId(), ProductEntity.SIPPDiscretionaryV2.getKey()) || Intrinsics.areEqual(portfolioEntity.getAccount().getProduct().getId(), ProductEntity.SIPPDiscretionaryV2FAD.getKey())) {
            return Math.max(5, portfolioEntity.getTimeHorizonYears());
        }
        return portfolioEntity.getTimeHorizonYears();
    }
}
