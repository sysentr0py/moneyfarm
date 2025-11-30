package com.moneyfarm.sections.portfolio;

import android.app.Application;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.apppreferences.UpdateAppPreferencesUseCase;
import com.moneyfarm.core.interactors.portfolio.GetModelPortfolioBreakdownUseCase;
import com.moneyfarm.core.interactors.trading.GeneratePotentialOfPacChartUseCase;
import com.moneyfarm.core.interactors.trading.TradingOrdersListUseCase;
import com.moneyfarm.core.utils.GenericBannerKey;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.mappers.portfolio.ModelPortfolioBreakdownMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioCompositionMapper;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.mappers.product.ProductMapper;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.moneyfarm.data.publicApi.InvestmentAllocation;
import com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.account.AllowanceEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.portfolio.BenchmarkEntity;
import com.moneyfarm.domain.entities.portfolio.BenchmarkPerformanceHistoryEntity;
import com.moneyfarm.domain.entities.portfolio.HistoricalAnnualizedPerformanceEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PerformanceTypeEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioMarketValueBreakdownEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioPromotionInterestsEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.portfolio.XoPortfolioEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.series.PerformanceSeriesPerformanceType;
import com.moneyfarm.domain.entities.series.PerformanceSeriesType;
import com.moneyfarm.domain.entities.series.SeriesEntity;
import com.moneyfarm.domain.entities.series.TimeFramedSeriesEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.AllowanceRepository;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.BottomSheetStyle;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsActivity;
import com.moneyfarm.sections.activities.ActivitiesActivity;
import com.moneyfarm.sections.activities.models.Entry;
import com.moneyfarm.sections.cashbreakdown.CashBreakdownUIModel;
import com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtilsKt;
import com.moneyfarm.sections.instrument.discovery.CuratedCollectionsUIFlowProducer;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolio.PortfolioAssetAllocationActivity;
import com.moneyfarm.sections.portfolio.PortfolioDetailRoute;
import com.moneyfarm.sections.portfolio.PortfolioDetailViewModel;
import com.moneyfarm.sections.portfolio.common.EsgScoreData;
import com.moneyfarm.sections.portfolio.common.IsaCashBreakdownData;
import com.moneyfarm.sections.portfolio.common.PerformanceBenchmarkComparisonData;
import com.moneyfarm.sections.portfolio.common.PerformanceOverviewData;
import com.moneyfarm.sections.portfolio.common.PerformanceSectionData;
import com.moneyfarm.sections.portfolio.common.StatusData;
import com.moneyfarm.sections.portfolio.common.TimeFramesData;
import com.moneyfarm.sections.portfolio.common.ValueBreakdownData;
import com.moneyfarm.sections.portfolio.composables.SippFADInfoContentKt;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioActivitiesViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioAssetAllocationViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCashViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCompositionViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioEsgScoreViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioHoldingsViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioKeyPillarsViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioNotificationViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioPendingOrdersViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioPillarsUIModel;
import com.moneyfarm.sections.portfolio.models.PortfolioPromoBannerViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioRecurringOrdersViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioRecurringPlanBannerViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioSippTransfersViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioStatusViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioTaxAllowanceViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioThemesAddViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioXOCuratedCollectionsViewHolderModel;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolderKt;
import com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownActivity;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.common.ComposeBottomSheetCollector;
import com.moneyfarm.ui.mappers.ComponentsMapperKt;
import com.moneyfarm.ui.models.ImageModel;
import com.moneyfarm.ui.models.TimeFrame;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.moneyfarm.utils.MfTimeUtil;
import com.salesforce.marketingcloud.UrlHandler;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.getReadableAddress;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Currency;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\u008a\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ©\u00022\u00020\u00012\u00020\u00022\u00020\u0003:\u0004©\u0002ª\u0002BÅ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0013\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010#\u001a\u00020$\u0012\u0006\u0010%\u001a\u00020&\u0012\u0006\u0010'\u001a\u00020(\u0012\b\u0010)\u001a\u0004\u0018\u00010*\u0012\u0006\u0010+\u001a\u00020,\u0012\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.¢\u0006\u0004\b0\u00101J\t\u0010 \u0001\u001a\u00020UH\u0016J\u0018\u0010¡\u0001\u001a\u00020U2\u0006\u0010'\u001a\u00020(H\u0082@¢\u0006\u0003\u0010¢\u0001J\t\u0010£\u0001\u001a\u00020UH\u0016J\t\u0010¤\u0001\u001a\u00020UH\u0016J\t\u0010¥\u0001\u001a\u00020UH\u0016J*\u0010¤\u0001\u001a\u00020U2\u0007\u0010¦\u0001\u001a\u00020I2\u0007\u0010§\u0001\u001a\u00020G2\r\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020P09H\u0016J\u0013\u0010©\u0001\u001a\u00020U2\b\u0010ª\u0001\u001a\u00030«\u0001H\u0007J1\u0010¬\u0001\u001a\u00020U2&\u0010\u00ad\u0001\u001a!\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020G\u0012\n\u0012\b\u0012\u0004\u0012\u00020P09\u0012\u0004\u0012\u00020U0®\u0001H\u0002J\t\u0010¯\u0001\u001a\u00020UH\u0016J\u001f\u0010°\u0001\u001a\u0005\u0018\u00010±\u00012\u0007\u0010§\u0001\u001a\u00020G2\b\u0010²\u0001\u001a\u00030³\u0001H\u0002J\t\u0010´\u0001\u001a\u00020UH\u0016J\t\u0010µ\u0001\u001a\u00020UH\u0016J\t\u0010¶\u0001\u001a\u00020UH\u0016J\u001a\u0010·\u0001\u001a\u0004\u0018\u00010U2\u0007\u0010¸\u0001\u001a\u00020(H\u0002¢\u0006\u0003\u0010¹\u0001J=\u0010¶\u0001\u001a\u00020U2\u0007\u0010¦\u0001\u001a\u00020I2\n\u0010º\u0001\u001a\u0005\u0018\u00010»\u00012\n\u0010¼\u0001\u001a\u0005\u0018\u00010½\u00012\n\u0010¾\u0001\u001a\u0005\u0018\u00010³\u0001H\u0082@¢\u0006\u0003\u0010¿\u0001J6\u0010¶\u0001\u001a\u00020U2\u0007\u0010À\u0001\u001a\u00020(2\n\u0010º\u0001\u001a\u0005\u0018\u00010»\u00012\n\u0010¼\u0001\u001a\u0005\u0018\u00010½\u00012\n\u0010¾\u0001\u001a\u0005\u0018\u00010³\u0001H\u0016J\t\u0010Á\u0001\u001a\u00020UH\u0016J$\u0010Â\u0001\u001a\u00020U2\u0019\u0010~\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ã\u0001090T0WH\u0016J\u0012\u0010Ä\u0001\u001a\u00020U2\u0007\u0010Å\u0001\u001a\u000203H\u0016J\u0012\u0010Æ\u0001\u001a\u00020U2\u0007\u0010Ç\u0001\u001a\u00020(H\u0016J\t\u0010È\u0001\u001a\u00020UH\u0016J\t\u0010É\u0001\u001a\u00020UH\u0016JI\u0010Ê\u0001\u001a\u00030Ë\u00012\u0007\u0010¦\u0001\u001a\u00020I2\u000e\u0010Ì\u0001\u001a\t\u0012\u0005\u0012\u00030Í\u0001092\u000e\u0010Î\u0001\u001a\t\u0012\u0005\u0012\u00030Í\u0001092\u0014\u0010Ï\u0001\u001a\u000f\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020U0Ð\u0001H\u0002J\u000f\u0010Ñ\u0001\u001a\b\u0012\u0004\u0012\u00020(09H\u0002J\u0013\u0010Ò\u0001\u001a\u00020U2\b\u0010ª\u0001\u001a\u00030«\u0001H\u0007J\u0007\u0010Ó\u0001\u001a\u00020UJ\u0015\u0010Ô\u0001\u001a\u00020U2\n\u0010Õ\u0001\u001a\u0005\u0018\u00010Ö\u0001H\u0016J\u000f\u0010×\u0001\u001a\u00020U2\u0006\u0010'\u001a\u00020(J\t\u0010Ø\u0001\u001a\u00020UH\u0016J \u0010Ù\u0001\u001a\t\u0012\u0005\u0012\u00030Ú\u0001092\u000e\u0010Û\u0001\u001a\t\u0012\u0005\u0012\u00030Ü\u000109H\u0007J \u0010Ý\u0001\u001a\t\u0012\u0005\u0012\u00030Ú\u00010O2\u000e\u0010Û\u0001\u001a\t\u0012\u0005\u0012\u00030Ü\u000109H\u0007J$\u0010Þ\u0001\u001a\u00020(2\u0007\u0010ß\u0001\u001a\u00020(2\u0007\u0010à\u0001\u001a\u00020(2\u0007\u0010á\u0001\u001a\u000203H\u0007JO\u0010â\u0001\u001a\u0005\u0018\u00010ã\u00012\u0006\u0010'\u001a\u00020(2\b\u0010ä\u0001\u001a\u00030å\u00012\b\u0010æ\u0001\u001a\u00030ç\u00012\t\u0010ß\u0001\u001a\u0004\u0018\u00010(2\t\u0010à\u0001\u001a\u0004\u0018\u00010(2\b\u0010è\u0001\u001a\u00030é\u0001H\u0087@¢\u0006\u0003\u0010ê\u0001J\"\u0010ë\u0001\u001a\u0005\u0018\u00010ì\u00012\b\u0010æ\u0001\u001a\u00030ç\u00012\n\u0010í\u0001\u001a\u0005\u0018\u00010î\u0001H\u0007J\t\u0010ï\u0001\u001a\u00020UH\u0016J\t\u0010ð\u0001\u001a\u00020UH\u0016J\u0007\u0010ñ\u0001\u001a\u00020(J\t\u0010ò\u0001\u001a\u00020UH\u0007J\t\u0010ó\u0001\u001a\u00020UH\u0002J\t\u0010ô\u0001\u001a\u00020UH\u0007J\t\u0010õ\u0001\u001a\u00020UH\u0007J\t\u0010ö\u0001\u001a\u00020UH\u0007J\u0019\u0010÷\u0001\u001a\t\u0012\u0005\u0012\u00030Ü\u0001092\u0007\u0010¦\u0001\u001a\u00020IH\u0002JC\u0010ø\u0001\u001a\t\u0012\u0005\u0012\u00030Ü\u0001092\u0007\u0010¦\u0001\u001a\u00020I2\u0007\u0010ù\u0001\u001a\u00020?2\u000f\u0010ú\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010û\u00012\u0007\u0010Å\u0001\u001a\u000203H\u0082@¢\u0006\u0003\u0010ü\u0001J:\u0010ø\u0001\u001a\t\u0012\u0005\u0012\u00030Ü\u0001092\u0007\u0010¦\u0001\u001a\u00020I2\u000f\u0010ú\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010û\u00012\u0007\u0010Å\u0001\u001a\u000203H\u0082@¢\u0006\u0003\u0010ý\u0001JF\u0010þ\u0001\u001a\u0005\u0018\u00010ÿ\u00012\u0007\u0010ù\u0001\u001a\u00020?2\n\u0010²\u0001\u001a\u0005\u0018\u00010«\u00012\b\u0010ª\u0001\u001a\u00030\u0080\u00022\u0012\b\u0002\u0010\u0081\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u0082\u0002\u0018\u000109H\u0082@¢\u0006\u0003\u0010\u0083\u0002J-\u0010\u0084\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u0085\u0002\u0018\u0001092\b\u0010æ\u0001\u001a\u00030\u0086\u00022\b\u0010\u0087\u0002\u001a\u00030\u0088\u0002H\u0082@¢\u0006\u0003\u0010\u0089\u0002J(\u0010\u008a\u0002\u001a\u0011\u0012\u0005\u0012\u00030\u008c\u0002\u0012\u0005\u0012\u00030\u008d\u00020\u008b\u00022\u0007\u0010\u008e\u0002\u001a\u00020(H\u0082@¢\u0006\u0003\u0010¢\u0001J\u0012\u0010\u008f\u0002\u001a\u00020U2\u0007\u0010\u008e\u0002\u001a\u00020(H\u0002J5\u0010\u0090\u0002\u001a\t\u0012\u0005\u0012\u00030\u0091\u0002092\u0007\u0010¦\u0001\u001a\u00020I2\u0007\u0010ù\u0001\u001a\u00020?2\n\u0010²\u0001\u001a\u0005\u0018\u00010«\u0001H\u0082@¢\u0006\u0003\u0010\u0092\u0002J\u001b\u0010\u0093\u0002\u001a\u00020U2\u0007\u0010\u0094\u0002\u001a\u00020(2\u0007\u0010\u0095\u0002\u001a\u00020(H\u0016J\u0013\u0010\u0096\u0002\u001a\u00020U2\n\u0010\u0097\u0002\u001a\u0005\u0018\u00010\u0098\u0002J\t\u0010\u0099\u0002\u001a\u00020UH\u0016J\u0011\u0010\u009a\u0002\u001a\u00020U2\b\u0010\u009b\u0002\u001a\u00030\u009c\u0002J2\u0010\u009d\u0002\u001a\u0005\u0018\u00010\u009e\u0002*\u00030ç\u00012\b\u0010\u009f\u0002\u001a\u00030 \u00022\b\u0010¡\u0002\u001a\u00030 \u00022\u000b\b\u0002\u0010¢\u0002\u001a\u0004\u0018\u00010(H\u0007J\u0011\u0010\u009d\u0002\u001a\u0005\u0018\u00010\u009e\u0002*\u00030£\u0002H\u0007J\u0011\u0010\u009d\u0002\u001a\u0005\u0018\u00010\u009e\u0002*\u00030¤\u0002H\u0007J\u001b\u0010¥\u0002\u001a\u0005\u0018\u00010 \u00022\u0007\u0010¸\u0001\u001a\u00020(H\u0007¢\u0006\u0003\u0010¦\u0002J\u0010\u0010§\u0002\u001a\u0004\u0018\u00010(*\u00030¨\u0002H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00102\u001a\u0002038FX\u0087\u0004¢\u0006\f\u0012\u0004\b4\u00105\u001a\u0004\b6\u00107R \u00108\u001a\b\u0012\u0004\u0012\u00020:098FX\u0087\u0004¢\u0006\f\u0012\u0004\b;\u00105\u001a\u0004\b<\u0010=R\u001b\u0010>\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b@\u0010AR\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020P0OX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020U0T0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020U0T0W¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u001c\u0010Z\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010U0T0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010[\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010U0T0W¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010YR\u0014\u0010]\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\b\n\u0000\u001a\u0004\b`\u0010YR\u0014\u0010a\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\b\n\u0000\u001a\u0004\bc\u0010YR\u0014\u0010d\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\b\n\u0000\u001a\u0004\bf\u0010YR\u0014\u0010g\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\b\n\u0000\u001a\u0004\bi\u0010YR\u0014\u0010j\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\b\n\u0000\u001a\u0004\bl\u0010YR\u0014\u0010m\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\b\n\u0000\u001a\u0004\bo\u0010YR\u0014\u0010p\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\b\n\u0000\u001a\u0004\br\u0010YR!\u0010s\u001a\b\u0012\u0004\u0012\u00020^0S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010C\u001a\u0004\bt\u0010uR\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\b\n\u0000\u001a\u0004\bx\u0010YR\u0014\u0010y\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010z\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\b\n\u0000\u001a\u0004\b{\u0010YR\u0014\u0010|\u001a\b\u0012\u0004\u0012\u00020^0}X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010~\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010YR\u0015\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010YR\u001b\u0010\u0083\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0T0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0084\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0T0W¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010YR\u0015\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010YR\u0015\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020^0}X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010YR\"\u0010\u008c\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008d\u0001090T0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010YR\u0015\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\t\n\u0000\u001a\u0005\b\u0093\u0001\u0010YR\u0015\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010YR\u0015\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010YR\u0015\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\t\n\u0000\u001a\u0005\b\u009c\u0001\u0010YR\u0015\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020^0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020^0W¢\u0006\t\n\u0000\u001a\u0005\b\u009f\u0001\u0010Y¨\u0006«\u0002"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel;", "Lcom/moneyfarm/MfViewModel;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailDelegate;", "Lcom/moneyfarm/sections/portfolio/PortfolioXODetailDelegate;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "allowanceRepository", "Lcom/moneyfarm/domain/repository/AllowanceRepository;", "portfolioRecommendationRepository", "Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;", "getModelPortfolioBreakdownUseCase", "Lcom/moneyfarm/core/interactors/portfolio/GetModelPortfolioBreakdownUseCase;", "tradingRepository", "Lkotlin/Lazy;", "Lcom/moneyfarm/domain/repository/TradingRepository;", "updateAppPreferencesUseCase", "Lcom/moneyfarm/core/interactors/apppreferences/UpdateAppPreferencesUseCase;", "getTradingPendingOrdersUseCase", "Lcom/moneyfarm/core/interactors/trading/TradingOrdersListUseCase;", "portfolioQuickActionsUseCase", "Lcom/moneyfarm/sections/portfolio/PortfolioQuickActionsUseCase;", "portfolioKeyPillarsUseCase", "Lcom/moneyfarm/sections/portfolio/PortfolioKeyPillarsUseCase;", "curatedCollectionsUIFlowProducer", "Lcom/moneyfarm/sections/instrument/discovery/CuratedCollectionsUIFlowProducer;", "investmentAllocationMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "investmentStyleMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "compositionMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioCompositionMapper;", "productMapper", "Lcom/moneyfarm/data/mappers/product/ProductMapper;", "portfolioId", "", "paymentStatus", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailRoute;", "<init>", "(Landroid/app/Application;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/domain/repository/AllowanceRepository;Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;Lcom/moneyfarm/core/interactors/portfolio/GetModelPortfolioBreakdownUseCase;Lkotlin/Lazy;Lcom/moneyfarm/core/interactors/apppreferences/UpdateAppPreferencesUseCase;Lcom/moneyfarm/core/interactors/trading/TradingOrdersListUseCase;Lcom/moneyfarm/sections/portfolio/PortfolioQuickActionsUseCase;Lcom/moneyfarm/sections/portfolio/PortfolioKeyPillarsUseCase;Lkotlin/Lazy;Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;Lcom/moneyfarm/data/mappers/portfolio/PortfolioCompositionMapper;Lcom/moneyfarm/data/mappers/product/ProductMapper;Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/navigation/routing/NavigationFlow;)V", "defaultTimeframe", "Lcom/moneyfarm/ui/models/TimeFrame;", "getDefaultTimeframe$annotations", "()V", "getDefaultTimeframe", "()Lcom/moneyfarm/ui/models/TimeFrame;", "performanceSections", "", "Lcom/moneyfarm/sections/portfolio/common/PerformanceSectionData;", "getPerformanceSections$annotations", "getPerformanceSections", "()Ljava/util/List;", "inviteFriendPortfolioPerformanceBreakdown", "", "getInviteFriendPortfolioPerformanceBreakdown", "()Z", "inviteFriendPortfolioPerformanceBreakdown$delegate", "Lkotlin/Lazy;", "mUser", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "mAccount", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "mPortfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "mModelPortfolio", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "mAllowance", "Lcom/moneyfarm/domain/entities/account/AllowanceEntity;", "mDisinvestmentRequests", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "mLegacyId", "mPortfolioRenameLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "portfolioRenameLiveData", "Landroidx/lifecycle/LiveData;", "getPortfolioRenameLiveData", "()Landroidx/lifecycle/LiveData;", "mPortfolioDeleteLiveData", "portfolioDeleteLiveData", "getPortfolioDeleteLiveData", "mPortfolioAssetAllocationLiveData", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "portfolioAssetAllocationLiveData", "getPortfolioAssetAllocationLiveData", "mPortfolioNotificationLiveData", "portfolioNotificationLiveData", "getPortfolioNotificationLiveData", "mPortfolioIsaAllowanceLiveData", "portfolioIsaAllowanceLiveData", "getPortfolioIsaAllowanceLiveData", "mPortfolioJisaAllowanceLiveData", "portfolioJisaAllowanceLiveData", "getPortfolioJisaAllowanceLiveData", "mPortfolioPromoBannerLiveData", "portfolioPromoBannerLiveData", "getPortfolioPromoBannerLiveData", "mPortfolioStatusLiveData", "portfolioStatusLiveData", "getPortfolioStatusLiveData", "mPortfolioEsgScoreLiveData", "portfolioEsgScoreLiveData", "getPortfolioEsgScoreLiveData", "mPortfolioChartLiveData", "getMPortfolioChartLiveData", "()Landroidx/lifecycle/MutableLiveData;", "mPortfolioChartLiveData$delegate", "portfolioChartLiveData", "getPortfolioChartLiveData", "mPortfolioSippTransferLiveData", "portfolioSippTransferLiveData", "getPortfolioSippTransferLiveData", "mActivitiesMediatorLiveData", "Landroidx/lifecycle/MediatorLiveData;", "activitiesLiveData", "getActivitiesLiveData", "mPortfolioHoldingsLiveData", "portfolioHoldingsLiveData", "getPortfolioHoldingsLiveData", "mPortfolioLiveData", "portfolioLiveData", "getPortfolioLiveData", "mPortfolioCashLiveData", "portfolioCashLiveData", "getPortfolioCashLiveData", "mPendingOrdersMediatorLiveData", "pendingOrderLiveData", "getPendingOrderLiveData", "mPendingOrderListLiveData", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;", "mPortfolioXOCuratedCollectionsLiveData", "portfolioXOCuratedCollectionsLiveData", "getPortfolioXOCuratedCollectionsLiveData", "mPortfolioKeyPillarsLiveData", "portfolioKeyPillarsLiveData", "getPortfolioKeyPillarsLiveData", "mPortfolioRecurringOrdersLiveData", "portfolioRecurringOrdersLiveData", "getPortfolioRecurringOrdersLiveData", "mPortfolioRecurringPlanBannerLiveData", "portfolioRecurringPlanBannerLiveData", "getPortfolioRecurringPlanBannerLiveData", "mPortfolioThemesAddLiveData", "portfolioThemesAddLiveData", "getPortfolioThemesAddLiveData", "mPortfolioCompositionLiveData", "portfolioCompositionLiveData", "getPortfolioCompositionLiveData", "fetchPortfolio", "checkDisinvestmentRequests", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reloadAll", "reloadChart", "reloadNotifications", "portfolio", "account", "disinvestmentRequests", "showBottomSheetPerformanceType", "performanceType", "Lcom/moneyfarm/data/enum/PerformanceType;", "onPortfolio", "block", "Lkotlin/Function3;", "reloadSuitabilityCard", "getAllowanceModel", "Lcom/moneyfarm/sections/portfolio/models/PortfolioTaxAllowanceViewHolderModel;", "type", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "reloadIsaAllowance", "reloadJisaAllowance", "reloadAssetAllocation", "loadLifeInsuranceAllocation", "modelPortfolioId", "(Ljava/lang/String;)Lkotlin/Unit;", "investmentAllocation", "Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "investmentStyle", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "portfolioType", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;Lcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "portfolioUUID", "reloadInvestmentFocus", "registerActivitiesLiveData", "Lcom/moneyfarm/sections/activities/models/Entry;", "onChartTimeFrameChange", "timeFrame", "renamePortfolio", "newName", "deletePortfolio", "reloadHoldings", "mapHoldingsToHoldingContainer", "Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer;", "portfolioHoldings", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "instrumentPortfolioHoldings", "onClick", "Lkotlin/Function1;", "getCurrencySegments", "onChangePerformanceType", "navigateToDiscover", "registerPendingOrderLiveData", "ordersHistoryClickListener", "Landroid/view/View$OnClickListener;", "getPendingOrderByPortfolioId", "reloadCash", "getEarnings", "", "series", "Lcom/moneyfarm/data/publicApi/HistorySeries;", "getAvgTotalMarketValue", "formatTimeFrameDates", "fromDate", "toDate", "selectedTimeFrame", "getValueBreakdown", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData;", "investmentStrategy", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "timeFramesData", "Lcom/moneyfarm/sections/portfolio/common/TimeFramesData;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;Lcom/moneyfarm/domain/entities/product/ProductEntity;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/portfolio/common/TimeFramesData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getIsaCashBreakdown", "Lcom/moneyfarm/sections/portfolio/common/IsaCashBreakdownData;", "promotionInterests", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPromotionInterestsEntity;", "onClickCashDetails", "onClickPortfolioInsights", "getPortfolioId", "reloadPromoBanner", "dismissPromoBanner", "reloadXOCuratedCollections", "reloadRecurringPlanOrders", "reloadKeyPillars", "getLifeInsuranceFakeSeries", "getSeries", "retrievePerformanceHistory", "supportedPerformanceTypes", "", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;ZLjava/util/Set;Lcom/moneyfarm/ui/models/TimeFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Ljava/util/Set;Lcom/moneyfarm/ui/models/TimeFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTimeFramedSeriesSinceInception", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity;", "Lcom/moneyfarm/domain/entities/series/PerformanceSeriesPerformanceType;", "exclusions", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity$Exclusion;", "(ZLcom/moneyfarm/data/enum/PerformanceType;Lcom/moneyfarm/domain/entities/series/PerformanceSeriesPerformanceType;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBenchmarks", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkEntity;", "Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "currency", "Lcom/moneyfarm/domain/entities/portfolio/Currency;", "(Lcom/moneyfarm/domain/entities/account/AccountProductEntity;Lcom/moneyfarm/domain/entities/portfolio/Currency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBenchmarkHistoricalPerformance", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity;", "code", "fetchBenchmark", "getHistoricalAnnualizedPerformances", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity;", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;ZLcom/moneyfarm/data/enum/PerformanceType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showInfoBottomSheet", "title", "markdown", "showCustomInfoBottomSheet", "content", "Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector$UIContent;", "reloadSippTransfers", "onAction", UrlHandler.ACTION, "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "toStatusDataItem", "Lcom/moneyfarm/sections/portfolio/common/StatusData$Item;", "riskLevel", "", "riskLevels", "customTitle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "mapPipRiskLevel", "(Ljava/lang/String;)Ljava/lang/Integer;", "getPipStatusDataLabel", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity$Recommendation;", "Companion", "PortfolioDetailAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel extends MfViewModel implements PortfolioDetailDelegate, PortfolioXODetailDelegate {
    public static final int ACTIVITIES_COUNT = 5;
    private final LiveData<AbsPortfolioViewHolderModel> activitiesLiveData;
    private final AllowanceRepository allowanceRepository;
    private final Application application;
    private final PortfolioCompositionMapper compositionMapper;
    private final Lazy<CuratedCollectionsUIFlowProducer> curatedCollectionsUIFlowProducer;
    private final Datamanager dataManager;
    private final GetModelPortfolioBreakdownUseCase getModelPortfolioBreakdownUseCase;
    private final TradingOrdersListUseCase getTradingPendingOrdersUseCase;
    private final InvestmentAllocationMapper investmentAllocationMapper;
    private final InvestmentStyleMapper investmentStyleMapper;

    /* renamed from: inviteFriendPortfolioPerformanceBreakdown$delegate, reason: from kotlin metadata */
    private final Lazy inviteFriendPortfolioPerformanceBreakdown;
    private AccountEntity mAccount;
    private final MediatorLiveData<AbsPortfolioViewHolderModel> mActivitiesMediatorLiveData;
    private AllowanceEntity mAllowance;
    private final List<PortfolioDisinvestmentRequestEntity> mDisinvestmentRequests;
    private String mLegacyId;
    private ModelPortfolioEntity mModelPortfolio;
    private final MutableLiveData<LiveDataResult<List<OrderUIModel>>> mPendingOrderListLiveData;
    private final MediatorLiveData<AbsPortfolioViewHolderModel> mPendingOrdersMediatorLiveData;
    private PortfolioDefinition mPortfolio;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioAssetAllocationLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioCashLiveData;

    /* renamed from: mPortfolioChartLiveData$delegate, reason: from kotlin metadata */
    private final Lazy mPortfolioChartLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioCompositionLiveData;
    private final MutableLiveData<LiveDataResult<Unit>> mPortfolioDeleteLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioEsgScoreLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioHoldingsLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioIsaAllowanceLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioJisaAllowanceLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioKeyPillarsLiveData;
    private final MutableLiveData<LiveDataResult<PortfolioDefinition>> mPortfolioLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioNotificationLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioPromoBannerLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioRecurringOrdersLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioRecurringPlanBannerLiveData;
    private final MutableLiveData<LiveDataResult<Unit>> mPortfolioRenameLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioSippTransferLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioStatusLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioThemesAddLiveData;
    private final MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioXOCuratedCollectionsLiveData;
    private UserEntity mUser;
    private final NavigationFlow<PortfolioDetailRoute> navigationFlow;
    private final PaymentEntity.Status paymentStatus;
    private final LiveData<AbsPortfolioViewHolderModel> pendingOrderLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioAssetAllocationLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioCashLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioChartLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioCompositionLiveData;
    private final LiveData<LiveDataResult<Unit>> portfolioDeleteLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioEsgScoreLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioHoldingsLiveData;
    private final String portfolioId;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioIsaAllowanceLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioJisaAllowanceLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioKeyPillarsLiveData;
    private final PortfolioKeyPillarsUseCase portfolioKeyPillarsUseCase;
    private final LiveData<LiveDataResult<PortfolioDefinition>> portfolioLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioNotificationLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioPromoBannerLiveData;
    private final PortfolioQuickActionsUseCase portfolioQuickActionsUseCase;
    private final PortfolioRecommendationRepository portfolioRecommendationRepository;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioRecurringOrdersLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioRecurringPlanBannerLiveData;
    private final LiveData<LiveDataResult<Unit>> portfolioRenameLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioSippTransferLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioStatusLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioThemesAddLiveData;
    private final LiveData<AbsPortfolioViewHolderModel> portfolioXOCuratedCollectionsLiveData;
    private final PreferencesManager preferencesManager;
    private final ProductMapper productMapper;
    private final Trackers trackers;
    private final Lazy<TradingRepository> tradingRepository;
    private final UpdateAppPreferencesUseCase updateAppPreferencesUseCase;
    private final UserDataSource userDataSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<PortfolioTypeEntity> THEMES_SUPPORTED_PORTFOLIO_TYPES = CollectionsKt.listOf((Object[]) new PortfolioTypeEntity[]{PortfolioTypeEntity.GIA, PortfolioTypeEntity.ISA});
    private static final List<TimeFrame.Preset> SUPPORTED_TIME_FRAMES = CollectionsKt.listOf((Object[]) new TimeFrame.Preset[]{TimeFrame.Preset.ONE_MONTH, TimeFrame.Preset.THREE_MONTHS, TimeFrame.Preset.SIX_MONTHS, TimeFrame.Preset.ONE_YEAR, TimeFrame.Preset.YTD, TimeFrame.Preset.ALL});

    /* compiled from: PortfolioDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;

        static {
            int[] iArr = new int[PerformanceSectionData.Type.values().length];
            try {
                iArr[PerformanceSectionData.Type.BenchmarkComparison.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PerformanceSectionData.Type.ContributionImpact.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PerformanceSectionData.Type.Overview.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PerformanceSectionData.Type.PastAndFutureReturns.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PerformanceSectionData.Type.AiAnalysis.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PerformanceType.values().length];
            try {
                iArr2[PerformanceType.MoneyWeighted.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PerformanceType.TimeWeighted.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PortfolioTypeEntity.values().length];
            try {
                iArr3[PortfolioTypeEntity.ISA.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[PortfolioTypeEntity.JISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[PortfolioTypeEntity.PIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[InvestmentStyleEntity.values().length];
            try {
                iArr4[InvestmentStyleEntity.Cash.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[InvestmentStyleEntity.ESG.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[InvestmentStyleEntity.Classic.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[InvestmentStyleEntity.CustomBlend.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[InvestmentStyleEntity.Thematic.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[InvestmentStyleEntity.Undefined.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[InvestmentStrategyEntity.values().length];
            try {
                iArr5[InvestmentStrategyEntity.Discretionary.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr5[InvestmentStrategyEntity.Advisory.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr5[InvestmentStrategyEntity.AdviceAndExecution.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr5[InvestmentStrategyEntity.XO.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[ProductEntity.values().length];
            try {
                iArr6[ProductEntity.GiaAdvisory.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr6[ProductEntity.GiaDiscretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr6[ProductEntity.IsaCash.ordinal()] = 3;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr6[ProductEntity.IsaDiscretionary.ordinal()] = 4;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr6[ProductEntity.JisaDiscretionary.ordinal()] = 5;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr6[ProductEntity.PipDiscretionary.ordinal()] = 6;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr6[ProductEntity.SIPPDiscretionary.ordinal()] = 7;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr6[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 8;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[ProductEntity.SIPPDiscretionaryV2FAD.ordinal()] = 9;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[ProductEntity.LifeInsuranceDiscretionary.ordinal()] = 10;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr6[ProductEntity.GiaAdviceAndExecution.ordinal()] = 11;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr6[ProductEntity.GiaExecutionOnly.ordinal()] = 12;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr6[ProductEntity.IsaExecutionOnly.ordinal()] = 13;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr6[ProductEntity.Unknown.ordinal()] = 14;
            } catch (NoSuchFieldError unused34) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[InvestmentAllocationEntity.values().length];
            try {
                iArr7[InvestmentAllocationEntity.Fixed.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr7[InvestmentAllocationEntity.Managed.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr7[InvestmentAllocationEntity.ManagedComponents.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr7[InvestmentAllocationEntity.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused38) {
            }
            $EnumSwitchMapping$6 = iArr7;
        }
    }

    public static /* synthetic */ void getDefaultTimeframe$annotations() {
    }

    public static /* synthetic */ void getPerformanceSections$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBottomSheetPerformanceType$lambda$26$lambda$25(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBottomSheetPerformanceType$lambda$27(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBottomSheetPerformanceType$lambda$29$lambda$28(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBottomSheetPerformanceType$lambda$30(View view) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioDetailViewModel(Application application, Datamanager dataManager, UserDataSource userDataSource, PreferencesManager preferencesManager, AllowanceRepository allowanceRepository, PortfolioRecommendationRepository portfolioRecommendationRepository, GetModelPortfolioBreakdownUseCase getModelPortfolioBreakdownUseCase, Lazy<? extends TradingRepository> tradingRepository, UpdateAppPreferencesUseCase updateAppPreferencesUseCase, TradingOrdersListUseCase getTradingPendingOrdersUseCase, PortfolioQuickActionsUseCase portfolioQuickActionsUseCase, PortfolioKeyPillarsUseCase portfolioKeyPillarsUseCase, Lazy<CuratedCollectionsUIFlowProducer> curatedCollectionsUIFlowProducer, InvestmentAllocationMapper investmentAllocationMapper, InvestmentStyleMapper investmentStyleMapper, PortfolioCompositionMapper compositionMapper, ProductMapper productMapper, String portfolioId, PaymentEntity.Status status, Trackers trackers, NavigationFlow<PortfolioDetailRoute> navigationFlow) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(allowanceRepository, "allowanceRepository");
        Intrinsics.checkNotNullParameter(portfolioRecommendationRepository, "portfolioRecommendationRepository");
        Intrinsics.checkNotNullParameter(getModelPortfolioBreakdownUseCase, "getModelPortfolioBreakdownUseCase");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(updateAppPreferencesUseCase, "updateAppPreferencesUseCase");
        Intrinsics.checkNotNullParameter(getTradingPendingOrdersUseCase, "getTradingPendingOrdersUseCase");
        Intrinsics.checkNotNullParameter(portfolioQuickActionsUseCase, "portfolioQuickActionsUseCase");
        Intrinsics.checkNotNullParameter(portfolioKeyPillarsUseCase, "portfolioKeyPillarsUseCase");
        Intrinsics.checkNotNullParameter(curatedCollectionsUIFlowProducer, "curatedCollectionsUIFlowProducer");
        Intrinsics.checkNotNullParameter(investmentAllocationMapper, "investmentAllocationMapper");
        Intrinsics.checkNotNullParameter(investmentStyleMapper, "investmentStyleMapper");
        Intrinsics.checkNotNullParameter(compositionMapper, "compositionMapper");
        Intrinsics.checkNotNullParameter(productMapper, "productMapper");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.application = application;
        this.dataManager = dataManager;
        this.userDataSource = userDataSource;
        this.preferencesManager = preferencesManager;
        this.allowanceRepository = allowanceRepository;
        this.portfolioRecommendationRepository = portfolioRecommendationRepository;
        this.getModelPortfolioBreakdownUseCase = getModelPortfolioBreakdownUseCase;
        this.tradingRepository = tradingRepository;
        this.updateAppPreferencesUseCase = updateAppPreferencesUseCase;
        this.getTradingPendingOrdersUseCase = getTradingPendingOrdersUseCase;
        this.portfolioQuickActionsUseCase = portfolioQuickActionsUseCase;
        this.portfolioKeyPillarsUseCase = portfolioKeyPillarsUseCase;
        this.curatedCollectionsUIFlowProducer = curatedCollectionsUIFlowProducer;
        this.investmentAllocationMapper = investmentAllocationMapper;
        this.investmentStyleMapper = investmentStyleMapper;
        this.compositionMapper = compositionMapper;
        this.productMapper = productMapper;
        this.portfolioId = portfolioId;
        this.paymentStatus = status;
        this.trackers = trackers;
        this.navigationFlow = navigationFlow;
        this.inviteFriendPortfolioPerformanceBreakdown = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean inviteFriendPortfolioPerformanceBreakdown_delegate$lambda$6;
                inviteFriendPortfolioPerformanceBreakdown_delegate$lambda$6 = PortfolioDetailViewModel.inviteFriendPortfolioPerformanceBreakdown_delegate$lambda$6();
                return Boolean.valueOf(inviteFriendPortfolioPerformanceBreakdown_delegate$lambda$6);
            }
        });
        this.mDisinvestmentRequests = new ArrayList();
        MutableLiveData<LiveDataResult<Unit>> mutableLiveData = new MutableLiveData<>();
        this.mPortfolioRenameLiveData = mutableLiveData;
        this.portfolioRenameLiveData = mutableLiveData;
        MutableLiveData<LiveDataResult<Unit>> mutableLiveData2 = new MutableLiveData<>();
        this.mPortfolioDeleteLiveData = mutableLiveData2;
        this.portfolioDeleteLiveData = mutableLiveData2;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData3 = new MutableLiveData<>(new PortfolioAssetAllocationViewHolderModel(ViewHolderState.NOT_READY, null, null, false, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null));
        this.mPortfolioAssetAllocationLiveData = mutableLiveData3;
        this.portfolioAssetAllocationLiveData = mutableLiveData3;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData4 = new MutableLiveData<>(new PortfolioNotificationViewHolderModel(null, ViewHolderState.NOT_READY, 1, null));
        this.mPortfolioNotificationLiveData = mutableLiveData4;
        this.portfolioNotificationLiveData = mutableLiveData4;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData5 = new MutableLiveData<>(new PortfolioTaxAllowanceViewHolderModel(PortfolioTypeEntity.ISA, null, null, null, false, ViewHolderState.NOT_READY, 30, null));
        this.mPortfolioIsaAllowanceLiveData = mutableLiveData5;
        this.portfolioIsaAllowanceLiveData = mutableLiveData5;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData6 = new MutableLiveData<>(new PortfolioTaxAllowanceViewHolderModel(PortfolioTypeEntity.JISA, null, null, null, false, ViewHolderState.NOT_READY, 30, null));
        this.mPortfolioJisaAllowanceLiveData = mutableLiveData6;
        this.portfolioJisaAllowanceLiveData = mutableLiveData6;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData7 = new MutableLiveData<>(new PortfolioPromoBannerViewHolderModel(ViewHolderState.NOT_READY, null, 2, null));
        this.mPortfolioPromoBannerLiveData = mutableLiveData7;
        this.portfolioPromoBannerLiveData = mutableLiveData7;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData8 = new MutableLiveData<>(new PortfolioStatusViewHolderModel(ViewHolderState.NOT_READY, null, new PortfolioDetailViewModel$mPortfolioStatusLiveData$1(this), 2, null));
        this.mPortfolioStatusLiveData = mutableLiveData8;
        this.portfolioStatusLiveData = mutableLiveData8;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData9 = new MutableLiveData<>(new PortfolioEsgScoreViewHolderModel(ViewHolderState.NOT_READY, null, new PortfolioDetailViewModel$mPortfolioEsgScoreLiveData$1(this), 2, null));
        this.mPortfolioEsgScoreLiveData = mutableLiveData9;
        this.portfolioEsgScoreLiveData = mutableLiveData9;
        this.mPortfolioChartLiveData = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                MutableLiveData mPortfolioChartLiveData_delegate$lambda$9;
                mPortfolioChartLiveData_delegate$lambda$9 = PortfolioDetailViewModel.mPortfolioChartLiveData_delegate$lambda$9(PortfolioDetailViewModel.this);
                return mPortfolioChartLiveData_delegate$lambda$9;
            }
        });
        this.portfolioChartLiveData = getMPortfolioChartLiveData();
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData10 = new MutableLiveData<>();
        this.mPortfolioSippTransferLiveData = mutableLiveData10;
        this.portfolioSippTransferLiveData = mutableLiveData10;
        MediatorLiveData<AbsPortfolioViewHolderModel> mediatorLiveData = new MediatorLiveData<>();
        mediatorLiveData.setValue(new PortfolioActivitiesViewHolderModel(null, false, ViewHolderState.NOT_READY, null, 11, null));
        this.mActivitiesMediatorLiveData = mediatorLiveData;
        this.activitiesLiveData = mediatorLiveData;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData11 = new MutableLiveData<>(new PortfolioHoldingsViewHolderModel(null, null, null, ViewHolderState.NOT_READY, 7, null));
        this.mPortfolioHoldingsLiveData = mutableLiveData11;
        this.portfolioHoldingsLiveData = mutableLiveData11;
        MutableLiveData<LiveDataResult<PortfolioDefinition>> mutableLiveData12 = new MutableLiveData<>();
        this.mPortfolioLiveData = mutableLiveData12;
        this.portfolioLiveData = mutableLiveData12;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData13 = new MutableLiveData<>(new PortfolioCashViewHolderModel(null, null, false, ViewHolderState.NOT_READY, 7, null));
        this.mPortfolioCashLiveData = mutableLiveData13;
        this.portfolioCashLiveData = mutableLiveData13;
        MediatorLiveData<AbsPortfolioViewHolderModel> mediatorLiveData2 = new MediatorLiveData<>();
        mediatorLiveData2.setValue(new PortfolioPendingOrdersViewHolderModel(null, dataManager.getPlatform(), false, null, ViewHolderState.NOT_READY, 13, null));
        this.mPendingOrdersMediatorLiveData = mediatorLiveData2;
        this.pendingOrderLiveData = mediatorLiveData2;
        this.mPendingOrderListLiveData = new MutableLiveData<>();
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData14 = new MutableLiveData<>(new PortfolioXOCuratedCollectionsViewHolderModel(ViewHolderState.NOT_READY, null, null, null, 14, null));
        this.mPortfolioXOCuratedCollectionsLiveData = mutableLiveData14;
        this.portfolioXOCuratedCollectionsLiveData = mutableLiveData14;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData15 = new MutableLiveData<>(new PortfolioKeyPillarsViewHolderModel(ViewHolderState.NOT_READY, null, null, null, 14, null));
        this.mPortfolioKeyPillarsLiveData = mutableLiveData15;
        this.portfolioKeyPillarsLiveData = mutableLiveData15;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData16 = new MutableLiveData<>(new PortfolioRecurringOrdersViewHolderModel(ViewHolderState.NOT_READY, null, null, 6, null));
        this.mPortfolioRecurringOrdersLiveData = mutableLiveData16;
        this.portfolioRecurringOrdersLiveData = mutableLiveData16;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData17 = new MutableLiveData<>(new PortfolioRecurringPlanBannerViewHolderModel(null, ViewHolderState.NOT_READY, 1, null));
        this.mPortfolioRecurringPlanBannerLiveData = mutableLiveData17;
        this.portfolioRecurringPlanBannerLiveData = mutableLiveData17;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData18 = new MutableLiveData<>(new PortfolioThemesAddViewHolderModel(ViewHolderState.NOT_READY, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }));
        this.mPortfolioThemesAddLiveData = mutableLiveData18;
        this.portfolioThemesAddLiveData = mutableLiveData18;
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData19 = new MutableLiveData<>(new PortfolioCompositionViewHolderModel(ViewHolderState.NOT_READY, null, null, null, 14, null));
        this.mPortfolioCompositionLiveData = mutableLiveData19;
        this.portfolioCompositionLiveData = mutableLiveData19;
    }

    /* compiled from: PortfolioDetailViewModel.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$Companion;", "", "<init>", "()V", "ACTIVITIES_COUNT", "", "THEMES_SUPPORTED_PORTFOLIO_TYPES", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "getTHEMES_SUPPORTED_PORTFOLIO_TYPES", "()Ljava/util/List;", "SUPPORTED_TIME_FRAMES", "Lcom/moneyfarm/ui/models/TimeFrame$Preset;", "getSUPPORTED_TIME_FRAMES$annotations", "getSUPPORTED_TIME_FRAMES", "getXoFreeTradesPromoBannerContent", "Lcom/moneyfarm/sections/portfolio/models/PortfolioPromoBannerViewHolderModel$Content;", "context", "Landroid/content/Context;", "productId", "", "portfolioId", "navigateTo", "Lkotlin/Function1;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "", "onDismissBanner", "Lkotlin/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getSUPPORTED_TIME_FRAMES$annotations() {
        }

        private Companion() {
        }

        public final List<PortfolioTypeEntity> getTHEMES_SUPPORTED_PORTFOLIO_TYPES() {
            return PortfolioDetailViewModel.THEMES_SUPPORTED_PORTFOLIO_TYPES;
        }

        public final List<TimeFrame.Preset> getSUPPORTED_TIME_FRAMES() {
            return PortfolioDetailViewModel.SUPPORTED_TIME_FRAMES;
        }

        public final PortfolioPromoBannerViewHolderModel.Content getXoFreeTradesPromoBannerContent(Context context, final String productId, final String portfolioId, final Function1<? super AppRoute.RouteTo, Unit> navigateTo, Function0<Unit> onDismissBanner) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(navigateTo, "navigateTo");
            Intrinsics.checkNotNullParameter(onDismissBanner, "onDismissBanner");
            return new PortfolioPromoBannerViewHolderModel.Content(MfSSmithersKey.INSTANCE.m15570getPortfolioDetailsPromoFreeTradesTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m15568getPortfolioDetailsPromoFreeTradesDescriptionJxLJQgU(), ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m15569getPortfolioDetailsPromoFreeTradesImagePathJxLJQgU())), MfSSmithersKey.INSTANCE.m15567getPortfolioDetailsPromoFreeTradesCtaLabelJxLJQgU(), new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit xoFreeTradesPromoBannerContent$lambda$0;
                    xoFreeTradesPromoBannerContent$lambda$0 = PortfolioDetailViewModel.Companion.getXoFreeTradesPromoBannerContent$lambda$0(Function1.this, productId, portfolioId);
                    return xoFreeTradesPromoBannerContent$lambda$0;
                }
            }, onDismissBanner, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getXoFreeTradesPromoBannerContent$lambda$0(Function1 function1, String str, String str2) {
            function1.invoke(new AppRoute.RouteToDiscoverXOPortfolio(str, str2, null, 4, null));
            return Unit.INSTANCE;
        }
    }

    public final TimeFrame getDefaultTimeframe() {
        String str = (String) FeatureProviders.INSTANCE.getBehaviourValueOrNull(new Feature.PortfolioDetailsPerformanceDefaultRange(), Reflection.getOrCreateKotlinClass(String.class));
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 1596) {
                if (hashCode != 1608) {
                    if (hashCode != 1658) {
                        if (hashCode != 1751) {
                            if (hashCode != 88201) {
                                if (hashCode == 1130313880 && str.equals("SINCE_INCEPTION")) {
                                    return TimeFrame.Preset.ALL;
                                }
                            } else if (str.equals("YTD")) {
                                return TimeFrame.Preset.YTD;
                            }
                        } else if (str.equals("6M")) {
                            return TimeFrame.Preset.SIX_MONTHS;
                        }
                    } else if (str.equals("3M")) {
                        return TimeFrame.Preset.THREE_MONTHS;
                    }
                } else if (str.equals("1Y")) {
                    return TimeFrame.Preset.ONE_YEAR;
                }
            } else if (str.equals(GeneratePotentialOfPacChartUseCase.ONE_MONTH)) {
                return TimeFrame.Preset.ONE_MONTH;
            }
        }
        return TimeFrame.Preset.ALL;
    }

    public final List<PerformanceSectionData> getPerformanceSections() {
        final List createListBuilder = CollectionsKt.createListBuilder();
        for (final PerformanceSectionData.Type type : PerformanceSectionData.Type.getEntries()) {
            int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        createListBuilder.add(new PerformanceSectionData(type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15773getPortfolioPerformanceSectionOverviewTitleJxLJQgU(), new MfSParam[0])));
                    } else if (i == 4) {
                        if (FeatureProviders.INSTANCE.isEnabled(new Feature.PastAndFutureReturns())) {
                            onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda46
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Unit _get_performanceSections_$lambda$5$lambda$4$lambda$3;
                                    _get_performanceSections_$lambda$5$lambda$4$lambda$3 = PortfolioDetailViewModel._get_performanceSections_$lambda$5$lambda$4$lambda$3(createListBuilder, type, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                                    return _get_performanceSections_$lambda$5$lambda$4$lambda$3;
                                }
                            });
                        }
                    } else {
                        if (i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (FeatureProviders.INSTANCE.isEnabled(new Feature.PortfolioDetailsAiReport())) {
                            createListBuilder.add(new PerformanceSectionData(type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15784x814a321(), new MfSParam[0])));
                        }
                    }
                } else if (FeatureProviders.INSTANCE.isEnabled(new Feature.TwVsMw())) {
                    onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda45
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit _get_performanceSections_$lambda$5$lambda$4$lambda$2;
                            _get_performanceSections_$lambda$5$lambda$4$lambda$2 = PortfolioDetailViewModel._get_performanceSections_$lambda$5$lambda$4$lambda$2(createListBuilder, type, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                            return _get_performanceSections_$lambda$5$lambda$4$lambda$2;
                        }
                    });
                }
            } else if (FeatureProviders.INSTANCE.isEnabled(new Feature.BenchmarkComparison())) {
                onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit _get_performanceSections_$lambda$5$lambda$4$lambda$1;
                        _get_performanceSections_$lambda$5$lambda$4$lambda$1 = PortfolioDetailViewModel._get_performanceSections_$lambda$5$lambda$4$lambda$1(createListBuilder, type, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                        return _get_performanceSections_$lambda$5$lambda$4$lambda$1;
                    }
                });
            }
        }
        return CollectionsKt.build(createListBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_performanceSections_$lambda$5$lambda$4$lambda$1(List list, PerformanceSectionData.Type type, PortfolioDefinition portfolio, AccountEntity account, List list2) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list2, "<unused var>");
        if (DomainmodelExtensionsKt.toProductEntity(account.getProduct()) != ProductEntity.IsaCash && (portfolio instanceof PortfolioEntity)) {
            Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(portfolio.getFirstInvestmentOn());
            Calendar calendar = Calendar.getInstance();
            calendar.set(6, 1);
            calendar.add(1, -1);
            Date time = calendar.getTime();
            if (parseServerDate != null && !parseServerDate.after(time) && !CollectionsKt.listOf((Object[]) new PortfolioTypeEntity[]{PortfolioTypeEntity.PIP, PortfolioTypeEntity.LIFE_INSURANCE}).contains(account.getProduct().getInvestmentType())) {
                PortfolioEntity portfolioEntity = (PortfolioEntity) portfolio;
                if (portfolioEntity.getRecommendation().getInvestmentAllocation() != InvestmentAllocationEntity.Fixed && !CollectionsKt.listOf((Object[]) new InvestmentStyleEntity[]{InvestmentStyleEntity.Cash, InvestmentStyleEntity.ESG}).contains(portfolioEntity.getRecommendation().getInvestmentStyle()) && portfolioEntity.getRecommendation().getRiskLevel() > 1) {
                    list.add(new PerformanceSectionData(type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15769getPortfolioPerformanceSectionBenchmarkComparisonTitleJxLJQgU(), new MfSParam[0])));
                }
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_performanceSections_$lambda$5$lambda$4$lambda$2(List list, PerformanceSectionData.Type type, PortfolioDefinition portfolio, AccountEntity account, List list2) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list2, "<unused var>");
        if (DomainmodelExtensionsKt.toProductEntity(account.getProduct()) == ProductEntity.IsaCash) {
            return Unit.INSTANCE;
        }
        String firstInvestmentOn = portfolio.getFirstInvestmentOn();
        if (firstInvestmentOn != null && firstInvestmentOn.length() != 0 && !CollectionsKt.listOf((Object[]) new PortfolioTypeEntity[]{PortfolioTypeEntity.PIP, PortfolioTypeEntity.LIFE_INSURANCE}).contains(account.getProduct().getInvestmentType())) {
            list.add(new PerformanceSectionData(type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15772getPortfolioPerformanceSectionContributionImpactTitleJxLJQgU(), new MfSParam[0])));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_performanceSections_$lambda$5$lambda$4$lambda$3(List list, PerformanceSectionData.Type type, PortfolioDefinition portfolio, AccountEntity account, List list2) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list2, "<unused var>");
        if (DomainmodelExtensionsKt.toProductEntity(account.getProduct()) == ProductEntity.IsaCash) {
            return Unit.INSTANCE;
        }
        if (MfTimeUtil.INSTANCE.getMonthsBetween(MfStringUtils.INSTANCE.parseServerDate(portfolio.getFirstInvestmentOn()), Calendar.getInstance().getTime()) >= 12 && !CollectionsKt.listOf((Object[]) new PortfolioTypeEntity[]{PortfolioTypeEntity.PIP, PortfolioTypeEntity.LIFE_INSURANCE}).contains(account.getProduct().getInvestmentType())) {
            list.add(new PerformanceSectionData(type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15783getPortfolioPerformanceSectionPastAndFutureReturnsTitleJxLJQgU(), new MfSParam[0])));
        }
        return Unit.INSTANCE;
    }

    private final boolean getInviteFriendPortfolioPerformanceBreakdown() {
        return ((Boolean) this.inviteFriendPortfolioPerformanceBreakdown.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean inviteFriendPortfolioPerformanceBreakdown_delegate$lambda$6() {
        return FeatureProviders.INSTANCE.isEnabled(new Feature.InviteFriendPortfolioPerformanceBreakdown());
    }

    public final LiveData<LiveDataResult<Unit>> getPortfolioRenameLiveData() {
        return this.portfolioRenameLiveData;
    }

    public final LiveData<LiveDataResult<Unit>> getPortfolioDeleteLiveData() {
        return this.portfolioDeleteLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioAssetAllocationLiveData() {
        return this.portfolioAssetAllocationLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioNotificationLiveData() {
        return this.portfolioNotificationLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioIsaAllowanceLiveData() {
        return this.portfolioIsaAllowanceLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioJisaAllowanceLiveData() {
        return this.portfolioJisaAllowanceLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioPromoBannerLiveData() {
        return this.portfolioPromoBannerLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioStatusLiveData() {
        return this.portfolioStatusLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioEsgScoreLiveData() {
        return this.portfolioEsgScoreLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<AbsPortfolioViewHolderModel> getMPortfolioChartLiveData() {
        return (MutableLiveData) this.mPortfolioChartLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mPortfolioChartLiveData_delegate$lambda$9(final PortfolioDetailViewModel portfolioDetailViewModel) {
        List<PerformanceSectionData> performanceSections = portfolioDetailViewModel.getPerformanceSections();
        PerformanceSectionData performanceSectionData = (PerformanceSectionData) CollectionsKt.first((List) portfolioDetailViewModel.getPerformanceSections());
        PerformanceOverviewData performanceOverviewData = new PerformanceOverviewData(new TimeFramesData(SUPPORTED_TIME_FRAMES, portfolioDetailViewModel.getDefaultTimeframe(), null, 0L, 0L, new PortfolioDetailViewModel$mPortfolioChartLiveData$2$1(portfolioDetailViewModel), 28, null), null, null, null, null, false, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null);
        PortfolioDetailViewModel$mPortfolioChartLiveData$2$2 portfolioDetailViewModel$mPortfolioChartLiveData$2$2 = new PortfolioDetailViewModel$mPortfolioChartLiveData$2$2(portfolioDetailViewModel);
        return new MutableLiveData(new PortfolioChartViewHolderModel(performanceSections, performanceSectionData, new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit mPortfolioChartLiveData_delegate$lambda$9$lambda$8;
                mPortfolioChartLiveData_delegate$lambda$9$lambda$8 = PortfolioDetailViewModel.mPortfolioChartLiveData_delegate$lambda$9$lambda$8(PortfolioDetailViewModel.this, (PerformanceSectionData) obj);
                return mPortfolioChartLiveData_delegate$lambda$9$lambda$8;
            }
        }, performanceOverviewData, null, null, null, CollectionsKt.emptyList(), portfolioDetailViewModel$mPortfolioChartLiveData$2$2, false, ViewHolderState.NOT_READY, 624, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mPortfolioChartLiveData_delegate$lambda$9$lambda$8(PortfolioDetailViewModel portfolioDetailViewModel, PerformanceSectionData performanceSection) {
        Intrinsics.checkNotNullParameter(performanceSection, "performanceSection");
        AbsPortfolioViewHolderModel value = portfolioDetailViewModel.getMPortfolioChartLiveData().getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
        portfolioDetailViewModel.trackers.trackEvent(new TrackableEvent.PortfolioDetailsPerformanceSectionSelected(performanceSection.getType().getKey()));
        portfolioDetailViewModel.getMPortfolioChartLiveData().setValue(PortfolioChartViewHolderModel.cloneWithParams$default((PortfolioChartViewHolderModel) value, performanceSection, null, null, null, null, null, false, WebSocketProtocol.PAYLOAD_SHORT, null));
        return Unit.INSTANCE;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioChartLiveData() {
        return this.portfolioChartLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioSippTransferLiveData() {
        return this.portfolioSippTransferLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getActivitiesLiveData() {
        return this.activitiesLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioHoldingsLiveData() {
        return this.portfolioHoldingsLiveData;
    }

    public final LiveData<LiveDataResult<PortfolioDefinition>> getPortfolioLiveData() {
        return this.portfolioLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioCashLiveData() {
        return this.portfolioCashLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPendingOrderLiveData() {
        return this.pendingOrderLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioXOCuratedCollectionsLiveData() {
        return this.portfolioXOCuratedCollectionsLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioKeyPillarsLiveData() {
        return this.portfolioKeyPillarsLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioRecurringOrdersLiveData() {
        return this.portfolioRecurringOrdersLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioRecurringPlanBannerLiveData() {
        return this.portfolioRecurringPlanBannerLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioThemesAddLiveData() {
        return this.portfolioThemesAddLiveData;
    }

    public final LiveData<AbsPortfolioViewHolderModel> getPortfolioCompositionLiveData() {
        return this.portfolioCompositionLiveData;
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void fetchPortfolio() {
        this.mPortfolioLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PortfolioDetailViewModel$fetchPortfolio$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkDisinvestmentRequests(String str, Continuation<? super Unit> continuation) {
        PortfolioDetailViewModel$checkDisinvestmentRequests$1 portfolioDetailViewModel$checkDisinvestmentRequests$1;
        int i;
        Either either;
        List emptyList;
        if (continuation instanceof PortfolioDetailViewModel$checkDisinvestmentRequests$1) {
            portfolioDetailViewModel$checkDisinvestmentRequests$1 = (PortfolioDetailViewModel$checkDisinvestmentRequests$1) continuation;
            if ((portfolioDetailViewModel$checkDisinvestmentRequests$1.label & Integer.MIN_VALUE) != 0) {
                portfolioDetailViewModel$checkDisinvestmentRequests$1.label -= Integer.MIN_VALUE;
                PortfolioDetailViewModel$checkDisinvestmentRequests$1 portfolioDetailViewModel$checkDisinvestmentRequests$12 = portfolioDetailViewModel$checkDisinvestmentRequests$1;
                Object obj = portfolioDetailViewModel$checkDisinvestmentRequests$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = portfolioDetailViewModel$checkDisinvestmentRequests$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    PortfolioDisinvestmentRequestEntity.Status status = PortfolioDisinvestmentRequestEntity.Status.Pending;
                    portfolioDetailViewModel$checkDisinvestmentRequests$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    portfolioDetailViewModel$checkDisinvestmentRequests$12.label = 1;
                    obj = PortfolioRepository.getDisinvestmentRequests$default(userDataSource, str, status, null, portfolioDetailViewModel$checkDisinvestmentRequests$12, 4, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    emptyList = (List) ((Either.Right) either).getValue();
                } else if (either instanceof Either.Left) {
                    emptyList = CollectionsKt.emptyList();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                this.mDisinvestmentRequests.clear();
                this.mDisinvestmentRequests.addAll(emptyList);
                return Unit.INSTANCE;
            }
        }
        portfolioDetailViewModel$checkDisinvestmentRequests$1 = new PortfolioDetailViewModel$checkDisinvestmentRequests$1(this, continuation);
        PortfolioDetailViewModel$checkDisinvestmentRequests$1 portfolioDetailViewModel$checkDisinvestmentRequests$122 = portfolioDetailViewModel$checkDisinvestmentRequests$1;
        Object obj2 = portfolioDetailViewModel$checkDisinvestmentRequests$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = portfolioDetailViewModel$checkDisinvestmentRequests$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
        this.mDisinvestmentRequests.clear();
        this.mDisinvestmentRequests.addAll(emptyList);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void reloadAll() {
        reloadPromoBanner();
        reloadNotifications();
        reloadChart();
        reloadAssetAllocation();
        reloadInvestmentFocus();
        reloadSuitabilityCard();
        reloadIsaAllowance();
        reloadJisaAllowance();
        reloadKeyPillars();
        reloadSippTransfers();
        reloadCash();
        reloadHoldings();
        reloadXOCuratedCollections();
        reloadRecurringPlanOrders();
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void reloadChart() {
        onPortfolio(new PortfolioDetailViewModel$reloadChart$1(this));
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void reloadNotifications() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit reloadNotifications$lambda$22;
                reloadNotifications$lambda$22 = PortfolioDetailViewModel.reloadNotifications$lambda$22(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return reloadNotifications$lambda$22;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadNotifications$lambda$22(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolioDefinition, AccountEntity accountEntity, List disinvestmentRequests) {
        Intrinsics.checkNotNullParameter(portfolioDefinition, "<unused var>");
        Intrinsics.checkNotNullParameter(accountEntity, "<unused var>");
        Intrinsics.checkNotNullParameter(disinvestmentRequests, "disinvestmentRequests");
        AbsPortfolioViewHolderModel value = portfolioDetailViewModel.mPortfolioNotificationLiveData.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioNotificationViewHolderModel");
        List<PortfolioNotificationViewHolderModel.Notification> notifications = ((PortfolioNotificationViewHolderModel) value).getNotifications();
        ArrayList arrayList = new ArrayList();
        for (Object obj : notifications) {
            if (!SetsKt.setOf((Object[]) new PortfolioNotificationViewHolderModel.Notification.Type[]{PortfolioNotificationViewHolderModel.Notification.Type.DirectDebit, PortfolioNotificationViewHolderModel.Notification.Type.Disinvestment}).contains(((PortfolioNotificationViewHolderModel.Notification) obj).getType())) {
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        PortfolioDisinvestmentRequestEntity portfolioDisinvestmentRequestEntity = (PortfolioDisinvestmentRequestEntity) CollectionsKt.firstOrNull(disinvestmentRequests);
        if (CollectionsKt.contains(SetsKt.setOf((Object[]) new PaymentEntity.Status[]{PaymentEntity.Status.Pending, PaymentEntity.Status.Clearing}), portfolioDetailViewModel.paymentStatus)) {
            MfS.Companion companion = MfS.INSTANCE;
            PaymentEntity.Status status = portfolioDetailViewModel.paymentStatus;
            PortfolioNotificationViewHolderModel.Notification notification = new PortfolioNotificationViewHolderModel.Notification(null, companion.m12700smithersCeaDx_A(status != null ? DomainmodelExtensionsKt.getNotificationLabel(status) : null, new MfSParam[0]), AlertStyle.Info.INSTANCE, PortfolioNotificationViewHolderModel.Notification.Type.DirectDebit, null, 17, null);
            String message = notification.getMessage();
            if (message == null || message.length() == 0) {
                notification = null;
            }
            if (notification != null) {
                mutableList.add(notification);
            }
        }
        if (portfolioDisinvestmentRequestEntity != null) {
            PortfolioNotificationViewHolderModel.Notification notification2 = new PortfolioNotificationViewHolderModel.Notification(null, getReadableAddress.getLabel(portfolioDisinvestmentRequestEntity), AlertStyle.Info.INSTANCE, PortfolioNotificationViewHolderModel.Notification.Type.Disinvestment, null, 17, null);
            String message2 = notification2.getMessage();
            if (message2 == null || message2.length() == 0) {
                notification2 = null;
            }
            if (notification2 != null) {
                mutableList.add(notification2);
            }
        }
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData = portfolioDetailViewModel.mPortfolioNotificationLiveData;
        ViewHolderState viewHolderState = mutableList.isEmpty() ? null : ViewHolderState.READY;
        if (viewHolderState == null) {
            viewHolderState = ViewHolderState.NOT_READY;
        }
        mutableLiveData.setValue(new PortfolioNotificationViewHolderModel(mutableList, viewHolderState));
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void reloadChart(PortfolioDefinition portfolio, AccountEntity account, List<? extends PortfolioDisinvestmentRequestEntity> disinvestmentRequests) {
        PerformanceType portfolioPerformanceType;
        TimeFrame defaultTimeframe;
        PerformanceOverviewData performanceOverviewData;
        TimeFramesData timeFramesData;
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(disinvestmentRequests, "disinvestmentRequests");
        AbsPortfolioViewHolderModel value = getMPortfolioChartLiveData().getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
        PortfolioChartViewHolderModel portfolioChartViewHolderModel = (PortfolioChartViewHolderModel) value;
        if (portfolioChartViewHolderModel.getState() != ViewHolderState.NOT_READY) {
            getMPortfolioChartLiveData().setValue(PortfolioChartViewHolderModel.cloneWithParams$default(portfolioChartViewHolderModel, null, null, null, null, null, ViewHolderState.LOADING, false, 95, null));
        }
        ProductEntity productEntity = DomainmodelExtensionsKt.toProductEntity(account.getProduct());
        Set<PerformanceType> supportedPerformanceTypes = DomainmodelExtensionsKt.getSupportedPerformanceTypes(productEntity);
        if (supportedPerformanceTypes.size() < 2) {
            portfolioPerformanceType = (PerformanceType) CollectionsKt.firstOrNull(supportedPerformanceTypes);
        } else {
            portfolioPerformanceType = this.preferencesManager.getPortfolioPerformanceType();
            if (portfolioPerformanceType == null) {
                portfolioPerformanceType = PreferencesManager.INSTANCE.getDEFAULT_PORTFOLIO_PERFORMANCE_TYPE();
            }
        }
        PerformanceType performanceType = portfolioPerformanceType;
        AbsPortfolioViewHolderModel value2 = getMPortfolioChartLiveData().getValue();
        PortfolioChartViewHolderModel portfolioChartViewHolderModel2 = value2 instanceof PortfolioChartViewHolderModel ? (PortfolioChartViewHolderModel) value2 : null;
        if (portfolioChartViewHolderModel2 == null || (performanceOverviewData = portfolioChartViewHolderModel2.getPerformanceOverviewData()) == null || (timeFramesData = performanceOverviewData.getTimeFramesData()) == null || (defaultTimeframe = timeFramesData.getSelectedTimeFrame()) == null) {
            defaultTimeframe = getDefaultTimeframe();
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PortfolioDetailViewModel$reloadChart$3(this, portfolio, supportedPerformanceTypes, defaultTimeframe, performanceType, productEntity, account, disinvestmentRequests, null), 3, null);
    }

    public final void showBottomSheetPerformanceType(PerformanceType performanceType) {
        Intrinsics.checkNotNullParameter(performanceType, "performanceType");
        this.trackers.trackEvent(new TrackableEvent.DashboardPerformanceToggleSelected());
        int i = WhenMappings.$EnumSwitchMapping$1[performanceType.ordinal()];
        if (i == 1) {
            MfViewModel.showBottomSheet$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17303getSwitchPerformanceKindConfirmationMoneyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17302getSwitchPerformanceKindConfirmationMoneyTextJxLJQgU(), new MfSParam[0]), 0, getReadableAddress.getIcon(performanceType), null, null, new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17304getSwitchPerformanceKindConfirmationTimeCtaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioDetailViewModel.showBottomSheetPerformanceType$lambda$26(PortfolioDetailViewModel.this, view);
                }
            }, ButtonSimple.Style.Primary.INSTANCE), new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13902getGenericCtaDismissJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioDetailViewModel.showBottomSheetPerformanceType$lambda$27(view);
                }
            }, ButtonSimple.Style.Link.INSTANCE), 52, null);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            MfViewModel.showBottomSheet$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17306getSwitchPerformanceKindConfirmationTimeTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17305getSwitchPerformanceKindConfirmationTimeTextJxLJQgU(), new MfSParam[0]), 0, getReadableAddress.getIcon(performanceType), BottomSheetContent.Style.Info, null, new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17301getSwitchPerformanceKindConfirmationMoneyCtaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioDetailViewModel.showBottomSheetPerformanceType$lambda$29(PortfolioDetailViewModel.this, view);
                }
            }, ButtonSimple.Style.Primary.INSTANCE), new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13902getGenericCtaDismissJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioDetailViewModel.showBottomSheetPerformanceType$lambda$30(view);
                }
            }, ButtonSimple.Style.Link.INSTANCE), 36, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBottomSheetPerformanceType$lambda$26(PortfolioDetailViewModel portfolioDetailViewModel, View view) {
        portfolioDetailViewModel.trackers.trackEvent(new TrackableEvent.DashboardPerformanceToggleTimeWeightedSelected());
        portfolioDetailViewModel.onChangePerformanceType(PerformanceType.TimeWeighted);
        MfViewModel.showBottomSheet$default(portfolioDetailViewModel, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17312getSwitchPerformanceKindSuccessTimeTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17311getSwitchPerformanceKindSuccessTimeTextJxLJQgU(), new MfSParam[0]), R.drawable.ic_tick_info, null, BottomSheetContent.Style.Result, null, new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17310getSwitchPerformanceKindSuccessTimeCtaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda40
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PortfolioDetailViewModel.showBottomSheetPerformanceType$lambda$26$lambda$25(view2);
            }
        }, ButtonSimple.Style.Primary.INSTANCE), null, 160, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBottomSheetPerformanceType$lambda$29(PortfolioDetailViewModel portfolioDetailViewModel, View view) {
        portfolioDetailViewModel.trackers.trackEvent(new TrackableEvent.DashboardPerformanceToggleMoneyWeightedSelected());
        portfolioDetailViewModel.onChangePerformanceType(PerformanceType.MoneyWeighted);
        MfViewModel.showBottomSheet$default(portfolioDetailViewModel, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17309getSwitchPerformanceKindSuccessMoneyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17308getSwitchPerformanceKindSuccessMoneyTextJxLJQgU(), new MfSParam[0]), R.drawable.ic_tick_info, null, BottomSheetContent.Style.Result, null, new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17307getSwitchPerformanceKindSuccessMoneyCtaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PortfolioDetailViewModel.showBottomSheetPerformanceType$lambda$29$lambda$28(view2);
            }
        }, ButtonSimple.Style.Primary.INSTANCE), null, 160, null);
    }

    private final void onPortfolio(Function3<? super PortfolioDefinition, ? super AccountEntity, ? super List<? extends PortfolioDisinvestmentRequestEntity>, Unit> block) {
        Object[] objArr = {this.mPortfolio, this.mAccount};
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                return;
            }
        }
        List filterNotNull = ArraysKt.filterNotNull(objArr);
        Object obj = filterNotNull.get(0);
        Object obj2 = filterNotNull.get(1);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.moneyfarm.domain.entities.portfolio.PortfolioDefinition");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.moneyfarm.domain.entities.account.AccountEntity");
        block.invoke((PortfolioDefinition) obj, (AccountEntity) obj2, this.mDisinvestmentRequests);
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void reloadSuitabilityCard() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit reloadSuitabilityCard$lambda$32;
                reloadSuitabilityCard$lambda$32 = PortfolioDetailViewModel.reloadSuitabilityCard$lambda$32(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return reloadSuitabilityCard$lambda$32;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadSuitabilityCard$lambda$32(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolio, AccountEntity account, List list) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        ProductEntity productEntity = DomainmodelExtensionsKt.toProductEntity(account.getProduct());
        if (CollectionsKt.listOf((Object[]) new ProductEntity[]{ProductEntity.IsaCash, ProductEntity.PipDiscretionary}).contains(productEntity)) {
            return Unit.INSTANCE;
        }
        if (portfolio instanceof PortfolioEntity) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(portfolioDetailViewModel), null, null, new PortfolioDetailViewModel$reloadSuitabilityCard$1$1(portfolioDetailViewModel, portfolio, productEntity, null), 3, null);
        } else if (!(portfolio instanceof XoPortfolioEntity)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    private final PortfolioTaxAllowanceViewHolderModel getAllowanceModel(AccountEntity account, PortfolioTypeEntity type) {
        if (account.getProduct().getInvestmentType() != type) {
            return null;
        }
        int i = WhenMappings.$EnumSwitchMapping$2[type.ordinal()];
        AllowanceEntity allowanceEntity = (i == 1 || i == 2) ? this.mAllowance : null;
        if (allowanceEntity == null) {
            return null;
        }
        int taxYear = allowanceEntity.getTaxYear();
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(allowanceEntity.getRemainingAllowance().doubleValue()));
        BigDecimal bigDecimal2 = new BigDecimal(String.valueOf(allowanceEntity.getTaxYearAllowance().doubleValue()));
        String substring = String.valueOf(taxYear + 1).substring(2);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return new PortfolioTaxAllowanceViewHolderModel(type, taxYear + DomExceptionUtils.SEPARATOR + substring, bigDecimal, bigDecimal2, this.preferencesManager.getPrivateModeEnabled(), ViewHolderState.READY);
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void reloadIsaAllowance() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit reloadIsaAllowance$lambda$35;
                reloadIsaAllowance$lambda$35 = PortfolioDetailViewModel.reloadIsaAllowance$lambda$35(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return reloadIsaAllowance$lambda$35;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadIsaAllowance$lambda$35(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolioDefinition, AccountEntity account, List list) {
        Intrinsics.checkNotNullParameter(portfolioDefinition, "<unused var>");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        PortfolioTaxAllowanceViewHolderModel allowanceModel = portfolioDetailViewModel.getAllowanceModel(account, PortfolioTypeEntity.ISA);
        if (allowanceModel != null) {
            portfolioDetailViewModel.mPortfolioIsaAllowanceLiveData.setValue(allowanceModel);
        }
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void reloadJisaAllowance() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit reloadJisaAllowance$lambda$37;
                reloadJisaAllowance$lambda$37 = PortfolioDetailViewModel.reloadJisaAllowance$lambda$37(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return reloadJisaAllowance$lambda$37;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadJisaAllowance$lambda$37(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolioDefinition, AccountEntity account, List list) {
        Intrinsics.checkNotNullParameter(portfolioDefinition, "<unused var>");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        PortfolioTaxAllowanceViewHolderModel allowanceModel = portfolioDetailViewModel.getAllowanceModel(account, PortfolioTypeEntity.JISA);
        if (allowanceModel != null) {
            portfolioDetailViewModel.mPortfolioJisaAllowanceLiveData.setValue(allowanceModel);
        }
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void reloadAssetAllocation() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit reloadAssetAllocation$lambda$38;
                reloadAssetAllocation$lambda$38 = PortfolioDetailViewModel.reloadAssetAllocation$lambda$38(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return reloadAssetAllocation$lambda$38;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadAssetAllocation$lambda$38(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolio, AccountEntity account, List list) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        if (DomainmodelExtensionsKt.toProductEntity(account.getProduct()) == ProductEntity.IsaCash) {
            return Unit.INSTANCE;
        }
        if (portfolio instanceof PortfolioEntity) {
            if (portfolio.getPortfolioType() != PortfolioTypeEntity.LIFE_INSURANCE) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(portfolioDetailViewModel), null, null, new PortfolioDetailViewModel$reloadAssetAllocation$1$1(portfolioDetailViewModel, portfolio, account, null), 3, null);
            } else {
                portfolioDetailViewModel.loadLifeInsuranceAllocation(((PortfolioEntity) portfolio).getModelPortfolioId());
            }
        } else {
            if (!(portfolio instanceof XoPortfolioEntity)) {
                throw new NoWhenBranchMatchedException();
            }
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final Unit loadLifeInsuranceAllocation(String modelPortfolioId) {
        String m16039getPortfolioTypeDisplayLIFEINSURANCEMultiBranchJxLJQgU;
        LifeInsuranceLine fromModelPortfolioId = DomainmodelExtensionsKt.fromModelPortfolioId(LifeInsuranceLine.INSTANCE, modelPortfolioId);
        if (fromModelPortfolioId == null) {
            return null;
        }
        List<PortfolioComponentsBreakdownView.ItemUI> componentsBreakdown = ComponentsMapperKt.toComponentsBreakdown(fromModelPortfolioId);
        this.mPortfolioAssetAllocationLiveData.setValue(new PortfolioAssetAllocationViewHolderModel(ViewHolderState.NOT_READY, null, null, false, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null));
        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData = this.mPortfolioCompositionLiveData;
        ViewHolderState viewHolderState = componentsBreakdown.size() > 1 ? ViewHolderState.READY : null;
        if (viewHolderState == null) {
            viewHolderState = ViewHolderState.NOT_READY;
        }
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14961getPortfolioAssetAllocationTitleJxLJQgU(), new MfSParam[0]);
        MfS.Companion companion = MfS.INSTANCE;
        if (Intrinsics.areEqual(fromModelPortfolioId, LifeInsuranceLine.FirstBranch.INSTANCE)) {
            m16039getPortfolioTypeDisplayLIFEINSURANCEMultiBranchJxLJQgU = MfSSmithersKey.INSTANCE.m16038getPortfolioTypeDisplayLIFEINSURANCEFirstBranchJxLJQgU();
        } else {
            if (!(fromModelPortfolioId instanceof LifeInsuranceLine.MultiBranch)) {
                throw new NoWhenBranchMatchedException();
            }
            m16039getPortfolioTypeDisplayLIFEINSURANCEMultiBranchJxLJQgU = MfSSmithersKey.INSTANCE.m16039getPortfolioTypeDisplayLIFEINSURANCEMultiBranchJxLJQgU();
        }
        mutableLiveData.setValue(new PortfolioCompositionViewHolderModel(viewHolderState, m12700smithersCeaDx_A, companion.m12700smithersCeaDx_A(m16039getPortfolioTypeDisplayLIFEINSURANCEMultiBranchJxLJQgU, new MfSParam[0]), componentsBreakdown));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r2v34, types: [T, com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object reloadAssetAllocation(PortfolioDefinition portfolioDefinition, InvestmentAllocation investmentAllocation, InvestmentStyle investmentStyle, PortfolioTypeEntity portfolioTypeEntity, Continuation<? super Unit> continuation) {
        PortfolioDetailViewModel$reloadAssetAllocation$2 portfolioDetailViewModel$reloadAssetAllocation$2;
        int i;
        List<PortfolioComponentsBreakdownView.ItemUI> emptyList;
        final Ref.ObjectRef objectRef;
        InvestmentStyle investmentStyle2;
        PortfolioTypeEntity portfolioTypeEntity2;
        InvestmentAllocation investmentAllocation2;
        PortfolioDefinition.Account account;
        AccountProductEntity product;
        ProductEntity productEntity;
        List<PortfolioComponentsBreakdownView.ItemUI> list;
        List<PortfolioComponentsBreakdownView.ItemUI> list2;
        PortfolioTypeEntity portfolioTypeEntity3;
        PortfolioCompositionEntity mapFrom;
        List<PortfolioCompositionEntity.Asset> assets;
        String m12700smithersCeaDx_A;
        View.OnClickListener onClickListener;
        String str;
        View.OnClickListener onClickListener2;
        InvestmentStyleEntity mapFrom2;
        ViewHolderState viewHolderState;
        ViewHolderState viewHolderState2;
        Either either;
        PortfolioCompositionEntity mapFrom3;
        final PortfolioDefinition portfolioDefinition2 = portfolioDefinition;
        if (continuation instanceof PortfolioDetailViewModel$reloadAssetAllocation$2) {
            portfolioDetailViewModel$reloadAssetAllocation$2 = (PortfolioDetailViewModel$reloadAssetAllocation$2) continuation;
            if ((portfolioDetailViewModel$reloadAssetAllocation$2.label & Integer.MIN_VALUE) != 0) {
                portfolioDetailViewModel$reloadAssetAllocation$2.label -= Integer.MIN_VALUE;
                Object obj = portfolioDetailViewModel$reloadAssetAllocation$2.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = portfolioDetailViewModel$reloadAssetAllocation$2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ModelPortfolioEntity modelPortfolioEntity = this.mModelPortfolio;
                    if (modelPortfolioEntity == null || (emptyList = PortfolioComponentsBreakdownView.INSTANCE.uiModelFromComponentEntities(modelPortfolioEntity.getComponents())) == null) {
                        emptyList = CollectionsKt.emptyList();
                    }
                    objectRef = new Ref.ObjectRef();
                    PortfolioEntity portfolioEntity = portfolioDefinition2 instanceof PortfolioEntity ? (PortfolioEntity) portfolioDefinition2 : null;
                    if (portfolioEntity != null && (account = portfolioEntity.getAccount()) != null && (product = account.getProduct()) != null && (productEntity = DomainmodelExtensionsKt.toProductEntity(product)) != null) {
                        if (productEntity != ProductEntity.SIPPDiscretionaryV2 && productEntity != ProductEntity.SIPPDiscretionaryV2FAD) {
                            productEntity = null;
                        }
                        if (productEntity != null) {
                            GetModelPortfolioBreakdownUseCase getModelPortfolioBreakdownUseCase = this.getModelPortfolioBreakdownUseCase;
                            String modelPortfolioId = ((PortfolioEntity) portfolioDefinition2).getModelPortfolioId();
                            portfolioDetailViewModel$reloadAssetAllocation$2.L$0 = portfolioDefinition2;
                            portfolioDetailViewModel$reloadAssetAllocation$2.L$1 = investmentAllocation;
                            investmentStyle2 = investmentStyle;
                            portfolioDetailViewModel$reloadAssetAllocation$2.L$2 = investmentStyle2;
                            portfolioTypeEntity2 = portfolioTypeEntity;
                            portfolioDetailViewModel$reloadAssetAllocation$2.L$3 = portfolioTypeEntity2;
                            portfolioDetailViewModel$reloadAssetAllocation$2.L$4 = emptyList;
                            portfolioDetailViewModel$reloadAssetAllocation$2.L$5 = objectRef;
                            portfolioDetailViewModel$reloadAssetAllocation$2.L$6 = SpillingKt.nullOutSpilledVariable(productEntity);
                            portfolioDetailViewModel$reloadAssetAllocation$2.I$0 = 0;
                            portfolioDetailViewModel$reloadAssetAllocation$2.label = 1;
                            Object invoke = getModelPortfolioBreakdownUseCase.invoke(modelPortfolioId, portfolioDetailViewModel$reloadAssetAllocation$2);
                            if (invoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list = emptyList;
                            obj = invoke;
                            investmentAllocation2 = investmentAllocation;
                        }
                    }
                    investmentStyle2 = investmentStyle;
                    portfolioTypeEntity2 = portfolioTypeEntity;
                    investmentAllocation2 = investmentAllocation;
                    list2 = emptyList;
                    portfolioTypeEntity3 = portfolioTypeEntity2;
                    mapFrom = this.compositionMapper.mapFrom(portfolioDefinition2);
                    assets = mapFrom.getAssets();
                    if (!assets.isEmpty()) {
                        if (objectRef.element != 0) {
                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14960getPortfolioAssetAllocationMoreJxLJQgU(), new MfSParam[0]);
                            onClickListener = new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda9
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    PortfolioDetailViewModel.reloadAssetAllocation$lambda$46(Ref.ObjectRef.this, portfolioDefinition2, view);
                                }
                            };
                        } else {
                            List<PortfolioCompositionEntity.Asset> list3 = assets;
                            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                Iterator<T> it = list3.iterator();
                                while (it.hasNext()) {
                                    if (!((PortfolioCompositionEntity.Asset) it.next()).getInstruments().isEmpty()) {
                                        m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14960getPortfolioAssetAllocationMoreJxLJQgU(), new MfSParam[0]);
                                        onClickListener = new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda10
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                PortfolioDetailViewModel.reloadAssetAllocation$lambda$48(PortfolioDefinition.this, view);
                                            }
                                        };
                                    }
                                }
                            }
                            str = null;
                            onClickListener2 = null;
                            mapFrom2 = investmentStyle2 == null ? this.investmentStyleMapper.mapFrom(investmentStyle2) : null;
                            MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData = this.mPortfolioThemesAddLiveData;
                            viewHolderState = ViewHolderState.READY;
                            if (reloadAssetAllocation$portfolioSupportsThematic(portfolioTypeEntity3, mapFrom2) || list2.size() > 1) {
                                viewHolderState = null;
                            }
                            if (viewHolderState == null) {
                                viewHolderState = ViewHolderState.NOT_READY;
                            }
                            mutableLiveData.setValue(new PortfolioThemesAddViewHolderModel(viewHolderState, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit reloadAssetAllocation$lambda$51;
                                    reloadAssetAllocation$lambda$51 = PortfolioDetailViewModel.reloadAssetAllocation$lambda$51(PortfolioDetailViewModel.this);
                                    return reloadAssetAllocation$lambda$51;
                                }
                            }));
                            this.mPortfolioAssetAllocationLiveData.setValue(new PortfolioAssetAllocationViewHolderModel(ViewHolderState.READY, str, onClickListener2, this.preferencesManager.getPrivateModeEnabled(), mapFrom, mapFrom2, investmentAllocation2 == null ? this.investmentAllocationMapper.mapFrom(investmentAllocation2) : null));
                            MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData2 = this.mPortfolioCompositionLiveData;
                            viewHolderState2 = list2.size() > 1 ? ViewHolderState.READY : null;
                            if (viewHolderState2 == null) {
                                viewHolderState2 = ViewHolderState.NOT_READY;
                            }
                            mutableLiveData2.setValue(new PortfolioCompositionViewHolderModel(viewHolderState2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15552getPortfolioCustomisationTitleJxLJQgU(), new MfSParam[0]), null, list2, 4, null));
                        }
                        str = m12700smithersCeaDx_A;
                        onClickListener2 = onClickListener;
                        if (investmentStyle2 == null) {
                        }
                        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData3 = this.mPortfolioThemesAddLiveData;
                        viewHolderState = ViewHolderState.READY;
                        if (reloadAssetAllocation$portfolioSupportsThematic(portfolioTypeEntity3, mapFrom2)) {
                        }
                        viewHolderState = null;
                        if (viewHolderState == null) {
                        }
                        mutableLiveData3.setValue(new PortfolioThemesAddViewHolderModel(viewHolderState, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit reloadAssetAllocation$lambda$51;
                                reloadAssetAllocation$lambda$51 = PortfolioDetailViewModel.reloadAssetAllocation$lambda$51(PortfolioDetailViewModel.this);
                                return reloadAssetAllocation$lambda$51;
                            }
                        }));
                        this.mPortfolioAssetAllocationLiveData.setValue(new PortfolioAssetAllocationViewHolderModel(ViewHolderState.READY, str, onClickListener2, this.preferencesManager.getPrivateModeEnabled(), mapFrom, mapFrom2, investmentAllocation2 == null ? this.investmentAllocationMapper.mapFrom(investmentAllocation2) : null));
                        MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData22 = this.mPortfolioCompositionLiveData;
                        if (list2.size() > 1) {
                        }
                        if (viewHolderState2 == null) {
                        }
                        mutableLiveData22.setValue(new PortfolioCompositionViewHolderModel(viewHolderState2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15552getPortfolioCustomisationTitleJxLJQgU(), new MfSParam[0]), null, list2, 4, null));
                    } else {
                        this.mPortfolioThemesAddLiveData.setValue(new PortfolioThemesAddViewHolderModel(ViewHolderState.NOT_READY, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        }));
                        this.mPortfolioAssetAllocationLiveData.setValue(new PortfolioAssetAllocationViewHolderModel(ViewHolderState.NOT_READY, null, null, false, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null));
                        this.mPortfolioCompositionLiveData.setValue(new PortfolioCompositionViewHolderModel(ViewHolderState.NOT_READY, null, null, null, 14, null));
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = portfolioDetailViewModel$reloadAssetAllocation$2.I$0;
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) portfolioDetailViewModel$reloadAssetAllocation$2.L$5;
                list = (List) portfolioDetailViewModel$reloadAssetAllocation$2.L$4;
                PortfolioTypeEntity portfolioTypeEntity4 = (PortfolioTypeEntity) portfolioDetailViewModel$reloadAssetAllocation$2.L$3;
                InvestmentStyle investmentStyle3 = (InvestmentStyle) portfolioDetailViewModel$reloadAssetAllocation$2.L$2;
                investmentAllocation2 = (InvestmentAllocation) portfolioDetailViewModel$reloadAssetAllocation$2.L$1;
                PortfolioDefinition portfolioDefinition3 = (PortfolioDefinition) portfolioDetailViewModel$reloadAssetAllocation$2.L$0;
                ResultKt.throwOnFailure(obj);
                portfolioTypeEntity2 = portfolioTypeEntity4;
                investmentStyle2 = investmentStyle3;
                objectRef = objectRef2;
                portfolioDefinition2 = portfolioDefinition3;
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    ?? r2 = (ModelPortfolioBreakdownEntity) ((Either.Right) either).getValue();
                    objectRef.element = r2;
                    mapFrom3 = new ModelPortfolioBreakdownMapper().mapFrom((ModelPortfolioBreakdownEntity) r2);
                } else if (either instanceof Either.Left) {
                    mapFrom3 = this.compositionMapper.mapFrom(portfolioDefinition2);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                if (mapFrom3 != null) {
                    emptyList = list;
                    list2 = emptyList;
                    portfolioTypeEntity3 = portfolioTypeEntity2;
                    mapFrom = this.compositionMapper.mapFrom(portfolioDefinition2);
                    assets = mapFrom.getAssets();
                    if (!assets.isEmpty()) {
                    }
                    return Unit.INSTANCE;
                }
                PortfolioTypeEntity portfolioTypeEntity5 = portfolioTypeEntity2;
                mapFrom = mapFrom3;
                portfolioTypeEntity3 = portfolioTypeEntity5;
                list2 = list;
                assets = mapFrom.getAssets();
                if (!assets.isEmpty()) {
                }
                return Unit.INSTANCE;
            }
        }
        portfolioDetailViewModel$reloadAssetAllocation$2 = new PortfolioDetailViewModel$reloadAssetAllocation$2(this, continuation);
        Object obj2 = portfolioDetailViewModel$reloadAssetAllocation$2.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = portfolioDetailViewModel$reloadAssetAllocation$2.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
        if (mapFrom3 != null) {
        }
    }

    private static final boolean reloadAssetAllocation$portfolioSupportsThematic(PortfolioTypeEntity portfolioTypeEntity, InvestmentStyleEntity investmentStyleEntity) {
        return FeatureProviders.INSTANCE.isEnabled(new Feature.ThematicInvesting()) && CollectionsKt.contains(THEMES_SUPPORTED_PORTFOLIO_TYPES, portfolioTypeEntity) && investmentStyleEntity != null && investmentStyleEntity != InvestmentStyleEntity.Cash;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void reloadAssetAllocation$lambda$46(Ref.ObjectRef objectRef, PortfolioDefinition portfolioDefinition, View view) {
        ModelPortfolioBreakdownActivity.INSTANCE.launch(view.getContext(), (ModelPortfolioBreakdownEntity) objectRef.element, portfolioDefinition.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reloadAssetAllocation$lambda$48(PortfolioDefinition portfolioDefinition, View view) {
        PortfolioAssetAllocationActivity.Companion companion = PortfolioAssetAllocationActivity.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.launch(context, portfolioDefinition.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadAssetAllocation$lambda$51(PortfolioDetailViewModel portfolioDetailViewModel) {
        portfolioDetailViewModel.trackers.trackEvent(new TrackableEvent.PortfolioDetailsToThematicFlow());
        portfolioDetailViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToThematicFlow(null, portfolioDetailViewModel.portfolioId, 1, null));
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void reloadAssetAllocation(String portfolioUUID, InvestmentAllocation investmentAllocation, InvestmentStyle investmentStyle, PortfolioTypeEntity portfolioType) {
        Intrinsics.checkNotNullParameter(portfolioUUID, "portfolioUUID");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PortfolioDetailViewModel$reloadAssetAllocation$11(this, portfolioUUID, investmentAllocation, investmentStyle, portfolioType, null), 3, null);
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void reloadInvestmentFocus() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit reloadInvestmentFocus$lambda$73;
                reloadInvestmentFocus$lambda$73 = PortfolioDetailViewModel.reloadInvestmentFocus$lambda$73(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return reloadInvestmentFocus$lambda$73;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadInvestmentFocus$lambda$73(final PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolio, AccountEntity account, List list) {
        StatusData.Link link;
        StatusData.Item statusDataItem;
        PortfolioEsgScoreViewHolderModel portfolioEsgScoreViewHolderModel;
        StatusData.Item statusDataItem2;
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        ProductEntity productEntity = DomainmodelExtensionsKt.toProductEntity(account.getProduct());
        if (productEntity == ProductEntity.IsaCash) {
            return Unit.INSTANCE;
        }
        if (portfolio instanceof PortfolioEntity) {
            ArrayList arrayList = new ArrayList();
            if (WhenMappings.$EnumSwitchMapping$2[account.getProduct().getInvestmentType().ordinal()] == 3) {
                PortfolioEntity portfolioEntity = (PortfolioEntity) portfolio;
                String pipStatusDataLabel = portfolioDetailViewModel.getPipStatusDataLabel(portfolioEntity.getRecommendation());
                if (pipStatusDataLabel != null && (statusDataItem2 = portfolioDetailViewModel.toStatusDataItem(productEntity, portfolioEntity.getRecommendation().getRiskLevel(), portfolioEntity.getMaxPortfolioLevels().intValue(), pipStatusDataLabel)) != null) {
                    arrayList.add(statusDataItem2);
                }
                StatusData.Item statusDataItem3 = portfolioDetailViewModel.toStatusDataItem(InvestmentStyleEntity.ESG);
                if (statusDataItem3 != null) {
                    arrayList.add(statusDataItem3);
                }
                StatusData.Item statusDataItem4 = portfolioDetailViewModel.toStatusDataItem(InvestmentAllocationEntity.Managed);
                if (statusDataItem4 != null) {
                    arrayList.add(statusDataItem4);
                }
                link = null;
            } else {
                PortfolioEntity portfolioEntity2 = (PortfolioEntity) portfolio;
                InvestmentStyleEntity investmentStyle = portfolioEntity2.getRecommendation().getInvestmentStyle();
                if (WhenMappings.$EnumSwitchMapping$3[investmentStyle.ordinal()] == 1) {
                    ModelPortfolioEntity modelPortfolioEntity = portfolioDetailViewModel.mModelPortfolio;
                    if (modelPortfolioEntity == null || (statusDataItem = portfolioDetailViewModel.toStatusDataItem(productEntity, portfolioEntity2.getRecommendation().getRiskLevel(), portfolioEntity2.getMaxPortfolioLevels().intValue(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15811getPortfolioProductCashYieldJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(modelPortfolioEntity.getExpectedAnnualReturn().doubleValue()), false, 2, null))))) == null) {
                        link = null;
                    } else {
                        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15566getPortfolioDetailsDetailInvestmentStyleCashTitleJxLJQgU(), new MfSParam[0]);
                        StringBuilder sb = new StringBuilder();
                        sb.append(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15565getPortfolioDetailsDetailInvestmentStyleCashSubtitleJxLJQgU(), new MfSParam[0]));
                        sb.append("\n### ");
                        link = null;
                        sb.append(MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(modelPortfolioEntity.getExpectedAnnualReturn().doubleValue()), false, 2, null));
                        sb.append("\n\n");
                        sb.append(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15563xec5c622e(), new MfSParam[0]));
                        Unit unit = Unit.INSTANCE;
                        StatusData.Item copy$default = StatusData.Item.copy$default(statusDataItem, null, null, new StatusData.Item.InfoClassic(m12700smithersCeaDx_A, sb.toString()), 3, null);
                        if (copy$default != null) {
                            arrayList.add(copy$default);
                        }
                    }
                    StatusData.Item statusDataItem5 = portfolioDetailViewModel.toStatusDataItem(InvestmentStyleEntity.Cash);
                    if (statusDataItem5 != null) {
                        arrayList.add(statusDataItem5);
                    }
                } else {
                    link = null;
                    StatusData.Item statusDataItem$default = toStatusDataItem$default(portfolioDetailViewModel, productEntity, portfolioEntity2.getRecommendation().getRiskLevel(), portfolioEntity2.getMaxPortfolioLevels().intValue(), null, 4, null);
                    if (statusDataItem$default != null) {
                        arrayList.add(statusDataItem$default);
                    }
                    StatusData.Item statusDataItem6 = portfolioDetailViewModel.toStatusDataItem(investmentStyle);
                    if (statusDataItem6 != null) {
                        arrayList.add(statusDataItem6);
                    }
                    StatusData.Item statusDataItem7 = portfolioDetailViewModel.toStatusDataItem(portfolioEntity2.getRecommendation().getInvestmentAllocation());
                    if (statusDataItem7 != null) {
                        arrayList.add(statusDataItem7);
                    }
                    if (productEntity == ProductEntity.SIPPDiscretionaryV2FAD) {
                        arrayList.add(new StatusData.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15812getPortfolioProductCrystallisedJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15813getPortfolioProductCrystallisedLabelJxLJQgU(), new MfSParam[0]), new StatusData.Item.InfoCompose(new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda22
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit reloadInvestmentFocus$lambda$73$lambda$68;
                                reloadInvestmentFocus$lambda$73$lambda$68 = PortfolioDetailViewModel.reloadInvestmentFocus$lambda$73$lambda$68(PortfolioDetailViewModel.this);
                                return reloadInvestmentFocus$lambda$73$lambda$68;
                            }
                        })));
                    }
                }
            }
            MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData = portfolioDetailViewModel.mPortfolioStatusLiveData;
            AbsPortfolioViewHolderModel value = mutableLiveData.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioStatusViewHolderModel");
            PortfolioStatusViewHolderModel portfolioStatusViewHolderModel = (PortfolioStatusViewHolderModel) value;
            mutableLiveData.setValue(new PortfolioStatusViewHolderModel(ViewHolderState.READY, portfolioStatusViewHolderModel.getData().copy(arrayList, account.isEditable() ? new StatusData.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15831getPortfolioProductCtaReviewRecommendationJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("filter-vertical"), PortfolioDetailAction.NavigateToRecommendationReview.INSTANCE) : link, portfolioStatusViewHolderModel.getData().getSuitabilityAlert()), portfolioStatusViewHolderModel.getShowInfoBottomSheet()));
            MutableLiveData<AbsPortfolioViewHolderModel> mutableLiveData2 = portfolioDetailViewModel.mPortfolioEsgScoreLiveData;
            PortfolioEntity portfolioEntity3 = (PortfolioEntity) portfolio;
            if (WhenMappings.$EnumSwitchMapping$3[portfolioEntity3.getRecommendation().getInvestmentStyle().ordinal()] == 2) {
                AbsPortfolioViewHolderModel value2 = portfolioDetailViewModel.mPortfolioEsgScoreLiveData.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioEsgScoreViewHolderModel");
                PortfolioEsgScoreViewHolderModel portfolioEsgScoreViewHolderModel2 = (PortfolioEsgScoreViewHolderModel) value2;
                portfolioEsgScoreViewHolderModel = new PortfolioEsgScoreViewHolderModel(ViewHolderState.READY, EsgScoreData.copy$default(portfolioEsgScoreViewHolderModel2.getData(), null, null, MfS.INSTANCE.smithers("portfolio.esg.rating.score.P" + portfolioEntity3.getRecommendation().getRiskLevel(), new MfSParam[0]), null, null, null, 59, null), portfolioEsgScoreViewHolderModel2.getShowInfoBottomSheet());
            } else {
                portfolioEsgScoreViewHolderModel = new PortfolioEsgScoreViewHolderModel(ViewHolderState.NOT_READY, null, new PortfolioDetailViewModel$reloadInvestmentFocus$1$13(portfolioDetailViewModel), 2, null);
            }
            mutableLiveData2.setValue(portfolioEsgScoreViewHolderModel);
        } else if (!(portfolio instanceof XoPortfolioEntity)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadInvestmentFocus$lambda$73$lambda$68(final PortfolioDetailViewModel portfolioDetailViewModel) {
        portfolioDetailViewModel.showComposeBottomSheet(new ComposeBottomSheetCollector.UIContent(BottomSheetStyle.Modal, ComposableLambdaKt.composableLambdaInstance(-623904397, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit reloadInvestmentFocus$lambda$73$lambda$68$lambda$67;
                reloadInvestmentFocus$lambda$73$lambda$68$lambda$67 = PortfolioDetailViewModel.reloadInvestmentFocus$lambda$73$lambda$68$lambda$67(PortfolioDetailViewModel.this, (Composer) obj, ((Integer) obj2).intValue());
                return reloadInvestmentFocus$lambda$73$lambda$68$lambda$67;
            }
        })));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadInvestmentFocus$lambda$73$lambda$68$lambda$67(PortfolioDetailViewModel portfolioDetailViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1411@76831L24,1411@76779L77:PortfolioDetailViewModel.kt#6p8zil");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-623904397, i, -1, "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel.reloadInvestmentFocus.<anonymous>.<anonymous>.<anonymous> (PortfolioDetailViewModel.kt:1411)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1723299467, "CC(remember):PortfolioDetailViewModel.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(portfolioDetailViewModel);
            PortfolioDetailViewModel$reloadInvestmentFocus$1$9$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new PortfolioDetailViewModel$reloadInvestmentFocus$1$9$1$1$1(portfolioDetailViewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SippFADInfoContentKt.SippFADInfoContent(null, false, (Function0) ((KFunction) rememberedValue), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void registerActivitiesLiveData(LiveData<LiveDataResult<List<Entry>>> activitiesLiveData) {
        Intrinsics.checkNotNullParameter(activitiesLiveData, "activitiesLiveData");
        this.mActivitiesMediatorLiveData.removeSource(activitiesLiveData);
        this.mActivitiesMediatorLiveData.addSource(activitiesLiveData, new PortfolioDetailViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit registerActivitiesLiveData$lambda$75;
                registerActivitiesLiveData$lambda$75 = PortfolioDetailViewModel.registerActivitiesLiveData$lambda$75(PortfolioDetailViewModel.this, (LiveDataResult) obj);
                return registerActivitiesLiveData$lambda$75;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerActivitiesLiveData$lambda$75(final PortfolioDetailViewModel portfolioDetailViewModel, LiveDataResult liveDataResult) {
        if (liveDataResult instanceof LiveDataResult.Success) {
            Iterable iterable = (Iterable) ((LiveDataResult.Success) liveDataResult).getData();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (obj instanceof Entry.EntriesGroup) {
                    arrayList.add(obj);
                }
            }
            List take = CollectionsKt.take(arrayList, 5);
            if (!take.isEmpty()) {
                portfolioDetailViewModel.mActivitiesMediatorLiveData.setValue(new PortfolioActivitiesViewHolderModel(take, portfolioDetailViewModel.preferencesManager.getPrivateModeEnabled(), ViewHolderState.READY, new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda29
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PortfolioDetailViewModel.registerActivitiesLiveData$lambda$75$lambda$74(PortfolioDetailViewModel.this, view);
                    }
                }));
            }
        } else if ((liveDataResult instanceof LiveDataResult.ErrorException) || (liveDataResult instanceof LiveDataResult.Failure)) {
            portfolioDetailViewModel.mActivitiesMediatorLiveData.setValue(new PortfolioActivitiesViewHolderModel(null, false, ViewHolderState.ERROR, null, 11, null));
        } else if (!(liveDataResult instanceof LiveDataResult.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerActivitiesLiveData$lambda$75$lambda$74(PortfolioDetailViewModel portfolioDetailViewModel, View view) {
        portfolioDetailViewModel.trackers.trackEvent(new TrackableEvent.ActivityShowAll());
        ActivitiesActivity.INSTANCE.launch(view.getContext(), portfolioDetailViewModel.portfolioId);
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void onChartTimeFrameChange(TimeFrame timeFrame) {
        Intrinsics.checkNotNullParameter(timeFrame, "timeFrame");
        MutableLiveData<AbsPortfolioViewHolderModel> mPortfolioChartLiveData = getMPortfolioChartLiveData();
        AbsPortfolioViewHolderModel value = getMPortfolioChartLiveData().getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
        mPortfolioChartLiveData.setValue(PortfolioChartViewHolderModel.cloneWithParams$default((PortfolioChartViewHolderModel) value, null, timeFrame, null, null, null, null, false, 125, null));
        reloadChart();
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void renamePortfolio(String newName) {
        Intrinsics.checkNotNullParameter(newName, "newName");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PortfolioDetailViewModel$renamePortfolio$1(this, newName, null), 3, null);
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void deletePortfolio() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit deletePortfolio$lambda$76;
                deletePortfolio$lambda$76 = PortfolioDetailViewModel.deletePortfolio$lambda$76(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return deletePortfolio$lambda$76;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deletePortfolio$lambda$76(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolioDefinition, AccountEntity account, List list) {
        Intrinsics.checkNotNullParameter(portfolioDefinition, "<unused var>");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(portfolioDetailViewModel), null, null, new PortfolioDetailViewModel$deletePortfolio$1$1(portfolioDetailViewModel, account, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioXODetailDelegate
    public void reloadHoldings() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit reloadHoldings$lambda$77;
                reloadHoldings$lambda$77 = PortfolioDetailViewModel.reloadHoldings$lambda$77(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return reloadHoldings$lambda$77;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadHoldings$lambda$77(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolio, AccountEntity accountEntity, List list) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(accountEntity, "<unused var>");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        if (portfolio instanceof XoPortfolioEntity) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(portfolioDetailViewModel), null, null, new PortfolioDetailViewModel$reloadHoldings$1$1(portfolioDetailViewModel, portfolio, null), 3, null);
        } else if (!(portfolio instanceof PortfolioEntity)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PortfolioHoldingsViewHolderModel.HoldingContainer mapHoldingsToHoldingContainer(PortfolioDefinition portfolio, final List<PortfolioDefinition.Holding> portfolioHoldings, List<PortfolioDefinition.Holding> instrumentPortfolioHoldings, final Function1<? super String, Unit> onClick) {
        boolean z;
        String m17584getUndefinedJxLJQgU;
        List<PortfolioDefinition.Holding> list = portfolioHoldings;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (PortfolioDefinition.Holding holding : list) {
                if (!Intrinsics.areEqual(holding.getCurrency(), holding.getInstrument().getCurrency())) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (portfolioHoldings.isEmpty()) {
            int i = WhenMappings.$EnumSwitchMapping$4[portfolio.getInvestmentStrategy().ordinal()];
            if (i == 1 || i == 2) {
                m17584getUndefinedJxLJQgU = MfSSmithersKey.INSTANCE.m17584getUndefinedJxLJQgU();
            } else if (i == 3) {
                m17584getUndefinedJxLJQgU = MfSSmithersKey.INSTANCE.m15643getPortfolioHoldingsPlaceholderLinkDiscoverProductsJxLJQgU();
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                m17584getUndefinedJxLJQgU = MfSSmithersKey.INSTANCE.m15644getPortfolioHoldingsPlaceholderLinkDiscoverStocksJxLJQgU();
            }
            return new PortfolioHoldingsViewHolderModel.HoldingContainer.Placeholder(null, isNotAttached.m4toTextrcJrKQc(m17584getUndefinedJxLJQgU, new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit mapHoldingsToHoldingContainer$lambda$79;
                    mapHoldingsToHoldingContainer$lambda$79 = PortfolioDetailViewModel.mapHoldingsToHoldingContainer$lambda$79(PortfolioDetailViewModel.this);
                    return mapHoldingsToHoldingContainer$lambda$79;
                }
            }, 1, null);
        }
        if (z) {
            List<String> currencySegments = getCurrencySegments();
            List<PortfolioDefinition.Holding> sortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$mapHoldingsToHoldingContainer$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Double.valueOf(((PortfolioDefinition.Holding) t2).getMarketValue().doubleValue()), Double.valueOf(((PortfolioDefinition.Holding) t).getMarketValue().doubleValue()));
                }
            });
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith, 10));
            for (final PortfolioDefinition.Holding holding2 : sortedWith) {
                arrayList.add(PortfolioHoldingsViewHolderKt.toPortfolioListItem(holding2, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit mapHoldingsToHoldingContainer$lambda$82$lambda$81;
                        mapHoldingsToHoldingContainer$lambda$82$lambda$81 = PortfolioDetailViewModel.mapHoldingsToHoldingContainer$lambda$82$lambda$81(Function1.this, holding2);
                        return mapHoldingsToHoldingContainer$lambda$82$lambda$81;
                    }
                }));
            }
            ArrayList arrayList2 = arrayList;
            List<PortfolioDefinition.Holding> sortedWith2 = CollectionsKt.sortedWith(instrumentPortfolioHoldings, new Comparator() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$mapHoldingsToHoldingContainer$$inlined$sortedByDescending$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Double d;
                    T t3;
                    T t4;
                    Number marketValue;
                    Number marketValue2;
                    PortfolioDefinition.Holding holding3 = (PortfolioDefinition.Holding) t2;
                    Iterator<T> it = portfolioHoldings.iterator();
                    while (true) {
                        d = null;
                        if (!it.hasNext()) {
                            t3 = (T) null;
                            break;
                        }
                        t3 = it.next();
                        if (Intrinsics.areEqual(((PortfolioDefinition.Holding) t3).getInstrument().getId(), holding3.getInstrument().getId())) {
                            break;
                        }
                    }
                    PortfolioDefinition.Holding holding4 = t3;
                    Double valueOf = (holding4 == null || (marketValue2 = holding4.getMarketValue()) == null) ? null : Double.valueOf(marketValue2.doubleValue());
                    PortfolioDefinition.Holding holding5 = (PortfolioDefinition.Holding) t;
                    Iterator<T> it2 = portfolioHoldings.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            t4 = (T) null;
                            break;
                        }
                        t4 = it2.next();
                        if (Intrinsics.areEqual(((PortfolioDefinition.Holding) t4).getInstrument().getId(), holding5.getInstrument().getId())) {
                            break;
                        }
                    }
                    PortfolioDefinition.Holding holding6 = t4;
                    if (holding6 != null && (marketValue = holding6.getMarketValue()) != null) {
                        d = Double.valueOf(marketValue.doubleValue());
                    }
                    return ComparisonsKt.compareValues(valueOf, d);
                }
            });
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith2, 10));
            for (final PortfolioDefinition.Holding holding3 : sortedWith2) {
                arrayList3.add(PortfolioHoldingsViewHolderKt.toPortfolioListItem(holding3, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit mapHoldingsToHoldingContainer$lambda$86$lambda$85;
                        mapHoldingsToHoldingContainer$lambda$86$lambda$85 = PortfolioDetailViewModel.mapHoldingsToHoldingContainer$lambda$86$lambda$85(Function1.this, holding3);
                        return mapHoldingsToHoldingContainer$lambda$86$lambda$85;
                    }
                }));
            }
            return new PortfolioHoldingsViewHolderModel.HoldingContainer.MultiCurrency(arrayList2, arrayList3, currencySegments);
        }
        List<PortfolioDefinition.Holding> sortedWith3 = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$mapHoldingsToHoldingContainer$$inlined$sortedByDescending$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((PortfolioDefinition.Holding) t2).getMarketValue().doubleValue()), Double.valueOf(((PortfolioDefinition.Holding) t).getMarketValue().doubleValue()));
            }
        });
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith3, 10));
        for (final PortfolioDefinition.Holding holding4 : sortedWith3) {
            arrayList4.add(PortfolioHoldingsViewHolderKt.toPortfolioListItem(holding4, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit mapHoldingsToHoldingContainer$lambda$89$lambda$88;
                    mapHoldingsToHoldingContainer$lambda$89$lambda$88 = PortfolioDetailViewModel.mapHoldingsToHoldingContainer$lambda$89$lambda$88(Function1.this, holding4);
                    return mapHoldingsToHoldingContainer$lambda$89$lambda$88;
                }
            }));
        }
        return new PortfolioHoldingsViewHolderModel.HoldingContainer.SingleCurrency(arrayList4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapHoldingsToHoldingContainer$lambda$79(PortfolioDetailViewModel portfolioDetailViewModel) {
        portfolioDetailViewModel.navigateToDiscover();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapHoldingsToHoldingContainer$lambda$82$lambda$81(Function1 function1, PortfolioDefinition.Holding holding) {
        function1.invoke(holding.getInstrument().getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapHoldingsToHoldingContainer$lambda$86$lambda$85(Function1 function1, PortfolioDefinition.Holding holding) {
        function1.invoke(holding.getInstrument().getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapHoldingsToHoldingContainer$lambda$89$lambda$88(Function1 function1, PortfolioDefinition.Holding holding) {
        function1.invoke(holding.getInstrument().getId());
        return Unit.INSTANCE;
    }

    private final List<String> getCurrencySegments() {
        String symbol = Currency.getInstance(I18n.INSTANCE.getPlatformData().getLocale()).getSymbol();
        Intrinsics.checkNotNullExpressionValue(symbol, "getSymbol(...)");
        return CollectionsKt.listOf((Object[]) new String[]{symbol, this.dataManager.getPlatform() == Platform.IT ? "£ $ ¥" : "€ $ ¥"});
    }

    public final void onChangePerformanceType(PerformanceType performanceType) {
        Intrinsics.checkNotNullParameter(performanceType, "performanceType");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PortfolioDetailViewModel$onChangePerformanceType$1(this, performanceType, null), 3, null);
    }

    public final void navigateToDiscover() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit navigateToDiscover$lambda$90;
                navigateToDiscover$lambda$90 = PortfolioDetailViewModel.navigateToDiscover$lambda$90(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return navigateToDiscover$lambda$90;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToDiscover$lambda$90(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolioDefinition, AccountEntity account, List list) {
        Intrinsics.checkNotNullParameter(portfolioDefinition, "<unused var>");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        portfolioDetailViewModel.trackers.trackEvent(new TrackableEvent.ShareInvestingSelectDiscoverInstruments());
        portfolioDetailViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToDiscoverXOPortfolio(account.getProduct().getId(), portfolioDetailViewModel.portfolioId, null, 4, null));
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioXODetailDelegate
    public void registerPendingOrderLiveData(final View.OnClickListener ordersHistoryClickListener) {
        this.mPendingOrdersMediatorLiveData.removeSource(this.mPendingOrderListLiveData);
        this.mPendingOrdersMediatorLiveData.addSource(this.mPendingOrderListLiveData, new PortfolioDetailViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit registerPendingOrderLiveData$lambda$91;
                registerPendingOrderLiveData$lambda$91 = PortfolioDetailViewModel.registerPendingOrderLiveData$lambda$91(PortfolioDetailViewModel.this, ordersHistoryClickListener, (LiveDataResult) obj);
                return registerPendingOrderLiveData$lambda$91;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerPendingOrderLiveData$lambda$91(PortfolioDetailViewModel portfolioDetailViewModel, View.OnClickListener onClickListener, LiveDataResult liveDataResult) {
        if (liveDataResult instanceof LiveDataResult.Success) {
            portfolioDetailViewModel.mPendingOrdersMediatorLiveData.setValue(new PortfolioPendingOrdersViewHolderModel((List) ((LiveDataResult.Success) liveDataResult).getData(), portfolioDetailViewModel.dataManager.getPlatform(), portfolioDetailViewModel.preferencesManager.getPrivateModeEnabled(), onClickListener, ViewHolderState.READY));
        } else if ((liveDataResult instanceof LiveDataResult.ErrorException) || (liveDataResult instanceof LiveDataResult.Failure)) {
            portfolioDetailViewModel.mPendingOrdersMediatorLiveData.setValue(new PortfolioPendingOrdersViewHolderModel(null, portfolioDetailViewModel.dataManager.getPlatform(), false, null, ViewHolderState.ERROR, 13, null));
        } else if (!(liveDataResult instanceof LiveDataResult.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public final void getPendingOrderByPortfolioId(String portfolioId) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        this.mPendingOrderListLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PortfolioDetailViewModel$getPendingOrderByPortfolioId$1(this, portfolioId, null), 3, null);
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioXODetailDelegate
    public void reloadCash() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda39
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit reloadCash$lambda$93;
                reloadCash$lambda$93 = PortfolioDetailViewModel.reloadCash$lambda$93(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return reloadCash$lambda$93;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadCash$lambda$93(final PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolio, AccountEntity accountEntity, List list) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(accountEntity, "<unused var>");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        if (!(portfolio instanceof PortfolioEntity)) {
            if (!(portfolio instanceof XoPortfolioEntity)) {
                throw new NoWhenBranchMatchedException();
            }
            portfolioDetailViewModel.mPortfolioCashLiveData.setValue(new PortfolioCashViewHolderModel(portfolio.getTradableCash(), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda38
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioDetailViewModel.this.onClickCashDetails();
                }
            }, false, ViewHolderState.READY, 4, null));
        }
        return Unit.INSTANCE;
    }

    public final List<Double> getEarnings(List<HistorySeries> series) {
        Intrinsics.checkNotNullParameter(series, "series");
        List<HistorySeries> list = series;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (HistorySeries historySeries : list) {
            arrayList.add(Double.valueOf(historySeries.getMarketValue() - historySeries.getNetContribution()));
        }
        return arrayList;
    }

    public final List<Double> getAvgTotalMarketValue(List<HistorySeries> series) {
        double doubleValue;
        Intrinsics.checkNotNullParameter(series, "series");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : series) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HistorySeries historySeries = (HistorySeries) obj;
            if (i == 0) {
                doubleValue = historySeries.getMarketValue();
            } else {
                doubleValue = ((((Number) arrayList.get(i - 1)).doubleValue() * i) + historySeries.getMarketValue()) / i2;
            }
            arrayList.add(Double.valueOf(doubleValue));
            i = i2;
        }
        return arrayList;
    }

    public final String formatTimeFrameDates(String fromDate, String toDate, TimeFrame selectedTimeFrame) {
        Intrinsics.checkNotNullParameter(fromDate, "fromDate");
        Intrinsics.checkNotNullParameter(toDate, "toDate");
        Intrinsics.checkNotNullParameter(selectedTimeFrame, "selectedTimeFrame");
        MfSParam mfSParam = new MfSParam(MfSParam.Key.From.INSTANCE, MfStringUtils.INSTANCE.formatDateMedium(fromDate));
        MfSParam mfSParam2 = new MfSParam(MfSParam.Key.To.INSTANCE, MfStringUtils.INSTANCE.formatDateMedium(toDate));
        return selectedTimeFrame == TimeFrame.Preset.ONE_MONTH ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15557getPortfolioDetailsChartDateLastMonthJxLJQgU(), mfSParam, mfSParam2) : selectedTimeFrame == TimeFrame.Preset.THREE_MONTHS ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15555getPortfolioDetailsChartDateLast3MonthsJxLJQgU(), mfSParam, mfSParam2) : selectedTimeFrame == TimeFrame.Preset.SIX_MONTHS ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15556getPortfolioDetailsChartDateLast6MonthsJxLJQgU(), mfSParam, mfSParam2) : selectedTimeFrame == TimeFrame.Preset.ONE_YEAR ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15558getPortfolioDetailsChartDateLastYearJxLJQgU(), mfSParam, mfSParam2) : selectedTimeFrame == TimeFrame.Preset.YTD ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15560getPortfolioDetailsChartDateYearToDateJxLJQgU(), mfSParam, mfSParam2) : selectedTimeFrame == TimeFrame.Preset.ALL ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15559getPortfolioDetailsChartDateSinceInceptionJxLJQgU(), mfSParam, mfSParam2) : selectedTimeFrame instanceof TimeFrame.Custom ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15554getPortfolioDetailsChartDateCustomJxLJQgU(), mfSParam, mfSParam2) : mfSParam2.value();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getValueBreakdown(String str, InvestmentStrategyEntity investmentStrategyEntity, ProductEntity productEntity, String str2, String str3, TimeFramesData timeFramesData, Continuation<? super ValueBreakdownData> continuation) {
        PortfolioDetailViewModel$getValueBreakdown$1 portfolioDetailViewModel$getValueBreakdown$1;
        int i;
        InvestmentStrategyEntity investmentStrategyEntity2;
        TimeFramesData timeFramesData2;
        PortfolioMarketValueBreakdownEntity portfolioMarketValueBreakdownEntity;
        if (continuation instanceof PortfolioDetailViewModel$getValueBreakdown$1) {
            portfolioDetailViewModel$getValueBreakdown$1 = (PortfolioDetailViewModel$getValueBreakdown$1) continuation;
            if ((portfolioDetailViewModel$getValueBreakdown$1.label & Integer.MIN_VALUE) != 0) {
                portfolioDetailViewModel$getValueBreakdown$1.label -= Integer.MIN_VALUE;
                Object obj = portfolioDetailViewModel$getValueBreakdown$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = portfolioDetailViewModel$getValueBreakdown$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!CollectionsKt.listOf((Object[]) new ProductEntity[]{ProductEntity.IsaCash, ProductEntity.LifeInsuranceDiscretionary, ProductEntity.PipDiscretionary}).contains(productEntity) && FeatureProviders.INSTANCE.isEnabled(new Feature.ValueBreakdown()) && str2 != null && str3 != null) {
                        UserDataSource userDataSource = this.userDataSource;
                        portfolioDetailViewModel$getValueBreakdown$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        investmentStrategyEntity2 = investmentStrategyEntity;
                        portfolioDetailViewModel$getValueBreakdown$1.L$1 = investmentStrategyEntity2;
                        portfolioDetailViewModel$getValueBreakdown$1.L$2 = SpillingKt.nullOutSpilledVariable(productEntity);
                        portfolioDetailViewModel$getValueBreakdown$1.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                        portfolioDetailViewModel$getValueBreakdown$1.L$4 = SpillingKt.nullOutSpilledVariable(str3);
                        portfolioDetailViewModel$getValueBreakdown$1.L$5 = timeFramesData;
                        portfolioDetailViewModel$getValueBreakdown$1.label = 1;
                        obj = userDataSource.getPortfolioMarketValueBreakdown(str, str2, str3, portfolioDetailViewModel$getValueBreakdown$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        timeFramesData2 = timeFramesData;
                    }
                    return null;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                timeFramesData2 = (TimeFramesData) portfolioDetailViewModel$getValueBreakdown$1.L$5;
                InvestmentStrategyEntity investmentStrategyEntity3 = (InvestmentStrategyEntity) portfolioDetailViewModel$getValueBreakdown$1.L$1;
                ResultKt.throwOnFailure(obj);
                investmentStrategyEntity2 = investmentStrategyEntity3;
                portfolioMarketValueBreakdownEntity = (PortfolioMarketValueBreakdownEntity) ((Either) obj).getOrNull();
                if (portfolioMarketValueBreakdownEntity != null) {
                    Iterator<T> it = portfolioMarketValueBreakdownEntity.getFees().iterator();
                    double d = 0.0d;
                    while (it.hasNext()) {
                        d += ((PortfolioMarketValueBreakdownEntity.Fee) it.next()).getAmount().doubleValue();
                    }
                    Number taxes = portfolioMarketValueBreakdownEntity.getTaxes();
                    Number number = taxes.doubleValue() != 0.0d ? taxes : null;
                    List createListBuilder = CollectionsKt.createListBuilder();
                    int i2 = WhenMappings.$EnumSwitchMapping$4[investmentStrategyEntity2.ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        createListBuilder.add(new ValueBreakdownData.Item.LinkWithCustomUi.CustomValue.Markdown(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15602xee9a25e1(), new MfSParam[0])));
                        if (getInviteFriendPortfolioPerformanceBreakdown()) {
                            createListBuilder.add(new ValueBreakdownData.Item.LinkWithCustomUi.CustomValue.InviteFriend(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12730getAccountBillingInviteFriendTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12727getAccountBillingInviteFriendBodyJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12729getAccountBillingInviteFriendLinkJxLJQgU(), new MfSParam[0]), MfSSmithersKey.INSTANCE.m12728getAccountBillingInviteFriendImagePathJxLJQgU(), new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda42
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit valueBreakdown$lambda$118$lambda$101$lambda$100;
                                    valueBreakdown$lambda$118$lambda$101$lambda$100 = PortfolioDetailViewModel.getValueBreakdown$lambda$118$lambda$101$lambda$100(PortfolioDetailViewModel.this);
                                    return valueBreakdown$lambda$118$lambda$101$lambda$100;
                                }
                            }, null));
                        }
                    } else {
                        if (i2 != 3 && i2 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Boxing.boxBoolean(createListBuilder.add(new ValueBreakdownData.Item.LinkWithCustomUi.CustomValue.Markdown(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15603x2b5aade3(), new MfSParam[0]))));
                    }
                    List build = CollectionsKt.build(createListBuilder);
                    String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15609getPortfolioDetailsValueBreakdownCtaShowJxLJQgU(), new MfSParam[0]);
                    String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15616getPortfolioDetailsValueBreakdownTitleJxLJQgU(), new MfSParam[0]);
                    List createListBuilder2 = CollectionsKt.createListBuilder();
                    createListBuilder2.add(new ValueBreakdownData.Item.Title(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15613getPortfolioDetailsValueBreakdownMarketValueInitialJxLJQgU(), new MfSParam[0]), getValueBreakdown$lambda$118$format(portfolioMarketValueBreakdownEntity.getStartMarketValue()), getValueBreakdown$lambda$118$formatDate(portfolioMarketValueBreakdownEntity.getStartDate()), null, 8, null));
                    createListBuilder2.add(new ValueBreakdownData.Item.Title(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15596getPortfolioDetailsValueBreakdownCashFlowsTitleJxLJQgU(), new MfSParam[0]), getValueBreakdown$lambda$118$format(Boxing.boxDouble(portfolioMarketValueBreakdownEntity.getInvestments().doubleValue() + portfolioMarketValueBreakdownEntity.getDisinvestments().doubleValue())), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15592getPortfolioDetailsValueBreakdownCashFlowsInfoMarkdownJxLJQgU(), new MfSParam[0]), 4, null));
                    createListBuilder2.add(new ValueBreakdownData.Item.Entry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15593getPortfolioDetailsValueBreakdownCashFlowsInvestmentsJxLJQgU(), new MfSParam[0]), getValueBreakdown$lambda$118$format(portfolioMarketValueBreakdownEntity.getInvestments())));
                    createListBuilder2.add(new ValueBreakdownData.Item.Entry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15591getPortfolioDetailsValueBreakdownCashFlowsDisinvestmentsJxLJQgU(), new MfSParam[0]), getValueBreakdown$lambda$118$format(portfolioMarketValueBreakdownEntity.getDisinvestments())));
                    createListBuilder2.add(new ValueBreakdownData.Item.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15594getPortfolioDetailsValueBreakdownCashFlowsLinkJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15595getPortfolioDetailsValueBreakdownCashFlowsLinkMarkdownJxLJQgU(), new MfSParam[0])));
                    createListBuilder2.add(new ValueBreakdownData.Item.Title(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15615getPortfolioDetailsValueBreakdownMarketValueTitleJxLJQgU(), new MfSParam[0]), getValueBreakdown$lambda$118$format(Boxing.boxDouble(portfolioMarketValueBreakdownEntity.getMarketImpact().doubleValue() + portfolioMarketValueBreakdownEntity.getDividends().doubleValue() + portfolioMarketValueBreakdownEntity.getCoupons().doubleValue())), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15612getPortfolioDetailsValueBreakdownMarketValueInfoMarkdownJxLJQgU(), new MfSParam[0]), 4, null));
                    createListBuilder2.add(new ValueBreakdownData.Item.Entry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15614getPortfolioDetailsValueBreakdownMarketValueMarketImpactJxLJQgU(), new MfSParam[0]), getValueBreakdown$lambda$118$format(portfolioMarketValueBreakdownEntity.getMarketImpact())));
                    createListBuilder2.add(new ValueBreakdownData.Item.Entry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15610getPortfolioDetailsValueBreakdownMarketValueDividendsJxLJQgU(), new MfSParam[0]), getValueBreakdown$lambda$118$format(Boxing.boxDouble(portfolioMarketValueBreakdownEntity.getDividends().doubleValue() + portfolioMarketValueBreakdownEntity.getCoupons().doubleValue()))));
                    createListBuilder2.add(new ValueBreakdownData.Item.Title(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15607getPortfolioDetailsValueBreakdownCostsTitleJxLJQgU(), new MfSParam[0]), getValueBreakdown$lambda$118$format(Boxing.boxDouble(d + (number != null ? number.doubleValue() : 0.0d))), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15600getPortfolioDetailsValueBreakdownCostsInfoMarkdownJxLJQgU(), new MfSParam[0]), 4, null));
                    List<PortfolioMarketValueBreakdownEntity.Fee> fees = portfolioMarketValueBreakdownEntity.getFees();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fees, 10));
                    for (PortfolioMarketValueBreakdownEntity.Fee fee : fees) {
                        arrayList.add(new ValueBreakdownData.Item.Entry(MfS.INSTANCE.smithers("portfolio.details.valueBreakdown.costs.fees." + fee.getType(), new MfSParam[0]), getValueBreakdown$lambda$118$format(fee.getAmount())));
                    }
                    createListBuilder2.addAll(arrayList);
                    if (number != null) {
                        Boxing.boxBoolean(createListBuilder2.add(new ValueBreakdownData.Item.Entry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15606getPortfolioDetailsValueBreakdownCostsTaxesJxLJQgU(), new MfSParam[0]), getValueBreakdown$lambda$118$format(number))));
                    }
                    createListBuilder2.add(new ValueBreakdownData.Item.LinkWithCustomUi(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15601getPortfolioDetailsValueBreakdownCostsLinkJxLJQgU(), new MfSParam[0]), build, null, 4, null));
                    createListBuilder2.add(new ValueBreakdownData.Item.Title(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15611getPortfolioDetailsValueBreakdownMarketValueFinalJxLJQgU(), new MfSParam[0]), getValueBreakdown$lambda$118$format(portfolioMarketValueBreakdownEntity.getEndMarketValue()), getValueBreakdown$lambda$118$formatDate(portfolioMarketValueBreakdownEntity.getEndDate()), null, 8, null));
                    Unit unit = Unit.INSTANCE;
                    return new ValueBreakdownData(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, CollectionsKt.build(createListBuilder2), null, timeFramesData2, false);
                }
                return null;
            }
        }
        portfolioDetailViewModel$getValueBreakdown$1 = new PortfolioDetailViewModel$getValueBreakdown$1(this, continuation);
        Object obj2 = portfolioDetailViewModel$getValueBreakdown$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = portfolioDetailViewModel$getValueBreakdown$1.label;
        if (i != 0) {
        }
        portfolioMarketValueBreakdownEntity = (PortfolioMarketValueBreakdownEntity) ((Either) obj2).getOrNull();
        if (portfolioMarketValueBreakdownEntity != null) {
        }
        return null;
    }

    private static final String getValueBreakdown$lambda$118$format(Number number) {
        return MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, number.doubleValue(), false, false, (String) null, false, 30, (Object) null);
    }

    private static final String getValueBreakdown$lambda$118$formatDate(String str) {
        return MfStringUtils.INSTANCE.formatDateMedium(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getValueBreakdown$lambda$118$lambda$101$lambda$100(PortfolioDetailViewModel portfolioDetailViewModel) {
        portfolioDetailViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToInvite());
        return Unit.INSTANCE;
    }

    public final IsaCashBreakdownData getIsaCashBreakdown(ProductEntity product, PortfolioPromotionInterestsEntity promotionInterests) {
        String m15581getPortfolioDetailsRatesBreakdownItem3SubtitleJxLJQgU;
        Number rate;
        Intrinsics.checkNotNullParameter(product, "product");
        Object obj = null;
        if (product != ProductEntity.IsaCash) {
            return null;
        }
        if (promotionInterests != null) {
            String parseServerDate = MfStringUtils.INSTANCE.parseServerDate(Calendar.getInstance());
            if (parseServerDate == null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14126getIsaCashInterestRateJxLJQgU(), new MfSParam[0]);
            Iterator<T> it = promotionInterests.getItems().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PortfolioPromotionInterestsEntity.Entry entry = (PortfolioPromotionInterestsEntity.Entry) next;
                if (parseServerDate.compareTo(entry.getStartDate()) >= 0 && parseServerDate.compareTo(entry.getEndDate()) <= 0) {
                    obj = next;
                    break;
                }
            }
            PortfolioPromotionInterestsEntity.Entry entry2 = (PortfolioPromotionInterestsEntity.Entry) obj;
            double doubleValue = (entry2 == null || (rate = entry2.getRate()) == null) ? 0.0d : rate.doubleValue();
            String isaCashTotalInterestsRate = PortfolioApplicationUtilsKt.getIsaCashTotalInterestsRate(m12700smithersCeaDx_A, promotionInterests, parseServerDate);
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15573getPortfolioDetailsRatesBreakdownCtaJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15585getPortfolioDetailsRatesBreakdownTitleJxLJQgU(), new MfSParam[0]);
            List createListBuilder = CollectionsKt.createListBuilder();
            createListBuilder.add(new ValueBreakdownData.Item.Title(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15576getPortfolioDetailsRatesBreakdownItem1TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15574getPortfolioDetailsRatesBreakdownItem1RateJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, isaCashTotalInterestsRate)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15575getPortfolioDetailsRatesBreakdownItem1SubtitleJxLJQgU(), new MfSParam[0]), null, 8, null));
            createListBuilder.add(new ValueBreakdownData.Item.Title(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15579getPortfolioDetailsRatesBreakdownItem2TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15577getPortfolioDetailsRatesBreakdownItem2RateJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, m12700smithersCeaDx_A)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15578getPortfolioDetailsRatesBreakdownItem2SubtitleJxLJQgU(), new MfSParam[0]), null, 8, null));
            String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15583getPortfolioDetailsRatesBreakdownItem3TitleJxLJQgU(), new MfSParam[0]);
            MfS.Companion companion = MfS.INSTANCE;
            if (doubleValue <= 0.0d) {
                m15581getPortfolioDetailsRatesBreakdownItem3SubtitleJxLJQgU = MfSSmithersKey.INSTANCE.m15582getPortfolioDetailsRatesBreakdownItem3SubtitleNoBonusJxLJQgU();
            } else {
                m15581getPortfolioDetailsRatesBreakdownItem3SubtitleJxLJQgU = MfSSmithersKey.INSTANCE.m15581getPortfolioDetailsRatesBreakdownItem3SubtitleJxLJQgU();
            }
            createListBuilder.add(new ValueBreakdownData.Item.Title(m12700smithersCeaDx_A4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15580getPortfolioDetailsRatesBreakdownItem3RateJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.INSTANCE.formatPercentage(Double.valueOf(doubleValue), true))), companion.m12700smithersCeaDx_A(m15581getPortfolioDetailsRatesBreakdownItem3SubtitleJxLJQgU, new MfSParam[0]), null, 8, null));
            Unit unit = Unit.INSTANCE;
            return new IsaCashBreakdownData.Success(new ValueBreakdownData(m12700smithersCeaDx_A2, m12700smithersCeaDx_A3, CollectionsKt.build(createListBuilder), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15584getPortfolioDetailsRatesBreakdownNoteJxLJQgU(), new MfSParam[0]), null, false));
        }
        return new IsaCashBreakdownData.Error(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15572getPortfolioDetailsRatesBreakdownAlertErrorTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15571getPortfolioDetailsRatesBreakdownAlertErrorMessageJxLJQgU(), new MfSParam[0]), AlertStyle.Warning.INSTANCE);
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioXODetailDelegate
    public void onClickCashDetails() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit onClickCashDetails$lambda$125;
                onClickCashDetails$lambda$125 = PortfolioDetailViewModel.onClickCashDetails$lambda$125(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return onClickCashDetails$lambda$125;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClickCashDetails$lambda$125(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolio, AccountEntity accountEntity, List list) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(accountEntity, "<unused var>");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        String id = portfolio.getId();
        BigDecimal tradableCash = portfolio.getTradableCash();
        BigDecimal withdrawableCash = portfolio.getWithdrawableCash();
        BigDecimal unsettledCash = portfolio.getUnsettledCash();
        BigDecimal reservedCash = portfolio.getReservedCash();
        UserEntity userEntity = portfolioDetailViewModel.mUser;
        portfolioDetailViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalCashBreakdown(false, new CashBreakdownUIModel(id, tradableCash, withdrawableCash, unsettledCash, reservedCash, userEntity != null ? userEntity.getPlatform() : null), 1, null));
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioXODetailDelegate
    public void onClickPortfolioInsights() {
        this.trackers.trackEvent(new TrackableEvent.QuickActionsPortfolioInsightsSelected());
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToPortfolioInsight(CollectionsKt.listOf(this.portfolioId)));
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final void reloadPromoBanner() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit reloadPromoBanner$lambda$128;
                reloadPromoBanner$lambda$128 = PortfolioDetailViewModel.reloadPromoBanner$lambda$128(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return reloadPromoBanner$lambda$128;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadPromoBanner$lambda$128(final PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolio, AccountEntity account, List list) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        if (portfolio.getInvestmentStrategy() == InvestmentStrategyEntity.XO && FeatureProviders.INSTANCE.isEnabled(new Feature.XoFreeTradesPromo()) && portfolioDetailViewModel.dataManager.canShowGenericBanner(GenericBannerKey.PortfolioPromo)) {
            portfolioDetailViewModel.mPortfolioPromoBannerLiveData.setValue(new PortfolioPromoBannerViewHolderModel(ViewHolderState.READY, INSTANCE.getXoFreeTradesPromoBannerContent(portfolioDetailViewModel.application, account.getProduct().getId(), portfolio.getId(), new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit reloadPromoBanner$lambda$128$lambda$126;
                    reloadPromoBanner$lambda$128$lambda$126 = PortfolioDetailViewModel.reloadPromoBanner$lambda$128$lambda$126(PortfolioDetailViewModel.this, (AppRoute.RouteTo) obj);
                    return reloadPromoBanner$lambda$128$lambda$126;
                }
            }, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit reloadPromoBanner$lambda$128$lambda$127;
                    reloadPromoBanner$lambda$128$lambda$127 = PortfolioDetailViewModel.reloadPromoBanner$lambda$128$lambda$127(PortfolioDetailViewModel.this);
                    return reloadPromoBanner$lambda$128$lambda$127;
                }
            })));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadPromoBanner$lambda$128$lambda$126(PortfolioDetailViewModel portfolioDetailViewModel, AppRoute.RouteTo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        portfolioDetailViewModel.getMAppRouterNavigationLiveEvent().postValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadPromoBanner$lambda$128$lambda$127(PortfolioDetailViewModel portfolioDetailViewModel) {
        portfolioDetailViewModel.dismissPromoBanner();
        return Unit.INSTANCE;
    }

    private final void dismissPromoBanner() {
        this.dataManager.setGenericBannerDismissed(GenericBannerKey.PortfolioPromo);
        this.mPortfolioPromoBannerLiveData.setValue(new PortfolioPromoBannerViewHolderModel(ViewHolderState.NOT_READY, null, 2, null));
    }

    public final void reloadXOCuratedCollections() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit reloadXOCuratedCollections$lambda$129;
                reloadXOCuratedCollections$lambda$129 = PortfolioDetailViewModel.reloadXOCuratedCollections$lambda$129(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return reloadXOCuratedCollections$lambda$129;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadXOCuratedCollections$lambda$129(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolio, AccountEntity account, List list) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        UserEntity userEntity = portfolioDetailViewModel.mUser;
        if (userEntity != null && portfolio.getInvestmentStrategy() == InvestmentStrategyEntity.XO && portfolio.getFirstInvestmentOn() == null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(portfolioDetailViewModel), null, null, new PortfolioDetailViewModel$reloadXOCuratedCollections$1$1(portfolioDetailViewModel, account, userEntity, portfolio, null), 3, null);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final void reloadRecurringPlanOrders() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit reloadRecurringPlanOrders$lambda$131;
                reloadRecurringPlanOrders$lambda$131 = PortfolioDetailViewModel.reloadRecurringPlanOrders$lambda$131(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return reloadRecurringPlanOrders$lambda$131;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadRecurringPlanOrders$lambda$131(final PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolio, final AccountEntity account, List list) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        if (portfolio.getInvestmentStrategy() == InvestmentStrategyEntity.XO && FeatureProviders.INSTANCE.isEnabled(new Feature.RecurringPlan())) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(portfolioDetailViewModel), null, null, new PortfolioDetailViewModel$reloadRecurringPlanOrders$1$1(portfolioDetailViewModel, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit reloadRecurringPlanOrders$lambda$131$lambda$130;
                    reloadRecurringPlanOrders$lambda$131$lambda$130 = PortfolioDetailViewModel.reloadRecurringPlanOrders$lambda$131$lambda$130(PortfolioDetailViewModel.this, account);
                    return reloadRecurringPlanOrders$lambda$131$lambda$130;
                }
            }, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadRecurringPlanOrders$lambda$131$lambda$130(PortfolioDetailViewModel portfolioDetailViewModel, AccountEntity accountEntity) {
        portfolioDetailViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToRecurringPlan(accountEntity.getProduct().getId()));
        return Unit.INSTANCE;
    }

    public final void reloadKeyPillars() {
        onPortfolio(new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit reloadKeyPillars$lambda$133;
                reloadKeyPillars$lambda$133 = PortfolioDetailViewModel.reloadKeyPillars$lambda$133(PortfolioDetailViewModel.this, (PortfolioDefinition) obj, (AccountEntity) obj2, (List) obj3);
                return reloadKeyPillars$lambda$133;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadKeyPillars$lambda$133(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolio, AccountEntity account, List list) {
        PortfolioKeyPillarsViewHolderModel portfolioKeyPillarsViewHolderModel;
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        UserEntity userEntity = portfolioDetailViewModel.mUser;
        if (userEntity == null || !FeatureProviders.INSTANCE.isEnabled(new Feature.SellingPointsEmptyPortfolio()) || portfolio.getFirstInvestmentOn() != null) {
            portfolioKeyPillarsViewHolderModel = new PortfolioKeyPillarsViewHolderModel(ViewHolderState.NOT_READY, null, null, null, 14, null);
        } else {
            PortfolioPillarsUIModel invoke = portfolioDetailViewModel.portfolioKeyPillarsUseCase.invoke(userEntity, portfolio);
            if (invoke != null) {
                portfolioKeyPillarsViewHolderModel = new PortfolioKeyPillarsViewHolderModel(ViewHolderState.READY, portfolioDetailViewModel.portfolioId, account.getProduct().getId(), invoke);
            } else {
                portfolioKeyPillarsViewHolderModel = new PortfolioKeyPillarsViewHolderModel(ViewHolderState.NOT_READY, null, null, null, 14, null);
            }
        }
        portfolioDetailViewModel.mPortfolioKeyPillarsLiveData.setValue(portfolioKeyPillarsViewHolderModel);
        return Unit.INSTANCE;
    }

    private final List<HistorySeries> getLifeInsuranceFakeSeries(PortfolioDefinition portfolio) {
        SeriesEntity seriesEntity;
        List<HistorySeries> buildAndFilterSeries;
        String formatServerDate = MfStringUtils.INSTANCE.formatServerDate(Calendar.getInstance().getTime());
        return (formatServerDate == null || (buildAndFilterSeries = isNotAttached.buildAndFilterSeries(formatServerDate, formatServerDate, new SeriesEntity(formatServerDate, formatServerDate, CollectionsKt.listOf(new SeriesEntity.SeriesItemEntity(formatServerDate, portfolio.getMarketValue().doubleValue()))), new SeriesEntity(formatServerDate, formatServerDate, CollectionsKt.listOf(new SeriesEntity.SeriesItemEntity(formatServerDate, portfolio.getNetContribution().doubleValue()))), (seriesEntity = new SeriesEntity(formatServerDate, formatServerDate, CollectionsKt.emptyList())), seriesEntity)) == null) ? CollectionsKt.emptyList() : buildAndFilterSeries;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getSeries(PortfolioDefinition portfolioDefinition, boolean z, Set<? extends PerformanceType> set, TimeFrame timeFrame, Continuation<? super List<HistorySeries>> continuation) {
        PortfolioDetailViewModel$getSeries$1 portfolioDetailViewModel$getSeries$1;
        int i;
        List<HistorySeries> lifeInsuranceFakeSeries;
        if (continuation instanceof PortfolioDetailViewModel$getSeries$1) {
            portfolioDetailViewModel$getSeries$1 = (PortfolioDetailViewModel$getSeries$1) continuation;
            if ((portfolioDetailViewModel$getSeries$1.label & Integer.MIN_VALUE) != 0) {
                portfolioDetailViewModel$getSeries$1.label -= Integer.MIN_VALUE;
                Object obj = portfolioDetailViewModel$getSeries$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = portfolioDetailViewModel$getSeries$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (z) {
                        portfolioDetailViewModel$getSeries$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                        portfolioDetailViewModel$getSeries$1.L$1 = SpillingKt.nullOutSpilledVariable(set);
                        portfolioDetailViewModel$getSeries$1.L$2 = SpillingKt.nullOutSpilledVariable(timeFrame);
                        portfolioDetailViewModel$getSeries$1.Z$0 = z;
                        portfolioDetailViewModel$getSeries$1.label = 1;
                        obj = getSeries(portfolioDefinition, set, timeFrame, portfolioDetailViewModel$getSeries$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        lifeInsuranceFakeSeries = getLifeInsuranceFakeSeries(portfolioDefinition);
                        if (!HistorySeries.INSTANCE.isValid((HistorySeries[]) lifeInsuranceFakeSeries.toArray(new HistorySeries[0]), false)) {
                            lifeInsuranceFakeSeries = null;
                        }
                        return lifeInsuranceFakeSeries == null ? CollectionsKt.emptyList() : lifeInsuranceFakeSeries;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z2 = portfolioDetailViewModel$getSeries$1.Z$0;
                    ResultKt.throwOnFailure(obj);
                }
                lifeInsuranceFakeSeries = (List) obj;
                if (!HistorySeries.INSTANCE.isValid((HistorySeries[]) lifeInsuranceFakeSeries.toArray(new HistorySeries[0]), false)) {
                }
                if (lifeInsuranceFakeSeries == null) {
                }
            }
        }
        portfolioDetailViewModel$getSeries$1 = new PortfolioDetailViewModel$getSeries$1(this, continuation);
        Object obj2 = portfolioDetailViewModel$getSeries$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = portfolioDetailViewModel$getSeries$1.label;
        if (i != 0) {
        }
        lifeInsuranceFakeSeries = (List) obj2;
        if (!HistorySeries.INSTANCE.isValid((HistorySeries[]) lifeInsuranceFakeSeries.toArray(new HistorySeries[0]), false)) {
        }
        if (lifeInsuranceFakeSeries == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(8:5|6|7|(1:(1:(1:(1:(13:13|14|15|16|17|(1:19)(1:45)|(1:21)(1:44)|22|(1:24)(1:43)|(1:26)(1:42)|27|28|(2:30|31)(1:33))(2:46|47))(7:48|49|50|51|52|53|(3:55|(12:58|15|16|17|(0)(0)|(0)(0)|22|(0)(0)|(0)(0)|27|28|(0)(0))|57)(10:59|17|(0)(0)|(0)(0)|22|(0)(0)|(0)(0)|27|28|(0)(0))))(7:65|66|67|68|69|70|(2:72|(2:74|57)(4:75|52|53|(0)(0)))(3:76|53|(0)(0))))(4:82|83|84|85))(13:100|101|(1:103)(2:137|(1:139)(2:140|(1:142)(2:143|(1:145)(2:146|(1:148)(2:149|(1:151)(2:152|(1:154)(2:155|(7:157|111|(2:128|(4:130|131|(1:133)|57)(2:134|135))|136|131|(0)|57)(2:158|(1:160)(2:161|162)))))))))|104|105|(1:109)|110|111|(9:113|115|117|119|121|123|125|128|(0)(0))|136|131|(0)|57)|86|87|(4:89|69|70|(0)(0))|57))|165|6|7|(0)(0)|86|87|(0)|57|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0431, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0428, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x041f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0420, code lost:
    
        r8 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x041c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x041d, code lost:
    
        r8 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0223 A[Catch: all -> 0x0428, RaiseCancellationException -> 0x0431, TryCatch #9 {RaiseCancellationException -> 0x0431, all -> 0x0428, blocks: (B:14:0x006a, B:15:0x03a1, B:101:0x0161, B:103:0x016f, B:105:0x01c1, B:107:0x01c5, B:109:0x01ed, B:110:0x01f0, B:111:0x01fa, B:113:0x0202, B:115:0x0206, B:117:0x020a, B:119:0x020e, B:121:0x0212, B:123:0x0216, B:125:0x021a, B:128:0x021f, B:130:0x0223, B:131:0x023f, B:134:0x0238, B:135:0x023d, B:137:0x0175, B:139:0x0179, B:140:0x017e, B:142:0x0182, B:143:0x0187, B:145:0x018c, B:146:0x0191, B:148:0x0195, B:149:0x019a, B:151:0x019e, B:152:0x01a2, B:154:0x01a6, B:155:0x01aa, B:158:0x01b2, B:160:0x01b6, B:161:0x0422, B:162:0x0427), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0238 A[Catch: all -> 0x0428, RaiseCancellationException -> 0x0431, TryCatch #9 {RaiseCancellationException -> 0x0431, all -> 0x0428, blocks: (B:14:0x006a, B:15:0x03a1, B:101:0x0161, B:103:0x016f, B:105:0x01c1, B:107:0x01c5, B:109:0x01ed, B:110:0x01f0, B:111:0x01fa, B:113:0x0202, B:115:0x0206, B:117:0x020a, B:119:0x020e, B:121:0x0212, B:123:0x0216, B:125:0x021a, B:128:0x021f, B:130:0x0223, B:131:0x023f, B:134:0x0238, B:135:0x023d, B:137:0x0175, B:139:0x0179, B:140:0x017e, B:142:0x0182, B:143:0x0187, B:145:0x018c, B:146:0x0191, B:148:0x0195, B:149:0x019a, B:151:0x019e, B:152:0x01a2, B:154:0x01a6, B:155:0x01aa, B:158:0x01b2, B:160:0x01b6, B:161:0x0422, B:162:0x0427), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x03bf A[Catch: all -> 0x0416, RaiseCancellationException -> 0x0419, TryCatch #8 {RaiseCancellationException -> 0x0419, all -> 0x0416, blocks: (B:17:0x03b5, B:19:0x03bf, B:21:0x03c7, B:22:0x03cd, B:24:0x03e8, B:26:0x03f0, B:27:0x03f6, B:52:0x0328, B:53:0x034a, B:55:0x0352, B:70:0x02c7, B:72:0x02d7), top: B:69:0x02c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x03c7 A[Catch: all -> 0x0416, RaiseCancellationException -> 0x0419, TryCatch #8 {RaiseCancellationException -> 0x0419, all -> 0x0416, blocks: (B:17:0x03b5, B:19:0x03bf, B:21:0x03c7, B:22:0x03cd, B:24:0x03e8, B:26:0x03f0, B:27:0x03f6, B:52:0x0328, B:53:0x034a, B:55:0x0352, B:70:0x02c7, B:72:0x02d7), top: B:69:0x02c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x03e8 A[Catch: all -> 0x0416, RaiseCancellationException -> 0x0419, TryCatch #8 {RaiseCancellationException -> 0x0419, all -> 0x0416, blocks: (B:17:0x03b5, B:19:0x03bf, B:21:0x03c7, B:22:0x03cd, B:24:0x03e8, B:26:0x03f0, B:27:0x03f6, B:52:0x0328, B:53:0x034a, B:55:0x0352, B:70:0x02c7, B:72:0x02d7), top: B:69:0x02c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03f0 A[Catch: all -> 0x0416, RaiseCancellationException -> 0x0419, TryCatch #8 {RaiseCancellationException -> 0x0419, all -> 0x0416, blocks: (B:17:0x03b5, B:19:0x03bf, B:21:0x03c7, B:22:0x03cd, B:24:0x03e8, B:26:0x03f0, B:27:0x03f6, B:52:0x0328, B:53:0x034a, B:55:0x0352, B:70:0x02c7, B:72:0x02d7), top: B:69:0x02c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0352 A[Catch: all -> 0x0416, RaiseCancellationException -> 0x0419, TRY_LEAVE, TryCatch #8 {RaiseCancellationException -> 0x0419, all -> 0x0416, blocks: (B:17:0x03b5, B:19:0x03bf, B:21:0x03c7, B:22:0x03cd, B:24:0x03e8, B:26:0x03f0, B:27:0x03f6, B:52:0x0328, B:53:0x034a, B:55:0x0352, B:70:0x02c7, B:72:0x02d7), top: B:69:0x02c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02d7 A[Catch: all -> 0x0416, RaiseCancellationException -> 0x0419, TryCatch #8 {RaiseCancellationException -> 0x0419, all -> 0x0416, blocks: (B:17:0x03b5, B:19:0x03bf, B:21:0x03c7, B:22:0x03cd, B:24:0x03e8, B:26:0x03f0, B:27:0x03f6, B:52:0x0328, B:53:0x034a, B:55:0x0352, B:70:0x02c7, B:72:0x02d7), top: B:69:0x02c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getSeries(PortfolioDefinition portfolioDefinition, Set<? extends PerformanceType> set, TimeFrame timeFrame, Continuation<? super List<HistorySeries>> continuation) {
        PortfolioDetailViewModel$getSeries$3 portfolioDetailViewModel$getSeries$3;
        Object coroutine_suspended;
        int i;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        Either.Left left;
        int i2;
        int i3;
        PortfolioDefinition portfolioDefinition2;
        String str;
        String str2;
        Set<? extends PerformanceType> set2;
        Object portfolioHistoricalMarketValueSeries;
        TimeFrame timeFrame2;
        int i4;
        Raise raise;
        String str3;
        String str4;
        int i5;
        int i6;
        DefaultRaise defaultRaise3;
        int i7;
        Raise raise2;
        Object portfolioHistoricalNetContributionSeries;
        int i8;
        String str5;
        TimeFrame timeFrame3;
        Raise raise3;
        Raise raise4;
        int i9;
        String str6;
        DefaultRaise defaultRaise4;
        int i10;
        Set<? extends PerformanceType> set3;
        int i11;
        SeriesEntity seriesEntity;
        PortfolioDefinition portfolioDefinition3;
        PortfolioDefinition portfolioDefinition4;
        String str7;
        String str8;
        int i12;
        int i13;
        int i14;
        SeriesEntity seriesEntity2;
        SeriesEntity seriesEntity3;
        SeriesEntity seriesEntity4;
        Object portfolioHistoricalPerformanceSeries;
        Raise raise5;
        PortfolioDefinition portfolioDefinition5;
        String str9;
        String str10;
        Raise raise6;
        String str11;
        SeriesEntity seriesEntity5;
        SeriesEntity seriesEntity6;
        SeriesEntity seriesEntity7;
        SeriesEntity seriesEntity8;
        String str12;
        SeriesEntity seriesEntity9;
        SeriesEntity seriesEntity10;
        Raise raise7;
        DefaultRaise defaultRaise5;
        if (continuation instanceof PortfolioDetailViewModel$getSeries$3) {
            portfolioDetailViewModel$getSeries$3 = (PortfolioDetailViewModel$getSeries$3) continuation;
            if ((portfolioDetailViewModel$getSeries$3.label & Integer.MIN_VALUE) != 0) {
                portfolioDetailViewModel$getSeries$3.label -= Integer.MIN_VALUE;
                PortfolioDetailViewModel$getSeries$3 portfolioDetailViewModel$getSeries$32 = portfolioDetailViewModel$getSeries$3;
                Object obj = portfolioDetailViewModel$getSeries$32.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = portfolioDetailViewModel$getSeries$32.label;
                if (i != 0) {
                    i2 = 3;
                    i3 = 4;
                    ResultKt.throwOnFailure(obj);
                    DefaultRaise defaultRaise6 = new DefaultRaise(false);
                    DefaultRaise defaultRaise7 = defaultRaise6;
                    Calendar calendar = Calendar.getInstance();
                    if (timeFrame == TimeFrame.Preset.ONE_DAY) {
                        calendar.add(5, -1);
                    } else if (timeFrame == TimeFrame.Preset.ONE_WEEK) {
                        calendar.add(5, -7);
                    } else if (timeFrame == TimeFrame.Preset.ONE_MONTH) {
                        calendar.add(2, -1);
                    } else if (timeFrame == TimeFrame.Preset.THREE_MONTHS) {
                        calendar.add(2, -3);
                    } else if (timeFrame == TimeFrame.Preset.SIX_MONTHS) {
                        calendar.add(2, -6);
                    } else if (timeFrame == TimeFrame.Preset.ONE_YEAR) {
                        calendar.add(1, -1);
                    } else if (timeFrame == TimeFrame.Preset.YTD) {
                        calendar.set(6, 1);
                    } else {
                        if (timeFrame == TimeFrame.Preset.ALL) {
                            portfolioDefinition2 = portfolioDefinition;
                            str = null;
                            Calendar calendar2 = Calendar.getInstance();
                            if (timeFrame != TimeFrame.Preset.ONE_DAY && timeFrame != TimeFrame.Preset.ONE_WEEK && timeFrame != TimeFrame.Preset.ONE_MONTH && timeFrame != TimeFrame.Preset.THREE_MONTHS && timeFrame != TimeFrame.Preset.SIX_MONTHS && timeFrame != TimeFrame.Preset.ONE_YEAR && timeFrame != TimeFrame.Preset.YTD && timeFrame != TimeFrame.Preset.ALL) {
                                if (timeFrame instanceof TimeFrame.Custom) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                calendar2.setTimeInMillis(((TimeFrame.Custom) timeFrame).getEndDateMillis());
                                str2 = MfStringUtils.INSTANCE.formatServerDate(calendar2.getTime());
                                UserDataSource userDataSource = this.userDataSource;
                                String str13 = this.portfolioId;
                                portfolioDetailViewModel$getSeries$32.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition2);
                                set2 = set;
                                portfolioDetailViewModel$getSeries$32.L$1 = set2;
                                portfolioDetailViewModel$getSeries$32.L$2 = SpillingKt.nullOutSpilledVariable(timeFrame);
                                portfolioDetailViewModel$getSeries$32.L$3 = defaultRaise6;
                                portfolioDetailViewModel$getSeries$32.L$4 = defaultRaise7;
                                portfolioDetailViewModel$getSeries$32.L$5 = str2;
                                portfolioDetailViewModel$getSeries$32.L$6 = str;
                                portfolioDetailViewModel$getSeries$32.L$7 = defaultRaise7;
                                portfolioDetailViewModel$getSeries$32.I$0 = 0;
                                portfolioDetailViewModel$getSeries$32.I$1 = 0;
                                portfolioDetailViewModel$getSeries$32.I$2 = 0;
                                portfolioDetailViewModel$getSeries$32.I$3 = 0;
                                portfolioDetailViewModel$getSeries$32.label = 1;
                                portfolioHistoricalMarketValueSeries = userDataSource.getPortfolioHistoricalMarketValueSeries(str13, portfolioDetailViewModel$getSeries$32);
                                if (portfolioHistoricalMarketValueSeries != coroutine_suspended) {
                                    timeFrame2 = timeFrame;
                                    i4 = 0;
                                    raise = defaultRaise7;
                                    str3 = str;
                                    str4 = str2;
                                    i5 = 0;
                                    i6 = 0;
                                    obj = portfolioHistoricalMarketValueSeries;
                                    defaultRaise3 = defaultRaise6;
                                    i7 = 0;
                                    raise2 = raise;
                                }
                                return coroutine_suspended;
                            }
                            str2 = null;
                            UserDataSource userDataSource2 = this.userDataSource;
                            String str132 = this.portfolioId;
                            portfolioDetailViewModel$getSeries$32.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition2);
                            set2 = set;
                            portfolioDetailViewModel$getSeries$32.L$1 = set2;
                            portfolioDetailViewModel$getSeries$32.L$2 = SpillingKt.nullOutSpilledVariable(timeFrame);
                            portfolioDetailViewModel$getSeries$32.L$3 = defaultRaise6;
                            portfolioDetailViewModel$getSeries$32.L$4 = defaultRaise7;
                            portfolioDetailViewModel$getSeries$32.L$5 = str2;
                            portfolioDetailViewModel$getSeries$32.L$6 = str;
                            portfolioDetailViewModel$getSeries$32.L$7 = defaultRaise7;
                            portfolioDetailViewModel$getSeries$32.I$0 = 0;
                            portfolioDetailViewModel$getSeries$32.I$1 = 0;
                            portfolioDetailViewModel$getSeries$32.I$2 = 0;
                            portfolioDetailViewModel$getSeries$32.I$3 = 0;
                            portfolioDetailViewModel$getSeries$32.label = 1;
                            portfolioHistoricalMarketValueSeries = userDataSource2.getPortfolioHistoricalMarketValueSeries(str132, portfolioDetailViewModel$getSeries$32);
                            if (portfolioHistoricalMarketValueSeries != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        }
                        if (!(timeFrame instanceof TimeFrame.Custom)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        calendar.setTimeInMillis(((TimeFrame.Custom) timeFrame).getStartDateMillis());
                    }
                    portfolioDefinition2 = portfolioDefinition;
                    if ((portfolioDefinition2 instanceof PortfolioEntity) && CollectionsKt.contains(CollectionsKt.listOf((Object[]) new TimeFrame.Preset[]{TimeFrame.Preset.ONE_DAY, TimeFrame.Preset.ONE_WEEK, TimeFrame.Preset.ONE_MONTH, TimeFrame.Preset.THREE_MONTHS, TimeFrame.Preset.SIX_MONTHS, TimeFrame.Preset.ONE_YEAR}), timeFrame)) {
                        calendar.add(6, -1);
                    }
                    str = MfStringUtils.INSTANCE.formatServerDate(calendar.getTime());
                    Calendar calendar22 = Calendar.getInstance();
                    if (timeFrame != TimeFrame.Preset.ONE_DAY) {
                        if (timeFrame instanceof TimeFrame.Custom) {
                        }
                    }
                    str2 = null;
                    UserDataSource userDataSource22 = this.userDataSource;
                    String str1322 = this.portfolioId;
                    portfolioDetailViewModel$getSeries$32.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition2);
                    set2 = set;
                    portfolioDetailViewModel$getSeries$32.L$1 = set2;
                    portfolioDetailViewModel$getSeries$32.L$2 = SpillingKt.nullOutSpilledVariable(timeFrame);
                    portfolioDetailViewModel$getSeries$32.L$3 = defaultRaise6;
                    portfolioDetailViewModel$getSeries$32.L$4 = defaultRaise7;
                    portfolioDetailViewModel$getSeries$32.L$5 = str2;
                    portfolioDetailViewModel$getSeries$32.L$6 = str;
                    portfolioDetailViewModel$getSeries$32.L$7 = defaultRaise7;
                    portfolioDetailViewModel$getSeries$32.I$0 = 0;
                    portfolioDetailViewModel$getSeries$32.I$1 = 0;
                    portfolioDetailViewModel$getSeries$32.I$2 = 0;
                    portfolioDetailViewModel$getSeries$32.I$3 = 0;
                    portfolioDetailViewModel$getSeries$32.label = 1;
                    portfolioHistoricalMarketValueSeries = userDataSource22.getPortfolioHistoricalMarketValueSeries(str1322, portfolioDetailViewModel$getSeries$32);
                    if (portfolioHistoricalMarketValueSeries != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    i2 = 3;
                    i3 = 4;
                    i4 = portfolioDetailViewModel$getSeries$32.I$3;
                    i5 = portfolioDetailViewModel$getSeries$32.I$2;
                    i6 = portfolioDetailViewModel$getSeries$32.I$1;
                    i7 = portfolioDetailViewModel$getSeries$32.I$0;
                    raise2 = (Raise) portfolioDetailViewModel$getSeries$32.L$7;
                    String str14 = (String) portfolioDetailViewModel$getSeries$32.L$6;
                    String str15 = (String) portfolioDetailViewModel$getSeries$32.L$5;
                    raise = (Raise) portfolioDetailViewModel$getSeries$32.L$4;
                    DefaultRaise defaultRaise8 = (DefaultRaise) portfolioDetailViewModel$getSeries$32.L$3;
                    timeFrame2 = (TimeFrame) portfolioDetailViewModel$getSeries$32.L$2;
                    Set<? extends PerformanceType> set4 = (Set) portfolioDetailViewModel$getSeries$32.L$1;
                    portfolioDefinition2 = (PortfolioDefinition) portfolioDetailViewModel$getSeries$32.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        str3 = str14;
                        defaultRaise3 = defaultRaise8;
                        set2 = set4;
                        str4 = str15;
                    } catch (RaiseCancellationException e) {
                        e = e;
                        defaultRaise2 = defaultRaise8;
                        defaultRaise2.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        List list = (List) left.getOrNull();
                        if (list != null) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        defaultRaise = defaultRaise8;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } else if (i == 2) {
                    i3 = 4;
                    int i15 = portfolioDetailViewModel$getSeries$32.I$3;
                    int i16 = portfolioDetailViewModel$getSeries$32.I$2;
                    int i17 = portfolioDetailViewModel$getSeries$32.I$1;
                    int i18 = portfolioDetailViewModel$getSeries$32.I$0;
                    raise3 = (Raise) portfolioDetailViewModel$getSeries$32.L$8;
                    String str16 = (String) portfolioDetailViewModel$getSeries$32.L$7;
                    SeriesEntity seriesEntity11 = (SeriesEntity) portfolioDetailViewModel$getSeries$32.L$6;
                    String str17 = (String) portfolioDetailViewModel$getSeries$32.L$5;
                    Raise raise8 = (Raise) portfolioDetailViewModel$getSeries$32.L$4;
                    DefaultRaise defaultRaise9 = (DefaultRaise) portfolioDetailViewModel$getSeries$32.L$3;
                    TimeFrame timeFrame4 = (TimeFrame) portfolioDetailViewModel$getSeries$32.L$2;
                    i2 = 3;
                    Set<? extends PerformanceType> set5 = (Set) portfolioDetailViewModel$getSeries$32.L$1;
                    PortfolioDefinition portfolioDefinition6 = (PortfolioDefinition) portfolioDetailViewModel$getSeries$32.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        timeFrame3 = timeFrame4;
                        defaultRaise4 = defaultRaise9;
                        raise4 = raise8;
                        i11 = i18;
                        portfolioHistoricalNetContributionSeries = obj;
                        portfolioDefinition3 = portfolioDefinition6;
                        set3 = set5;
                        str6 = str17;
                        i9 = i17;
                        seriesEntity = seriesEntity11;
                        i8 = i16;
                        str5 = str16;
                        i10 = i15;
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        defaultRaise2 = defaultRaise9;
                        defaultRaise2.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        List list2 = (List) left.getOrNull();
                        if (list2 != null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise = defaultRaise9;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                    try {
                        SeriesEntity seriesEntity12 = (SeriesEntity) raise3.bind((Either) portfolioHistoricalNetContributionSeries);
                        if (set3.contains(PerformanceType.MoneyWeighted)) {
                            portfolioDefinition4 = portfolioDefinition3;
                            str7 = str6;
                            SeriesEntity seriesEntity13 = seriesEntity;
                            str8 = str5;
                            i12 = i10;
                            i13 = i9;
                            i14 = i11;
                            seriesEntity2 = seriesEntity13;
                            seriesEntity3 = null;
                            seriesEntity4 = seriesEntity12;
                            if (set3.contains(PerformanceType.TimeWeighted)) {
                            }
                        } else {
                            UserDataSource userDataSource3 = this.userDataSource;
                            PortfolioDefinition portfolioDefinition7 = portfolioDefinition3;
                            String str18 = this.portfolioId;
                            PerformanceSeriesType performanceSeriesType = PerformanceSeriesType.MoneyWeighted;
                            portfolioDetailViewModel$getSeries$32.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition7);
                            portfolioDetailViewModel$getSeries$32.L$1 = set3;
                            portfolioDetailViewModel$getSeries$32.L$2 = SpillingKt.nullOutSpilledVariable(timeFrame3);
                            portfolioDetailViewModel$getSeries$32.L$3 = defaultRaise4;
                            portfolioDetailViewModel$getSeries$32.L$4 = raise4;
                            portfolioDetailViewModel$getSeries$32.L$5 = str6;
                            portfolioDetailViewModel$getSeries$32.L$6 = seriesEntity;
                            portfolioDetailViewModel$getSeries$32.L$7 = seriesEntity12;
                            portfolioDetailViewModel$getSeries$32.L$8 = str5;
                            portfolioDetailViewModel$getSeries$32.L$9 = raise4;
                            portfolioDetailViewModel$getSeries$32.I$0 = i11;
                            portfolioDetailViewModel$getSeries$32.I$1 = i9;
                            portfolioDetailViewModel$getSeries$32.I$2 = i8;
                            portfolioDetailViewModel$getSeries$32.I$3 = i10;
                            portfolioDetailViewModel$getSeries$32.label = i2;
                            SeriesEntity seriesEntity14 = seriesEntity;
                            String str19 = str5;
                            String str20 = str6;
                            portfolioHistoricalPerformanceSeries = userDataSource3.getPortfolioHistoricalPerformanceSeries(str18, performanceSeriesType, str19, str20, portfolioDetailViewModel$getSeries$32);
                            if (portfolioHistoricalPerformanceSeries == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i13 = i9;
                            i14 = i11;
                            seriesEntity2 = seriesEntity14;
                            seriesEntity4 = seriesEntity12;
                            raise5 = raise4;
                            portfolioDefinition5 = portfolioDefinition7;
                            str9 = str20;
                            str10 = str19;
                            raise6 = raise5;
                            int i19 = i10;
                            seriesEntity3 = (SeriesEntity) raise6.bind((Either) portfolioHistoricalPerformanceSeries);
                            i12 = i19;
                            portfolioDefinition4 = portfolioDefinition5;
                            str8 = str10;
                            str7 = str9;
                            raise4 = raise5;
                            if (set3.contains(PerformanceType.TimeWeighted)) {
                            }
                        }
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                        defaultRaise2 = defaultRaise4;
                        defaultRaise2.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        List list22 = (List) left.getOrNull();
                        if (list22 != null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        defaultRaise = defaultRaise4;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i20 = portfolioDetailViewModel$getSeries$32.I$3;
                        int i21 = portfolioDetailViewModel$getSeries$32.I$2;
                        int i22 = portfolioDetailViewModel$getSeries$32.I$1;
                        int i23 = portfolioDetailViewModel$getSeries$32.I$0;
                        raise7 = (Raise) portfolioDetailViewModel$getSeries$32.L$10;
                        str11 = (String) portfolioDetailViewModel$getSeries$32.L$9;
                        seriesEntity9 = (SeriesEntity) portfolioDetailViewModel$getSeries$32.L$8;
                        seriesEntity6 = (SeriesEntity) portfolioDetailViewModel$getSeries$32.L$7;
                        seriesEntity10 = (SeriesEntity) portfolioDetailViewModel$getSeries$32.L$6;
                        str12 = (String) portfolioDetailViewModel$getSeries$32.L$5;
                        defaultRaise5 = (DefaultRaise) portfolioDetailViewModel$getSeries$32.L$3;
                        ResultKt.throwOnFailure(obj);
                        SeriesEntity seriesEntity15 = seriesEntity10;
                        seriesEntity5 = seriesEntity9;
                        seriesEntity7 = seriesEntity15;
                        defaultRaise4 = defaultRaise5;
                        str7 = str12;
                        seriesEntity8 = (SeriesEntity) raise7.bind((Either) obj);
                        List<HistorySeries> buildAndFilterSeries = isNotAttached.buildAndFilterSeries((String) CollectionsKt.maxOrThrow((Iterable<Double>) CollectionsKt.listOfNotNull((Object[]) new String[]{str11, seriesEntity7.getFrom(), seriesEntity6.getFrom(), seriesEntity5 != null ? seriesEntity5.getFrom() : null, seriesEntity8 != null ? seriesEntity8.getFrom() : null})), (String) CollectionsKt.minOrThrow((Iterable<Double>) CollectionsKt.listOfNotNull((Object[]) new String[]{str7, seriesEntity7.getTo(), seriesEntity6.getTo(), seriesEntity5 != null ? seriesEntity5.getTo() : null, seriesEntity8 != null ? seriesEntity8.getTo() : null})), seriesEntity7, seriesEntity6, seriesEntity5, seriesEntity8);
                        defaultRaise4.complete();
                        left = new Either.Right(buildAndFilterSeries);
                        List list222 = (List) left.getOrNull();
                        return list222 != null ? CollectionsKt.emptyList() : list222;
                    }
                    int i24 = portfolioDetailViewModel$getSeries$32.I$3;
                    int i25 = portfolioDetailViewModel$getSeries$32.I$2;
                    i13 = portfolioDetailViewModel$getSeries$32.I$1;
                    i14 = portfolioDetailViewModel$getSeries$32.I$0;
                    raise6 = (Raise) portfolioDetailViewModel$getSeries$32.L$9;
                    str10 = (String) portfolioDetailViewModel$getSeries$32.L$8;
                    seriesEntity4 = (SeriesEntity) portfolioDetailViewModel$getSeries$32.L$7;
                    seriesEntity2 = (SeriesEntity) portfolioDetailViewModel$getSeries$32.L$6;
                    str9 = (String) portfolioDetailViewModel$getSeries$32.L$5;
                    Raise raise9 = (Raise) portfolioDetailViewModel$getSeries$32.L$4;
                    DefaultRaise defaultRaise10 = (DefaultRaise) portfolioDetailViewModel$getSeries$32.L$3;
                    i3 = 4;
                    TimeFrame timeFrame5 = (TimeFrame) portfolioDetailViewModel$getSeries$32.L$2;
                    Set<? extends PerformanceType> set6 = (Set) portfolioDetailViewModel$getSeries$32.L$1;
                    PortfolioDefinition portfolioDefinition8 = (PortfolioDefinition) portfolioDetailViewModel$getSeries$32.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        timeFrame3 = timeFrame5;
                        raise5 = raise9;
                        i10 = i24;
                        defaultRaise4 = defaultRaise10;
                        i8 = i25;
                        portfolioHistoricalPerformanceSeries = obj;
                        portfolioDefinition5 = portfolioDefinition8;
                        set3 = set6;
                        int i192 = i10;
                        seriesEntity3 = (SeriesEntity) raise6.bind((Either) portfolioHistoricalPerformanceSeries);
                        i12 = i192;
                        portfolioDefinition4 = portfolioDefinition5;
                        str8 = str10;
                        str7 = str9;
                        raise4 = raise5;
                    } catch (RaiseCancellationException e4) {
                        e = e4;
                        defaultRaise2 = defaultRaise10;
                        defaultRaise2.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        List list2222 = (List) left.getOrNull();
                        if (list2222 != null) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        defaultRaise = defaultRaise10;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                    if (set3.contains(PerformanceType.TimeWeighted)) {
                        UserDataSource userDataSource4 = this.userDataSource;
                        Set<? extends PerformanceType> set7 = set3;
                        String str21 = this.portfolioId;
                        PerformanceSeriesType performanceSeriesType2 = PerformanceSeriesType.TimeWeighted;
                        portfolioDetailViewModel$getSeries$32.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition4);
                        portfolioDetailViewModel$getSeries$32.L$1 = SpillingKt.nullOutSpilledVariable(set7);
                        portfolioDetailViewModel$getSeries$32.L$2 = SpillingKt.nullOutSpilledVariable(timeFrame3);
                        portfolioDetailViewModel$getSeries$32.L$3 = defaultRaise4;
                        portfolioDetailViewModel$getSeries$32.L$4 = SpillingKt.nullOutSpilledVariable(raise4);
                        portfolioDetailViewModel$getSeries$32.L$5 = str7;
                        portfolioDetailViewModel$getSeries$32.L$6 = seriesEntity2;
                        portfolioDetailViewModel$getSeries$32.L$7 = seriesEntity4;
                        portfolioDetailViewModel$getSeries$32.L$8 = seriesEntity3;
                        portfolioDetailViewModel$getSeries$32.L$9 = str8;
                        portfolioDetailViewModel$getSeries$32.L$10 = raise4;
                        portfolioDetailViewModel$getSeries$32.I$0 = i14;
                        portfolioDetailViewModel$getSeries$32.I$1 = i13;
                        portfolioDetailViewModel$getSeries$32.I$2 = i8;
                        portfolioDetailViewModel$getSeries$32.I$3 = i12;
                        portfolioDetailViewModel$getSeries$32.label = i3;
                        obj = userDataSource4.getPortfolioHistoricalPerformanceSeries(str21, performanceSeriesType2, str8, str7, portfolioDetailViewModel$getSeries$32);
                        if (obj != coroutine_suspended) {
                            str11 = str8;
                            str12 = str7;
                            seriesEntity9 = seriesEntity3;
                            seriesEntity6 = seriesEntity4;
                            seriesEntity10 = seriesEntity2;
                            raise7 = raise4;
                            defaultRaise5 = defaultRaise4;
                            SeriesEntity seriesEntity152 = seriesEntity10;
                            seriesEntity5 = seriesEntity9;
                            seriesEntity7 = seriesEntity152;
                            defaultRaise4 = defaultRaise5;
                            str7 = str12;
                            seriesEntity8 = (SeriesEntity) raise7.bind((Either) obj);
                            List<HistorySeries> buildAndFilterSeries2 = isNotAttached.buildAndFilterSeries((String) CollectionsKt.maxOrThrow((Iterable<Double>) CollectionsKt.listOfNotNull((Object[]) new String[]{str11, seriesEntity7.getFrom(), seriesEntity6.getFrom(), seriesEntity5 != null ? seriesEntity5.getFrom() : null, seriesEntity8 != null ? seriesEntity8.getFrom() : null})), (String) CollectionsKt.minOrThrow((Iterable<Double>) CollectionsKt.listOfNotNull((Object[]) new String[]{str7, seriesEntity7.getTo(), seriesEntity6.getTo(), seriesEntity5 != null ? seriesEntity5.getTo() : null, seriesEntity8 != null ? seriesEntity8.getTo() : null})), seriesEntity7, seriesEntity6, seriesEntity5, seriesEntity8);
                            defaultRaise4.complete();
                            left = new Either.Right(buildAndFilterSeries2);
                            List list22222 = (List) left.getOrNull();
                            if (list22222 != null) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    str11 = str8;
                    seriesEntity5 = seriesEntity3;
                    seriesEntity6 = seriesEntity4;
                    seriesEntity7 = seriesEntity2;
                    seriesEntity8 = null;
                    List<HistorySeries> buildAndFilterSeries22 = isNotAttached.buildAndFilterSeries((String) CollectionsKt.maxOrThrow((Iterable<Double>) CollectionsKt.listOfNotNull((Object[]) new String[]{str11, seriesEntity7.getFrom(), seriesEntity6.getFrom(), seriesEntity5 != null ? seriesEntity5.getFrom() : null, seriesEntity8 != null ? seriesEntity8.getFrom() : null})), (String) CollectionsKt.minOrThrow((Iterable<Double>) CollectionsKt.listOfNotNull((Object[]) new String[]{str7, seriesEntity7.getTo(), seriesEntity6.getTo(), seriesEntity5 != null ? seriesEntity5.getTo() : null, seriesEntity8 != null ? seriesEntity8.getTo() : null})), seriesEntity7, seriesEntity6, seriesEntity5, seriesEntity8);
                    defaultRaise4.complete();
                    left = new Either.Right(buildAndFilterSeries22);
                    List list222222 = (List) left.getOrNull();
                    if (list222222 != null) {
                    }
                }
                SeriesEntity seriesEntity16 = (SeriesEntity) raise2.bind((Either) obj);
                UserDataSource userDataSource5 = this.userDataSource;
                PortfolioDefinition portfolioDefinition9 = portfolioDefinition2;
                String str22 = this.portfolioId;
                TimeFrame timeFrame6 = timeFrame2;
                portfolioDetailViewModel$getSeries$32.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition9);
                portfolioDetailViewModel$getSeries$32.L$1 = set2;
                portfolioDetailViewModel$getSeries$32.L$2 = SpillingKt.nullOutSpilledVariable(timeFrame6);
                portfolioDetailViewModel$getSeries$32.L$3 = defaultRaise3;
                portfolioDetailViewModel$getSeries$32.L$4 = raise;
                portfolioDetailViewModel$getSeries$32.L$5 = str4;
                portfolioDetailViewModel$getSeries$32.L$6 = seriesEntity16;
                portfolioDetailViewModel$getSeries$32.L$7 = str3;
                portfolioDetailViewModel$getSeries$32.L$8 = raise;
                portfolioDetailViewModel$getSeries$32.I$0 = i7;
                portfolioDetailViewModel$getSeries$32.I$1 = i6;
                portfolioDetailViewModel$getSeries$32.I$2 = i5;
                portfolioDetailViewModel$getSeries$32.I$3 = i4;
                portfolioDetailViewModel$getSeries$32.label = 2;
                portfolioHistoricalNetContributionSeries = userDataSource5.getPortfolioHistoricalNetContributionSeries(str22, portfolioDetailViewModel$getSeries$32);
                if (portfolioHistoricalNetContributionSeries != coroutine_suspended) {
                    String str23 = str3;
                    i8 = i5;
                    str5 = str23;
                    timeFrame3 = timeFrame6;
                    raise3 = raise;
                    raise4 = raise3;
                    i9 = i6;
                    str6 = str4;
                    defaultRaise4 = defaultRaise3;
                    i10 = i4;
                    set3 = set2;
                    i11 = i7;
                    seriesEntity = seriesEntity16;
                    portfolioDefinition3 = portfolioDefinition9;
                    SeriesEntity seriesEntity122 = (SeriesEntity) raise3.bind((Either) portfolioHistoricalNetContributionSeries);
                    if (set3.contains(PerformanceType.MoneyWeighted)) {
                    }
                }
                return coroutine_suspended;
            }
        }
        portfolioDetailViewModel$getSeries$3 = new PortfolioDetailViewModel$getSeries$3(this, continuation);
        PortfolioDetailViewModel$getSeries$3 portfolioDetailViewModel$getSeries$322 = portfolioDetailViewModel$getSeries$3;
        Object obj2 = portfolioDetailViewModel$getSeries$322.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = portfolioDetailViewModel$getSeries$322.label;
        if (i != 0) {
        }
        SeriesEntity seriesEntity162 = (SeriesEntity) raise2.bind((Either) obj2);
        UserDataSource userDataSource52 = this.userDataSource;
        PortfolioDefinition portfolioDefinition92 = portfolioDefinition2;
        String str222 = this.portfolioId;
        TimeFrame timeFrame62 = timeFrame2;
        portfolioDetailViewModel$getSeries$322.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition92);
        portfolioDetailViewModel$getSeries$322.L$1 = set2;
        portfolioDetailViewModel$getSeries$322.L$2 = SpillingKt.nullOutSpilledVariable(timeFrame62);
        portfolioDetailViewModel$getSeries$322.L$3 = defaultRaise3;
        portfolioDetailViewModel$getSeries$322.L$4 = raise;
        portfolioDetailViewModel$getSeries$322.L$5 = str4;
        portfolioDetailViewModel$getSeries$322.L$6 = seriesEntity162;
        portfolioDetailViewModel$getSeries$322.L$7 = str3;
        portfolioDetailViewModel$getSeries$322.L$8 = raise;
        portfolioDetailViewModel$getSeries$322.I$0 = i7;
        portfolioDetailViewModel$getSeries$322.I$1 = i6;
        portfolioDetailViewModel$getSeries$322.I$2 = i5;
        portfolioDetailViewModel$getSeries$322.I$3 = i4;
        portfolioDetailViewModel$getSeries$322.label = 2;
        portfolioHistoricalNetContributionSeries = userDataSource52.getPortfolioHistoricalNetContributionSeries(str222, portfolioDetailViewModel$getSeries$322);
        if (portfolioHistoricalNetContributionSeries != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getTimeFramedSeriesSinceInception(boolean z, PerformanceType performanceType, PerformanceSeriesPerformanceType performanceSeriesPerformanceType, List<? extends TimeFramedSeriesEntity.Exclusion> list, Continuation<? super TimeFramedSeriesEntity> continuation) {
        PortfolioDetailViewModel$getTimeFramedSeriesSinceInception$1 portfolioDetailViewModel$getTimeFramedSeriesSinceInception$1;
        int i;
        PerformanceSeriesType performanceSeriesType;
        if (continuation instanceof PortfolioDetailViewModel$getTimeFramedSeriesSinceInception$1) {
            portfolioDetailViewModel$getTimeFramedSeriesSinceInception$1 = (PortfolioDetailViewModel$getTimeFramedSeriesSinceInception$1) continuation;
            if ((portfolioDetailViewModel$getTimeFramedSeriesSinceInception$1.label & Integer.MIN_VALUE) != 0) {
                portfolioDetailViewModel$getTimeFramedSeriesSinceInception$1.label -= Integer.MIN_VALUE;
                PortfolioDetailViewModel$getTimeFramedSeriesSinceInception$1 portfolioDetailViewModel$getTimeFramedSeriesSinceInception$12 = portfolioDetailViewModel$getTimeFramedSeriesSinceInception$1;
                Object obj = portfolioDetailViewModel$getTimeFramedSeriesSinceInception$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = portfolioDetailViewModel$getTimeFramedSeriesSinceInception$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!z || performanceType == null) {
                        return null;
                    }
                    UserDataSource userDataSource = this.userDataSource;
                    String str = this.portfolioId;
                    int i2 = WhenMappings.$EnumSwitchMapping$1[performanceType.ordinal()];
                    if (i2 == 1) {
                        performanceSeriesType = PerformanceSeriesType.MoneyWeighted;
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        performanceSeriesType = PerformanceSeriesType.TimeWeighted;
                    }
                    portfolioDetailViewModel$getTimeFramedSeriesSinceInception$12.L$0 = SpillingKt.nullOutSpilledVariable(performanceType);
                    portfolioDetailViewModel$getTimeFramedSeriesSinceInception$12.L$1 = SpillingKt.nullOutSpilledVariable(performanceSeriesPerformanceType);
                    portfolioDetailViewModel$getTimeFramedSeriesSinceInception$12.L$2 = SpillingKt.nullOutSpilledVariable(list);
                    portfolioDetailViewModel$getTimeFramedSeriesSinceInception$12.Z$0 = z;
                    portfolioDetailViewModel$getTimeFramedSeriesSinceInception$12.label = 1;
                    obj = userDataSource.getPortfolioHistoricalPerformanceTimeFramedSeries(str, performanceSeriesType, performanceSeriesPerformanceType, null, list, portfolioDetailViewModel$getTimeFramedSeriesSinceInception$12);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z2 = portfolioDetailViewModel$getTimeFramedSeriesSinceInception$12.Z$0;
                    ResultKt.throwOnFailure(obj);
                }
                return (TimeFramedSeriesEntity) ((Either) obj).getOrNull();
            }
        }
        portfolioDetailViewModel$getTimeFramedSeriesSinceInception$1 = new PortfolioDetailViewModel$getTimeFramedSeriesSinceInception$1(this, continuation);
        PortfolioDetailViewModel$getTimeFramedSeriesSinceInception$1 portfolioDetailViewModel$getTimeFramedSeriesSinceInception$122 = portfolioDetailViewModel$getTimeFramedSeriesSinceInception$1;
        Object obj2 = portfolioDetailViewModel$getTimeFramedSeriesSinceInception$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = portfolioDetailViewModel$getTimeFramedSeriesSinceInception$122.label;
        if (i != 0) {
        }
        return (TimeFramedSeriesEntity) ((Either) obj2).getOrNull();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object getTimeFramedSeriesSinceInception$default(PortfolioDetailViewModel portfolioDetailViewModel, boolean z, PerformanceType performanceType, PerformanceSeriesPerformanceType performanceSeriesPerformanceType, List list, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            list = null;
        }
        return portfolioDetailViewModel.getTimeFramedSeriesSinceInception(z, performanceType, performanceSeriesPerformanceType, list, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getBenchmarks(AccountProductEntity accountProductEntity, com.moneyfarm.domain.entities.portfolio.Currency currency, Continuation<? super List<BenchmarkEntity>> continuation) {
        PortfolioDetailViewModel$getBenchmarks$1 portfolioDetailViewModel$getBenchmarks$1;
        int i;
        Product product;
        if (continuation instanceof PortfolioDetailViewModel$getBenchmarks$1) {
            portfolioDetailViewModel$getBenchmarks$1 = (PortfolioDetailViewModel$getBenchmarks$1) continuation;
            if ((portfolioDetailViewModel$getBenchmarks$1.label & Integer.MIN_VALUE) != 0) {
                portfolioDetailViewModel$getBenchmarks$1.label -= Integer.MIN_VALUE;
                Object obj = portfolioDetailViewModel$getBenchmarks$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = portfolioDetailViewModel$getBenchmarks$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    ProductMapper productMapper = this.productMapper;
                    String id = accountProductEntity.getId();
                    Product[] values = Product.values();
                    int length = values.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            product = null;
                            break;
                        }
                        product = values[i2];
                        Product product2 = product;
                        if (id != null && StringsKt.equals(id, product2.getKey(), true)) {
                            break;
                        }
                        i2++;
                    }
                    List<? extends ProductEntity> listOfNotNull = CollectionsKt.listOfNotNull(productMapper.mapFrom(product));
                    portfolioDetailViewModel$getBenchmarks$1.L$0 = SpillingKt.nullOutSpilledVariable(accountProductEntity);
                    portfolioDetailViewModel$getBenchmarks$1.L$1 = SpillingKt.nullOutSpilledVariable(currency);
                    portfolioDetailViewModel$getBenchmarks$1.label = 1;
                    obj = userDataSource.getBenchmarks(listOfNotNull, currency, portfolioDetailViewModel$getBenchmarks$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((Either) obj).getOrNull();
            }
        }
        portfolioDetailViewModel$getBenchmarks$1 = new PortfolioDetailViewModel$getBenchmarks$1(this, continuation);
        Object obj2 = portfolioDetailViewModel$getBenchmarks$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = portfolioDetailViewModel$getBenchmarks$1.label;
        if (i != 0) {
        }
        return ((Either) obj2).getOrNull();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getBenchmarkHistoricalPerformance(String str, Continuation<? super Either<? extends MfErrorEntity, BenchmarkPerformanceHistoryEntity>> continuation) {
        return this.userDataSource.getBenchmarkHistoricalPerformance(str, BenchmarkPerformanceHistoryEntity.TimeFrameSize.Year, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchBenchmark(String code) {
        AbsPortfolioViewHolderModel value = getMPortfolioChartLiveData().getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
        PortfolioChartViewHolderModel portfolioChartViewHolderModel = (PortfolioChartViewHolderModel) value;
        getMPortfolioChartLiveData().setValue(PortfolioChartViewHolderModel.cloneWithParams$default(portfolioChartViewHolderModel, null, null, null, null, PerformanceBenchmarkComparisonData.copy$default(portfolioChartViewHolderModel.getPerformanceBenchmarkComparisonData(), null, null, null, null, null, MapsKt.plus(portfolioChartViewHolderModel.getPerformanceBenchmarkComparisonData().getBenchmarkPerformanceHistory(), TuplesKt.to(code, PerformanceBenchmarkComparisonData.BenchmarkData.Loading.INSTANCE)), null, null, 223, null), null, false, b.o, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PortfolioDetailViewModel$fetchBenchmark$2(this, code, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getHistoricalAnnualizedPerformances(PortfolioDefinition portfolioDefinition, boolean z, PerformanceType performanceType, Continuation<? super List<HistoricalAnnualizedPerformanceEntity>> continuation) {
        PortfolioDetailViewModel$getHistoricalAnnualizedPerformances$1 portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1;
        int i;
        List list;
        int monthsBetween;
        PerformanceTypeEntity performanceTypeEntity;
        List list2;
        if (continuation instanceof PortfolioDetailViewModel$getHistoricalAnnualizedPerformances$1) {
            portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1 = (PortfolioDetailViewModel$getHistoricalAnnualizedPerformances$1) continuation;
            if ((portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.label & Integer.MIN_VALUE) != 0) {
                portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.label -= Integer.MIN_VALUE;
                Object obj = portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.label;
                list = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (z && performanceType != null && (monthsBetween = MfTimeUtil.INSTANCE.getMonthsBetween(MfStringUtils.INSTANCE.parseServerDate(portfolioDefinition.getFirstInvestmentOn()), Calendar.getInstance().getTime())) >= 12) {
                        UserDataSource userDataSource = this.userDataSource;
                        String id = portfolioDefinition.getId();
                        int i2 = WhenMappings.$EnumSwitchMapping$1[performanceType.ordinal()];
                        if (i2 == 1) {
                            performanceTypeEntity = PerformanceTypeEntity.MoneyWeighted;
                        } else {
                            if (i2 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            performanceTypeEntity = PerformanceTypeEntity.TimeWeighted;
                        }
                        List createListBuilder = CollectionsKt.createListBuilder();
                        createListBuilder.add(HistoricalAnnualizedPerformanceEntity.Period.All.INSTANCE);
                        createListBuilder.add(new HistoricalAnnualizedPerformanceEntity.Period.Years(1));
                        if (monthsBetween >= 60) {
                            createListBuilder.add(new HistoricalAnnualizedPerformanceEntity.Period.Years(5));
                        }
                        Unit unit = Unit.INSTANCE;
                        List<? extends HistoricalAnnualizedPerformanceEntity.Period> build = CollectionsKt.build(createListBuilder);
                        portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                        portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.L$1 = SpillingKt.nullOutSpilledVariable(performanceType);
                        portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.Z$0 = z;
                        portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.I$0 = monthsBetween;
                        portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.label = 1;
                        obj = userDataSource.getPortfolioHistoricalAnnualizedPerformances(id, performanceTypeEntity, build, portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return list == null ? CollectionsKt.emptyList() : list;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.I$0;
                boolean z2 = portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.Z$0;
                ResultKt.throwOnFailure(obj);
                list2 = (List) ((Either) obj).getOrNull();
                if (list2 != null) {
                    list = CollectionsKt.sortedWith(list2, new Comparator() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$getHistoricalAnnualizedPerformances$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((HistoricalAnnualizedPerformanceEntity) t).getPeriod().getKey(), ((HistoricalAnnualizedPerformanceEntity) t2).getPeriod().getKey());
                        }
                    });
                }
                if (list == null) {
                }
            }
        }
        portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1 = new PortfolioDetailViewModel$getHistoricalAnnualizedPerformances$1(this, continuation);
        Object obj2 = portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = portfolioDetailViewModel$getHistoricalAnnualizedPerformances$1.label;
        list = null;
        if (i != 0) {
        }
        list2 = (List) ((Either) obj2).getOrNull();
        if (list2 != null) {
        }
        if (list == null) {
        }
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate, com.moneyfarm.sections.portfolio.PortfolioXODetailDelegate
    public void showInfoBottomSheet(String title, String markdown) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        MfViewModel.showBottomSheet$default(this, title, markdown, 0, null, null, MfViewModel.BottomSheetUI.Type.WrapContent, null, null, 220, null);
    }

    public final void showCustomInfoBottomSheet(ComposeBottomSheetCollector.UIContent content) {
        if (content != null) {
            showComposeBottomSheet(content);
        } else {
            hideComposeBottomSheet();
        }
    }

    @Override // com.moneyfarm.sections.portfolio.PortfolioDetailDelegate
    public void reloadSippTransfers() {
        AccountProductEntity product;
        AccountProductEntity product2;
        AccountEntity accountEntity = this.mAccount;
        ProductEntity productEntity = null;
        if (((accountEntity == null || (product2 = accountEntity.getProduct()) == null) ? null : DomainmodelExtensionsKt.toProductEntity(product2)) != ProductEntity.SIPPDiscretionaryV2) {
            AccountEntity accountEntity2 = this.mAccount;
            if (accountEntity2 != null && (product = accountEntity2.getProduct()) != null) {
                productEntity = DomainmodelExtensionsKt.toProductEntity(product);
            }
            if (productEntity != ProductEntity.SIPPDiscretionaryV2FAD) {
                return;
            }
        }
        this.mPortfolioSippTransferLiveData.postValue(new PortfolioSippTransfersViewHolderModel(ViewHolderState.READY, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit reloadSippTransfers$lambda$142;
                reloadSippTransfers$lambda$142 = PortfolioDetailViewModel.reloadSippTransfers$lambda$142(PortfolioDetailViewModel.this);
                return reloadSippTransfers$lambda$142;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reloadSippTransfers$lambda$142(PortfolioDetailViewModel portfolioDetailViewModel) {
        portfolioDetailViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToFundingDetailsSection(FundingDetailsActivity.Section.Transfers));
        return Unit.INSTANCE;
    }

    public final void onAction(UiModelCta.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof PortfolioDetailAction)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        PortfolioDetailAction portfolioDetailAction = (PortfolioDetailAction) action;
        if (portfolioDetailAction instanceof PortfolioDetailAction.NavigateToRecommendationReview) {
            this.trackers.trackEvent(new TrackableEvent.PortfolioDetailsSuitabilityCtaSelected());
            getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToRecommendationReview(this.portfolioId));
        } else if (portfolioDetailAction instanceof PortfolioDetailAction.NavigateToSuitability) {
            PortfolioDetailAction.NavigateToSuitability navigateToSuitability = (PortfolioDetailAction.NavigateToSuitability) action;
            getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToSuitability(navigateToSuitability.getToolbarTitle(), navigateToSuitability.getTitle(), MfSSmithersKey.INSTANCE.m17286getSustainabilityPreferencesIntroductionMarkdownJxLJQgU(), navigateToSuitability.getYears(), navigateToSuitability.m20244getListHeader2ABpdfo(), navigateToSuitability.getListItems(), navigateToSuitability.m20243getListFooter2ABpdfo(), MfSSmithersKey.INSTANCE.m17285getSustainabilityPreferencesFooterReviewSuggestionJxLJQgU(), MfSSmithersKey.INSTANCE.m17279getSustainabilityPreferencesCtaReviewProfileJxLJQgU(), null));
        } else {
            if (!(portfolioDetailAction instanceof PortfolioDetailAction.NavigateToValueBreakdown)) {
                throw new NoWhenBranchMatchedException();
            }
            NavigationFlow<PortfolioDetailRoute> navigationFlow = this.navigationFlow;
            if (navigationFlow != null) {
                NavigationFlow.goToRoute$default(navigationFlow, PortfolioDetailRoute.ValueBreakdown.INSTANCE, null, 2, null);
            }
        }
    }

    /* compiled from: PortfolioDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "NavigateToRecommendationReview", "NavigateToSuitability", "NavigateToValueBreakdown", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction$NavigateToRecommendationReview;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction$NavigateToSuitability;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction$NavigateToValueBreakdown;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface PortfolioDetailAction extends UiModelCta.Action {

        /* compiled from: PortfolioDetailViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction$NavigateToRecommendationReview;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NavigateToRecommendationReview implements PortfolioDetailAction {
            public static final int $stable = 0;
            public static final NavigateToRecommendationReview INSTANCE = new NavigateToRecommendationReview();
            public static final Parcelable.Creator<NavigateToRecommendationReview> CREATOR = new Creator();

            /* compiled from: PortfolioDetailViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<NavigateToRecommendationReview> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToRecommendationReview createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return NavigateToRecommendationReview.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToRecommendationReview[] newArray(int i) {
                    return new NavigateToRecommendationReview[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NavigateToRecommendationReview)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -807676450;
            }

            public String toString() {
                return "NavigateToRecommendationReview";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private NavigateToRecommendationReview() {
            }
        }

        /* compiled from: PortfolioDetailViewModel.kt */
        @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b0\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0011J\u001b\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b0\nHÆ\u0003J\u0012\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\"\u0010\u0011Jd\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b0\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0006\u0010&\u001a\u00020'J\u0013\u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020'HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0016\u0010\u0011R#\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001a\u0010\u0011¨\u00062"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction$NavigateToSuitability;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;", "toolbarTitle", "", "title", "years", "", "listHeader", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "listItems", "", "Lkotlin/Pair;", "", "listFooter", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getToolbarTitle", "()Ljava/lang/String;", "getTitle", "getYears", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getListHeader-2ABpdfo", "Ljava/lang/String;", "getListItems", "()Ljava/util/List;", "getListFooter-2ABpdfo", "component1", "component2", "component3", "component4", "component4-2ABpdfo", "component5", "component6", "component6-2ABpdfo", "copy", "copy-8xM7v80", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction$NavigateToSuitability;", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NavigateToSuitability implements PortfolioDetailAction {
            public static final int $stable = 8;
            public static final Parcelable.Creator<NavigateToSuitability> CREATOR = new Creator();
            private final String listFooter;
            private final String listHeader;
            private final List<Pair<Boolean, MfSSmithersKey>> listItems;
            private final String title;
            private final String toolbarTitle;
            private final Long years;

            /* compiled from: PortfolioDetailViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<NavigateToSuitability> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToSuitability createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    String readString = parcel.readString();
                    String readString2 = parcel.readString();
                    Long valueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
                    MfSSmithersKey mfSSmithersKey = (MfSSmithersKey) parcel.readParcelable(NavigateToSuitability.class.getClassLoader());
                    String m12710unboximpl = mfSSmithersKey != null ? mfSSmithersKey.m12710unboximpl() : null;
                    int readInt = parcel.readInt();
                    ArrayList arrayList = new ArrayList(readInt);
                    for (int i = 0; i != readInt; i++) {
                        arrayList.add(parcel.readSerializable());
                    }
                    ArrayList arrayList2 = arrayList;
                    MfSSmithersKey mfSSmithersKey2 = (MfSSmithersKey) parcel.readParcelable(NavigateToSuitability.class.getClassLoader());
                    return new NavigateToSuitability(readString, readString2, valueOf, m12710unboximpl, arrayList2, mfSSmithersKey2 != null ? mfSSmithersKey2.m12710unboximpl() : null, null);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToSuitability[] newArray(int i) {
                    return new NavigateToSuitability[i];
                }
            }

            public /* synthetic */ NavigateToSuitability(String str, String str2, Long l, String str3, List list, String str4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, l, str3, list, str4);
            }

            /* renamed from: copy-8xM7v80$default, reason: not valid java name */
            public static /* synthetic */ NavigateToSuitability m20239copy8xM7v80$default(NavigateToSuitability navigateToSuitability, String str, String str2, Long l, String str3, List list, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = navigateToSuitability.toolbarTitle;
                }
                if ((i & 2) != 0) {
                    str2 = navigateToSuitability.title;
                }
                if ((i & 4) != 0) {
                    l = navigateToSuitability.years;
                }
                if ((i & 8) != 0) {
                    str3 = navigateToSuitability.listHeader;
                }
                if ((i & 16) != 0) {
                    list = navigateToSuitability.listItems;
                }
                if ((i & 32) != 0) {
                    str4 = navigateToSuitability.listFooter;
                }
                List list2 = list;
                String str5 = str4;
                return navigateToSuitability.m20242copy8xM7v80(str, str2, l, str3, list2, str5);
            }

            /* renamed from: component1, reason: from getter */
            public final String getToolbarTitle() {
                return this.toolbarTitle;
            }

            /* renamed from: component2, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component3, reason: from getter */
            public final Long getYears() {
                return this.years;
            }

            /* renamed from: component4-2ABpdfo, reason: not valid java name and from getter */
            public final String getListHeader() {
                return this.listHeader;
            }

            public final List<Pair<Boolean, MfSSmithersKey>> component5() {
                return this.listItems;
            }

            /* renamed from: component6-2ABpdfo, reason: not valid java name and from getter */
            public final String getListFooter() {
                return this.listFooter;
            }

            /* renamed from: copy-8xM7v80, reason: not valid java name */
            public final NavigateToSuitability m20242copy8xM7v80(String toolbarTitle, String title, Long years, String listHeader, List<Pair<Boolean, MfSSmithersKey>> listItems, String listFooter) {
                Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(listItems, "listItems");
                return new NavigateToSuitability(toolbarTitle, title, years, listHeader, listItems, listFooter, null);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                boolean m12706equalsimpl0;
                boolean m12706equalsimpl02;
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NavigateToSuitability)) {
                    return false;
                }
                NavigateToSuitability navigateToSuitability = (NavigateToSuitability) other;
                if (!Intrinsics.areEqual(this.toolbarTitle, navigateToSuitability.toolbarTitle) || !Intrinsics.areEqual(this.title, navigateToSuitability.title) || !Intrinsics.areEqual(this.years, navigateToSuitability.years)) {
                    return false;
                }
                String str = this.listHeader;
                String str2 = navigateToSuitability.listHeader;
                if (str == null) {
                    if (str2 == null) {
                        m12706equalsimpl0 = true;
                    }
                    m12706equalsimpl0 = false;
                } else {
                    if (str2 != null) {
                        m12706equalsimpl0 = MfSSmithersKey.m12706equalsimpl0(str, str2);
                    }
                    m12706equalsimpl0 = false;
                }
                if (!m12706equalsimpl0 || !Intrinsics.areEqual(this.listItems, navigateToSuitability.listItems)) {
                    return false;
                }
                String str3 = this.listFooter;
                String str4 = navigateToSuitability.listFooter;
                if (str3 == null) {
                    if (str4 == null) {
                        m12706equalsimpl02 = true;
                    }
                    m12706equalsimpl02 = false;
                } else {
                    if (str4 != null) {
                        m12706equalsimpl02 = MfSSmithersKey.m12706equalsimpl0(str3, str4);
                    }
                    m12706equalsimpl02 = false;
                }
                return m12706equalsimpl02;
            }

            public int hashCode() {
                int hashCode = ((this.toolbarTitle.hashCode() * 31) + this.title.hashCode()) * 31;
                Long l = this.years;
                int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
                String str = this.listHeader;
                int m12707hashCodeimpl = (((hashCode2 + (str == null ? 0 : MfSSmithersKey.m12707hashCodeimpl(str))) * 31) + this.listItems.hashCode()) * 31;
                String str2 = this.listFooter;
                return m12707hashCodeimpl + (str2 != null ? MfSSmithersKey.m12707hashCodeimpl(str2) : 0);
            }

            public String toString() {
                String str = this.toolbarTitle;
                String str2 = this.title;
                Long l = this.years;
                String str3 = this.listHeader;
                String str4 = AbstractJsonLexerKt.NULL;
                String m12708toStringimpl = str3 == null ? AbstractJsonLexerKt.NULL : MfSSmithersKey.m12708toStringimpl(str3);
                List<Pair<Boolean, MfSSmithersKey>> list = this.listItems;
                String str5 = this.listFooter;
                if (str5 != null) {
                    str4 = MfSSmithersKey.m12708toStringimpl(str5);
                }
                return "NavigateToSuitability(toolbarTitle=" + str + ", title=" + str2 + ", years=" + l + ", listHeader=" + m12708toStringimpl + ", listItems=" + list + ", listFooter=" + str4 + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.toolbarTitle);
                dest.writeString(this.title);
                Long l = this.years;
                if (l == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeLong(l.longValue());
                }
                String str = this.listHeader;
                dest.writeParcelable(str != null ? MfSSmithersKey.m12702boximpl(str) : null, flags);
                List<Pair<Boolean, MfSSmithersKey>> list = this.listItems;
                dest.writeInt(list.size());
                Iterator<Pair<Boolean, MfSSmithersKey>> it = list.iterator();
                while (it.hasNext()) {
                    dest.writeSerializable(it.next());
                }
                String str2 = this.listFooter;
                dest.writeParcelable(str2 != null ? MfSSmithersKey.m12702boximpl(str2) : null, flags);
            }

            private NavigateToSuitability(String toolbarTitle, String title, Long l, String str, List<Pair<Boolean, MfSSmithersKey>> listItems, String str2) {
                Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(listItems, "listItems");
                this.toolbarTitle = toolbarTitle;
                this.title = title;
                this.years = l;
                this.listHeader = str;
                this.listItems = listItems;
                this.listFooter = str2;
            }

            public final String getToolbarTitle() {
                return this.toolbarTitle;
            }

            public final String getTitle() {
                return this.title;
            }

            public final Long getYears() {
                return this.years;
            }

            /* renamed from: getListHeader-2ABpdfo, reason: not valid java name */
            public final String m20244getListHeader2ABpdfo() {
                return this.listHeader;
            }

            public final List<Pair<Boolean, MfSSmithersKey>> getListItems() {
                return this.listItems;
            }

            /* renamed from: getListFooter-2ABpdfo, reason: not valid java name */
            public final String m20243getListFooter2ABpdfo() {
                return this.listFooter;
            }
        }

        /* compiled from: PortfolioDetailViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction$NavigateToValueBreakdown;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NavigateToValueBreakdown implements PortfolioDetailAction {
            public static final int $stable = 0;
            public static final NavigateToValueBreakdown INSTANCE = new NavigateToValueBreakdown();
            public static final Parcelable.Creator<NavigateToValueBreakdown> CREATOR = new Creator();

            /* compiled from: PortfolioDetailViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<NavigateToValueBreakdown> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToValueBreakdown createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return NavigateToValueBreakdown.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToValueBreakdown[] newArray(int i) {
                    return new NavigateToValueBreakdown[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NavigateToValueBreakdown)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1710654755;
            }

            public String toString() {
                return "NavigateToValueBreakdown";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private NavigateToValueBreakdown() {
            }
        }
    }

    public static /* synthetic */ StatusData.Item toStatusDataItem$default(PortfolioDetailViewModel portfolioDetailViewModel, ProductEntity productEntity, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            str = null;
        }
        return portfolioDetailViewModel.toStatusDataItem(productEntity, i, i2, str);
    }

    public final StatusData.Item toStatusDataItem(ProductEntity productEntity, int i, int i2, String str) {
        String m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU;
        Intrinsics.checkNotNullParameter(productEntity, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$5[productEntity.ordinal()]) {
            case 1:
                m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU = MfSSmithersKey.INSTANCE.m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU();
                break;
            case 2:
                m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU = MfSSmithersKey.INSTANCE.m15841getPortfolioProductLabelGiaDiscretionaryJxLJQgU();
                break;
            case 3:
                m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU = MfSSmithersKey.INSTANCE.m15842getPortfolioProductLabelIsaCashJxLJQgU();
                break;
            case 4:
                m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU = MfSSmithersKey.INSTANCE.m15843getPortfolioProductLabelIsaDiscretionaryJxLJQgU();
                break;
            case 5:
                m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU = MfSSmithersKey.INSTANCE.m15844getPortfolioProductLabelJisaDiscretionaryJxLJQgU();
                break;
            case 6:
                m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU = MfSSmithersKey.INSTANCE.m15848getPortfolioProductLabelPipDiscretionaryJxLJQgU();
                break;
            case 7:
                m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU = MfSSmithersKey.INSTANCE.m15849getPortfolioProductLabelSippDiscretionaryJxLJQgU();
                break;
            case 8:
                m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU = MfSSmithersKey.INSTANCE.m15850getPortfolioProductLabelSippDiscretionaryV2JxLJQgU();
                break;
            case 9:
                m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU = MfSSmithersKey.INSTANCE.m15851getPortfolioProductLabelSippDiscretionaryV2FadJxLJQgU();
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU = null;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU == null) {
            return null;
        }
        if (str == null) {
            str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15852getPortfolioProductRiskLevelJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Level.INSTANCE, i), new MfSParam((MfSParam.Key) MfSParam.Key.Total.INSTANCE, i2));
        }
        return new StatusData.Item(str, MfS.INSTANCE.m12700smithersCeaDx_A(m15840getPortfolioProductLabelGiaAdvisoryJxLJQgU, new MfSParam[0]), null, 4, null);
    }

    public final StatusData.Item toStatusDataItem(InvestmentStyleEntity investmentStyleEntity) {
        String m15836getPortfolioProductInvestmentStyleCashJxLJQgU;
        Intrinsics.checkNotNullParameter(investmentStyleEntity, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$3[investmentStyleEntity.ordinal()]) {
            case 1:
                m15836getPortfolioProductInvestmentStyleCashJxLJQgU = MfSSmithersKey.INSTANCE.m15836getPortfolioProductInvestmentStyleCashJxLJQgU();
                break;
            case 2:
                m15836getPortfolioProductInvestmentStyleCashJxLJQgU = MfSSmithersKey.INSTANCE.m15838getPortfolioProductInvestmentStyleEsgJxLJQgU();
                break;
            case 3:
                m15836getPortfolioProductInvestmentStyleCashJxLJQgU = MfSSmithersKey.INSTANCE.m15837getPortfolioProductInvestmentStyleClassicJxLJQgU();
                break;
            case 4:
            case 5:
            case 6:
                m15836getPortfolioProductInvestmentStyleCashJxLJQgU = null;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (m15836getPortfolioProductInvestmentStyleCashJxLJQgU != null) {
            return new StatusData.Item(MfS.INSTANCE.m12700smithersCeaDx_A(m15836getPortfolioProductInvestmentStyleCashJxLJQgU, new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15839getPortfolioProductInvestmentStyleLabelJxLJQgU(), new MfSParam[0]), null, 4, null);
        }
        return null;
    }

    public final StatusData.Item toStatusDataItem(InvestmentAllocationEntity investmentAllocationEntity) {
        String m15833getPortfolioProductInvestmentAllocationFixedJxLJQgU;
        Intrinsics.checkNotNullParameter(investmentAllocationEntity, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$6[investmentAllocationEntity.ordinal()];
        if (i == 1) {
            m15833getPortfolioProductInvestmentAllocationFixedJxLJQgU = MfSSmithersKey.INSTANCE.m15833getPortfolioProductInvestmentAllocationFixedJxLJQgU();
        } else if (i == 2) {
            m15833getPortfolioProductInvestmentAllocationFixedJxLJQgU = MfSSmithersKey.INSTANCE.m15835getPortfolioProductInvestmentAllocationManagedJxLJQgU();
        } else {
            if (i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            m15833getPortfolioProductInvestmentAllocationFixedJxLJQgU = null;
        }
        if (m15833getPortfolioProductInvestmentAllocationFixedJxLJQgU != null) {
            return new StatusData.Item(MfS.INSTANCE.m12700smithersCeaDx_A(m15833getPortfolioProductInvestmentAllocationFixedJxLJQgU, new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15834getPortfolioProductInvestmentAllocationLabelJxLJQgU(), new MfSParam[0]), null, 4, null);
        }
        return null;
    }

    public final Integer mapPipRiskLevel(String modelPortfolioId) {
        Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
        String str = modelPortfolioId;
        if (new Regex("^moneyfarm-esg-it-r2-c\\d$").matches(str)) {
            return 1;
        }
        if (new Regex("^moneyfarm-esg-it-r3-c\\d$").matches(str)) {
            return 2;
        }
        if (new Regex("^moneyfarm-esg-it-r4-c\\d$").matches(str)) {
            return 3;
        }
        if (new Regex("^moneyfarm-esg-it-r5-c\\d$").matches(str)) {
            return 4;
        }
        if (new Regex("^moneyfarm-esg-it-r6-c\\d$").matches(str)) {
            return 5;
        }
        if (!new Regex("^moneyfarm-esg-it-r7-c\\d$").matches(str) && !new Regex("^moneyfarm-esg-it-r6-c\\d-equity80$").matches(str)) {
            return new Regex("^moneyfarm-esg-it-r7-c\\d-equity100$").matches(str) ? 7 : null;
        }
        return 6;
    }

    public final String getPipStatusDataLabel(PortfolioEntity.Recommendation recommendation) {
        Intrinsics.checkNotNullParameter(recommendation, "<this>");
        Integer mapPipRiskLevel = mapPipRiskLevel(recommendation.getModelPortfolioId());
        if (mapPipRiskLevel == null) {
            return null;
        }
        int intValue = mapPipRiskLevel.intValue();
        return MfS.INSTANCE.smithers("portfolio.product.label.pip-discretionary.mf0" + intValue, new MfSParam[0]);
    }
}
