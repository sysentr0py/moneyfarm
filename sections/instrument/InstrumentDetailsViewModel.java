package com.moneyfarm.sections.instrument;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.None;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.adjust.sdk.Constants;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.fees.PromoFreeCashbackMapper;
import com.moneyfarm.core.interactors.fees.PromoFreeFeesUseCase;
import com.moneyfarm.core.interactors.trading.CanTradeFxInstrumentUseCase;
import com.moneyfarm.core.interactors.trading.EtnAppropriateness;
import com.moneyfarm.core.interactors.trading.GeneratePotentialOfPacChartUseCase;
import com.moneyfarm.core.interactors.trading.GetEtnAppropriatenessUseCase;
import com.moneyfarm.core.interactors.trading.InstrumentDetailsUseCase;
import com.moneyfarm.core.utils.ChartUtils;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.legacy.Country;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionSortFieldEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentComponentWeightEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.fees.GiaXoFees;
import com.moneyfarm.domain.fees.IsaXoFees;
import com.moneyfarm.domain.interactor.instrument.GetFxRateUseCase;
import com.moneyfarm.domain.interactor.instrument.GetFxRateUseCaseRequest;
import com.moneyfarm.domain.interactor.portfolio.FindXOProductPortfolioUseCase;
import com.moneyfarm.domain.interactor.recurringOrder.AssetTypeRecurringPlanSupportUseCase;
import com.moneyfarm.domain.interactor.trading.ShouldShowEtnAlertUseCase;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.composables.models.IbbotsonChartData;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase;
import com.moneyfarm.sections.instrument.BottomSheetAction;
import com.moneyfarm.sections.instrument.InfoAlert;
import com.moneyfarm.sections.instrument.InstrumentDetailScreenAction;
import com.moneyfarm.sections.instrument.InstrumentDetailState;
import com.moneyfarm.sections.instrument.SectionInstrumentDetail;
import com.moneyfarm.sections.instrument.composable.BottomSheetEffect;
import com.moneyfarm.sections.instrument.composable.atoms.InfoBoxItemModel;
import com.moneyfarm.sections.instrument.composable.atoms.SegmentedInformationModel;
import com.moneyfarm.sections.instrument.extensions.DetailedInstrumentEntityExtKt;
import com.moneyfarm.sections.instrument.extensions.TimeFrameExtKt;
import com.moneyfarm.sections.instrument.model.DetailsInstrumentUIModel;
import com.moneyfarm.sections.instrument.model.HistoriesUIModel;
import com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs;
import com.moneyfarm.sections.instrument.model.InstrumentInsight;
import com.moneyfarm.sections.instrument.model.InstrumentInsightType;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.model.MarketStatus;
import com.moneyfarm.sections.instrument.trading.model.UIMarketStatus;
import com.moneyfarm.ui.common.PerformanceLinearChartView;
import com.moneyfarm.ui.models.NotificationUiModel;
import com.moneyfarm.ui.models.TimeFrame;
import com.moneyfarm.ui.models.TimeFrameType;
import com.moneyfarm.utils.MfTimeUtil;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: InstrumentDetailsViewModel.kt */
@Metadata(d1 = {"\u0000¼\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 ÷\u00012\u00020\u0001:\u0002÷\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0006\u0010T\u001a\u00020UJ\u0006\u0010V\u001a\u00020UJ\u000e\u0010W\u001a\u00020UH\u0082@¢\u0006\u0002\u0010XJ\u0010\u0010Y\u001a\u00020U2\u0006\u0010Z\u001a\u00020FH\u0002J6\u0010[\u001a\u00020U2\u001e\u0010\\\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010B\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020D0Aj\u0002`E2\u0006\u0010]\u001a\u00020FH\u0082@¢\u0006\u0002\u0010^J\b\u0010_\u001a\u00020UH\u0014J\u001a\u0010`\u001a\u0004\u0018\u00010a2\b\u0010b\u001a\u0004\u0018\u00010cH\u0082@¢\u0006\u0002\u0010dJ\u0012\u0010e\u001a\u0004\u0018\u00010f2\b\u0010b\u001a\u0004\u0018\u00010cJ\u001e\u0010g\u001a\u00020h2\u0006\u0010]\u001a\u00020F2\u0006\u0010i\u001a\u00020CH\u0082@¢\u0006\u0002\u0010jJ\n\u0010k\u001a\u0004\u0018\u00010lH\u0002J\n\u0010m\u001a\u0004\u0018\u00010lH\u0002J\n\u0010n\u001a\u0004\u0018\u00010oH\u0002J(\u0010p\u001a\u00020q2\b\u0010r\u001a\u0004\u0018\u00010B2\u0006\u0010i\u001a\u00020C2\u0006\u0010]\u001a\u00020FH\u0082@¢\u0006\u0002\u0010sJ\u0019\u0010t\u001a\u0004\u0018\u00010u2\u0006\u0010Z\u001a\u00020FH\u0002¢\u0006\u0004\bv\u0010wJ(\u0010x\u001a\u0004\u0018\u00010y2\u0006\u0010z\u001a\u00020f2\u0006\u0010r\u001a\u00020B2\u0006\u0010Z\u001a\u00020FH\u0082@¢\u0006\u0002\u0010{J\u0014\u0010|\u001a\u0004\u0018\u00010}2\b\u0010~\u001a\u0004\u0018\u00010\u007fH\u0002J\u001f\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u00012\u0007\u0010\u0082\u0001\u001a\u00020D2\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0002J\u0016\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u00012\b\u0010~\u001a\u0004\u0018\u00010\u007fH\u0002J\u0016\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u00012\b\u0010b\u001a\u0004\u0018\u00010cH\u0002J(\u0010\u0089\u0001\u001a\u0011\u0012\n\u0012\b0\u008b\u0001j\u0003`\u008c\u0001\u0018\u00010\u008a\u00012\u0006\u0010b\u001a\u00020c2\u0006\u0010~\u001a\u00020\u007fH\u0002J&\u0010\u008d\u0001\u001a\u000f\u0012\n\u0012\b0\u008b\u0001j\u0003`\u008c\u00010\u008a\u00012\u0006\u0010b\u001a\u00020c2\u0006\u0010~\u001a\u00020\u007fH\u0002J\u0015\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0007\u0010\u0090\u0001\u001a\u00020FH\u0002J\u001e\u0010\u0091\u0001\u001a\u000f\u0012\n\u0012\b0\u008b\u0001j\u0003`\u008c\u00010\u008a\u00012\u0006\u0010b\u001a\u00020cH\u0002J\u001e\u0010\u0092\u0001\u001a\u000f\u0012\n\u0012\b0\u008b\u0001j\u0003`\u008c\u00010\u008a\u00012\u0006\u0010b\u001a\u00020cH\u0002J\u0013\u0010\u0093\u0001\u001a\u0004\u0018\u00010a2\u0006\u0010i\u001a\u00020CH\u0002J\u0011\u0010\u0094\u0001\u001a\u0004\u0018\u00010aH\u0082@¢\u0006\u0002\u0010XJ#\u0010\u0095\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u0096\u0001\u0012\u0005\u0012\u00030\u0097\u0001\u0018\u00010@2\b\u0010~\u001a\u0004\u0018\u00010\u007fH\u0002J&\u0010\u0098\u0001\u001a\u000f\u0012\n\u0012\b0\u008b\u0001j\u0003`\u008c\u00010\u008a\u00012\u0006\u0010b\u001a\u00020c2\u0006\u0010~\u001a\u00020\u007fH\u0002J\u0015\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u009a\u00012\u0007\u0010\u009b\u0001\u001a\u00020FH\u0002J\u001e\u0010\u009c\u0001\u001a\u000f\u0012\n\u0012\b0\u008b\u0001j\u0003`\u008c\u00010\u008a\u00012\u0006\u0010b\u001a\u00020cH\u0002J\u0014\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009e\u00012\u0006\u0010Z\u001a\u00020FH\u0002J\u001f\u0010\u009f\u0001\u001a\u000f\u0012\n\u0012\b0\u008b\u0001j\u0003`\u008c\u00010\u008a\u00012\u0007\u0010 \u0001\u001a\u00020cH\u0002J\u001f\u0010¡\u0001\u001a\u000f\u0012\n\u0012\b0\u008b\u0001j\u0003`\u008c\u00010\u008a\u00012\u0007\u0010 \u0001\u001a\u00020cH\u0002J\f\u0010¢\u0001\u001a\u0005\u0018\u00010£\u0001H\u0002J \u0010¤\u0001\u001a\u000f\u0012\n\u0012\b0\u008b\u0001j\u0003`\u008c\u00010\u008a\u00012\b\u0010¥\u0001\u001a\u00030¦\u0001H\u0002J \u0010§\u0001\u001a\u000f\u0012\n\u0012\b0\u008b\u0001j\u0003`\u008c\u00010\u008a\u00012\b\u0010¨\u0001\u001a\u00030¦\u0001H\u0002J&\u0010©\u0001\u001a\u000f\u0012\n\u0012\b0\u008b\u0001j\u0003`\u008c\u00010\u008a\u00012\u0006\u0010b\u001a\u00020c2\u0006\u0010~\u001a\u00020\u007fH\u0002J\u0016\u0010ª\u0001\u001a\u0005\u0018\u00010«\u00012\b\u0010¬\u0001\u001a\u00030¦\u0001H\u0002J#\u0010\u00ad\u0001\u001a\n\u0012\u0005\u0012\u00030¯\u00010®\u00012\b\u0010r\u001a\u0004\u0018\u00010B2\u0006\u0010]\u001a\u00020FH\u0002J3\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030¯\u00010®\u00012\b\u0010r\u001a\u0004\u0018\u00010B2\u0006\u0010]\u001a\u00020F2\u0007\u0010±\u0001\u001a\u000204H\u0082@¢\u0006\u0003\u0010²\u0001J:\u0010³\u0001\u001a\n\u0012\u0005\u0012\u00030¯\u00010®\u00012\u0006\u0010]\u001a\u00020F2\u0007\u0010\u0002\u001a\u00030´\u00012\u0006\u0010r\u001a\u00020B2\u0007\u0010±\u0001\u001a\u000204H\u0082@¢\u0006\u0003\u0010µ\u0001JK\u0010¶\u0001\u001a\u000204*\u000f\u0012\n\u0012\b0\u008b\u0001j\u0003`\u008c\u00010·\u00012\b\u0010¸\u0001\u001a\u00030«\u00012\n\u0010¹\u0001\u001a\u0005\u0018\u00010«\u00012\u0019\b\u0002\u0010º\u0001\u001a\u0012\u0012\u0005\u0012\u00030»\u0001\u0012\u0005\u0012\u00030»\u0001\u0018\u00010@H\u0002J\u0014\u0010¼\u0001\u001a\b0\u008b\u0001j\u0003`\u008c\u0001*\u00030½\u0001H\u0002J\u0015\u0010¾\u0001\u001a\u0005\u0018\u00010¿\u00012\u0007\u0010\u0090\u0001\u001a\u00020FH\u0002J\u001f\u0010À\u0001\u001a\u0005\u0018\u00010Á\u00012\n\u0010Â\u0001\u001a\u0005\u0018\u00010«\u0001H\u0082@¢\u0006\u0003\u0010Ã\u0001J(\u0010Ä\u0001\u001a\u0016\u0012\u0004\u0012\u00020?\u0012\f\u0012\n\u0012\u0005\u0012\u00030Æ\u00010Å\u00010>*\u00020\u0005H\u0082@¢\u0006\u0003\u0010Ç\u0001J\u0019\u0010È\u0001\u001a\u00030«\u0001*\u00030É\u00012\b\u0010Ê\u0001\u001a\u00030Ë\u0001H\u0002J\"\u0010Ì\u0001\u001a\n\u0012\u0005\u0012\u00030Í\u00010\u008a\u00012\u000f\u0010Î\u0001\u001a\n\u0012\u0005\u0012\u00030Ï\u00010\u008a\u0001H\u0002J\"\u0010Ð\u0001\u001a\n\u0012\u0005\u0012\u00030Ñ\u00010\u008a\u00012\u000f\u0010Î\u0001\u001a\n\u0012\u0005\u0012\u00030Ï\u00010\u008a\u0001H\u0002J!\u0010Ò\u0001\u001a\u0005\u0018\u00010«\u00012\b\u0010¥\u0001\u001a\u00030¦\u00012\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010FH\u0002J\u0011\u0010Ó\u0001\u001a\u00020U2\b\u0010Ô\u0001\u001a\u00030Õ\u0001J\u0010\u0010Ö\u0001\u001a\u0005\u0018\u00010×\u0001¢\u0006\u0003\u0010Ø\u0001J\t\u0010Ù\u0001\u001a\u000204H\u0002J\t\u0010Ú\u0001\u001a\u000204H\u0002J3\u0010Û\u0001\u001a&\u0012\u0004\u0012\u00020?\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010B\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020D0Aj\u0002`E0>H\u0082@¢\u0006\u0002\u0010XJ\u0010\u0010Ü\u0001\u001a\u00020U2\u0007\u0010Ý\u0001\u001a\u000206J\u0010\u0010Þ\u0001\u001a\u00020U2\u0007\u0010ß\u0001\u001a\u00020<J\u0010\u0010à\u0001\u001a\u00030á\u0001H\u0082@¢\u0006\u0002\u0010XJ`\u0010à\u0001\u001a\u00030á\u00012\b\u0010â\u0001\u001a\u00030«\u00012\u0011\u0010ã\u0001\u001a\f\u0018\u00010ä\u0001j\u0005\u0018\u0001`å\u00012\u0011\u0010æ\u0001\u001a\f\u0018\u00010ä\u0001j\u0005\u0018\u0001`å\u00012\b\u0010ç\u0001\u001a\u00030«\u00012\u0007\u0010Ý\u0001\u001a\u0002062\n\u0010è\u0001\u001a\u0005\u0018\u00010é\u0001H\u0082@¢\u0006\u0003\u0010ê\u0001J,\u0010ë\u0001\u001a\n\u0012\u0005\u0012\u00030ì\u00010\u008a\u00012\u000f\u0010í\u0001\u001a\n\u0012\u0005\u0012\u00030ì\u00010\u008a\u00012\b\u0010è\u0001\u001a\u00030é\u0001H\u0002J(\u0010î\u0001\u001a\u0010\u0012\u0004\u0012\u00020?\u0012\u0006\u0012\u0004\u0018\u00010B0>2\b\u0010ï\u0001\u001a\u00030ð\u0001H\u0082@¢\u0006\u0003\u0010ñ\u0001J\u0019\u0010ò\u0001\u001a\u00030«\u0001*\u00030Ï\u00012\b\u0010ó\u0001\u001a\u00030«\u0001H\u0002J\u000f\u0010ô\u0001\u001a\u00030«\u0001*\u00030õ\u0001H\u0002J\u000f\u0010ô\u0001\u001a\u00030«\u0001*\u00030ö\u0001H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020&0(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020,0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020,0(8F¢\u0006\u0006\u001a\u0004\b.\u0010*R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u0002000%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00101\u001a\b\u0012\u0004\u0012\u0002000(8F¢\u0006\u0006\u001a\u0004\b2\u0010*R\u0014\u00103\u001a\b\u0012\u0004\u0012\u0002040%X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u000206X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u000e\u0010;\u001a\u00020<X\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010=\u001a4\u0012\u0004\u0012\u00020?\u0012(\u0012&\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010B\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020D0Aj\u0002`E\u0012\u0004\u0012\u00020F0@\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010I\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002040JX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010K\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bM\u0010NR\u001b\u0010Q\u001a\u0002048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bS\u0010P\u001a\u0004\bQ\u0010R¨\u0006ø\u0001"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailsViewModel;", "Landroidx/lifecycle/ViewModel;", "args", "Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs;", "instrumentRepository", "Lcom/moneyfarm/domain/repository/InstrumentRepository;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "instrumentDetailsUseCase", "Lcom/moneyfarm/core/interactors/trading/InstrumentDetailsUseCase;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "getComplexProductMetaDataUseCase", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;", "findXOProductPortfolioUseCase", "Lcom/moneyfarm/domain/interactor/portfolio/FindXOProductPortfolioUseCase;", "assetTypeRecurringPlanSupportUseCase", "Lcom/moneyfarm/domain/interactor/recurringOrder/AssetTypeRecurringPlanSupportUseCase;", "getFxRateUseCase", "Lcom/moneyfarm/domain/interactor/instrument/GetFxRateUseCase;", "canTradeFxInstrumentUseCase", "Lcom/moneyfarm/core/interactors/trading/CanTradeFxInstrumentUseCase;", "promoFreeFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;", "generatePotentialOfPacChartUseCase", "Lcom/moneyfarm/core/interactors/trading/GeneratePotentialOfPacChartUseCase;", "shouldShowEtnAlertUseCase", "Lcom/moneyfarm/domain/interactor/trading/ShouldShowEtnAlertUseCase;", "getEtnAppropriatenessUseCase", "Lcom/moneyfarm/core/interactors/trading/GetEtnAppropriatenessUseCase;", "promoMapper", "Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;", "<init>", "(Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs;Lcom/moneyfarm/domain/repository/InstrumentRepository;Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/core/interactors/trading/InstrumentDetailsUseCase;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;Lcom/moneyfarm/domain/interactor/portfolio/FindXOProductPortfolioUseCase;Lcom/moneyfarm/domain/interactor/recurringOrder/AssetTypeRecurringPlanSupportUseCase;Lcom/moneyfarm/domain/interactor/instrument/GetFxRateUseCase;Lcom/moneyfarm/core/interactors/trading/CanTradeFxInstrumentUseCase;Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;Lcom/moneyfarm/core/interactors/trading/GeneratePotentialOfPacChartUseCase;Lcom/moneyfarm/domain/interactor/trading/ShouldShowEtnAlertUseCase;Lcom/moneyfarm/core/interactors/trading/GetEtnAppropriatenessUseCase;Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;)V", "_instrumentDetailSections", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailState;", "instrumentDetailSections", "Lkotlinx/coroutines/flow/StateFlow;", "getInstrumentDetailSections", "()Lkotlinx/coroutines/flow/StateFlow;", "_bottomSheetEffect", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;", "bottomSheetEffect", "getBottomSheetEffect", "_navigationEffect", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction;", "navigationEffect", "getNavigationEffect", "isRefreshing", "", "timeFrameSelected", "Lcom/moneyfarm/ui/models/TimeFrame;", "getTimeFrameSelected", "()Lcom/moneyfarm/ui/models/TimeFrame;", "setTimeFrameSelected", "(Lcom/moneyfarm/ui/models/TimeFrame;)V", "insightSelected", "Lcom/moneyfarm/sections/instrument/model/InstrumentInsightType;", "portfolioAndInstrumentDetail", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lkotlin/Pair;", "Lkotlin/Triple;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "Lcom/moneyfarm/sections/instrument/PortfolioSpecs;", "Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;", "uiInstrumentDetail", "isDiscretionary", "animationCache", "", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "getMutex", "()Lkotlinx/coroutines/sync/Mutex;", "mutex$delegate", "Lkotlin/Lazy;", "isXoTradingBlocked", "()Z", "isXoTradingBlocked$delegate", "loadInitialData", "", "onPullToRefreshTrigger", "getInstrumentDetails", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackScreen", "instrumentDetail", "addSection", "portfolioSpecs", "instrumentDetails", "(Lkotlin/Triple;Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCleared", "getStickyBanner", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Alert;", "detailedInstrumentEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHeader", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Header;", "getPerformanceData", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$PerformanceChart;", "investmentStrategy", "(Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getKiidInvestorInformation", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Kiid;", "getKiidInformationDocument", "getCertificateBrochure", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateProductBrochure;", "getButtons", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$ButtonsSection;", "portfolio", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveRecurringPlan", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$ActiveRecurringPlan;", "getActiveRecurringPlan-5Wa45Hg", "(Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;)Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "getPotentialOfPac", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$PotentialRecurringPlan;", "header", "(Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Header;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCertificateCost", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateCosts;", "certificateMetaData", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$ComplexProductCommon;", "getFeesDetail", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Fees;", "portfolioType", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "getCertificateStats", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateStats;", "getSectorAndGeography", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$InstrumentContent;", "getComplexProductCosts", "", "Lcom/moneyfarm/sections/instrument/composable/atoms/InfoBoxItemModel;", "Lcom/moneyfarm/sections/instrument/InstrumentBox;", "getComplexProductStats", "getDetails", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Details;", "detailsInstrumentUIModel", "getStockDetailsData", "getEtpDetailsData", "getNotificationMarketClose", "getNotificationBanner", "getCertificateData", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateFeatures;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateInfo;", "getComplexProductKeyInfo", "getInvestmentSection", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$YourInvestment;", "details", "getMutualFundsDetailsData", "getAboutInfo", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$About;", "getStockOverviewDetails", "instrument", "getEtpOverviewDetails", "getDataSource", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$DataSource;", "getInstrumentData", "stockModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getBondInstrumentData", "instrumentUiInstrumentModel", "getComplexProductFeatures", "minimumInvestmentLabel", "", "item", "buildAdviceAndExecutionInstrumentActions", "", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button;", "buildXOInstrumentActions", "blockTrading", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildXOInstrumentActionsWithPortfolio", "Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs$WithPortfolio;", "(Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs$WithPortfolio;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addInstrumentBoxWith", "", "label", "value", "bottomSheetContent", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "buildInstrumentBox", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType;", "getOverview", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Overview;", "getCorporateActions", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CorporateActionsCalendar;", "portfolioId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstrumentCorporateActions", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity;", "(Lcom/moneyfarm/domain/repository/InstrumentRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "titleFractional", "Lcom/moneyfarm/sections/instrument/YourInvestmentInfo;", "fractional", "", "getSectors", "Lcom/moneyfarm/sections/instrument/model/InstrumentInsight$Sector;", "instruments", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentComponentWeightEntity;", "getGeography", "Lcom/moneyfarm/sections/instrument/model/InstrumentInsight$Geography;", "getInstrumentFxRate", "sendEvent", "event", "Lcom/moneyfarm/sections/instrument/BottomSheetAction;", "limitChartPrice", "", "()Ljava/lang/Float;", "dataSourceIsVisible", "isMutualFound", "getPortfolioSpecs", "setTimeFrame", "timeFrame", "onInsightSelectionChange", "type", "getHistoryMarketPrice", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel;", "id", "from", "", "Lcom/moneyfarm/domain/entities/DateTime;", TypedValues.TransitionType.S_TO, "frequency", "closeMarketDate", "Ljava/util/Date;", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/moneyfarm/ui/models/TimeFrame;Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dataEnricher", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "data", "findXoPortfolio", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "(Lcom/moneyfarm/domain/entities/product/XOProductEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "title", "keyString", "toTitle", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$MutualFundIncomePreference;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$MutualFundType;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailsViewModel extends ViewModel {
    private final MutableStateFlow<BottomSheetEffect> _bottomSheetEffect;
    private final MutableStateFlow<InstrumentDetailState> _instrumentDetailSections;
    private final MutableStateFlow<InstrumentDetailScreenAction> _navigationEffect;
    private final Map<TimeFrame, Boolean> animationCache;
    private final InstrumentDetailsPageArgs args;
    private final AssetTypeRecurringPlanSupportUseCase assetTypeRecurringPlanSupportUseCase;
    private final CanTradeFxInstrumentUseCase canTradeFxInstrumentUseCase;
    private final FindXOProductPortfolioUseCase findXOProductPortfolioUseCase;
    private final GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase;
    private final GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase;
    private final GetEtnAppropriatenessUseCase getEtnAppropriatenessUseCase;
    private final GetFxRateUseCase getFxRateUseCase;
    private InstrumentInsightType insightSelected;
    private final InstrumentDetailsUseCase instrumentDetailsUseCase;
    private final InstrumentRepository instrumentRepository;
    private boolean isDiscretionary;
    private final MutableStateFlow<Boolean> isRefreshing;

    /* renamed from: isXoTradingBlocked$delegate, reason: from kotlin metadata */
    private final Lazy isXoTradingBlocked;

    /* renamed from: mutex$delegate, reason: from kotlin metadata */
    private final Lazy mutex;
    private Either<? extends MfErrorEntity, ? extends Pair<? extends Triple<? extends PortfolioDefinition, ? extends InvestmentStrategyEntity, ? extends PortfolioTypeEntity>, DetailsInstrumentUIModel>> portfolioAndInstrumentDetail;
    private final PreferencesManager preferencesManager;
    private final PromoFreeFeesUseCase promoFreeFeesUseCase;
    private final PromoFreeCashbackMapper promoMapper;
    private final ShouldShowEtnAlertUseCase shouldShowEtnAlertUseCase;
    private TimeFrame timeFrameSelected;
    private final Trackers trackers;
    private DetailsInstrumentUIModel uiInstrumentDetail;
    private final UserDataSource userDataSource;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = "InstrumentDetailsViewModel";

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$10;
        public static final /* synthetic */ int[] $EnumSwitchMapping$11;
        public static final /* synthetic */ int[] $EnumSwitchMapping$12;
        public static final /* synthetic */ int[] $EnumSwitchMapping$13;
        public static final /* synthetic */ int[] $EnumSwitchMapping$14;
        public static final /* synthetic */ int[] $EnumSwitchMapping$15;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;
        public static final /* synthetic */ int[] $EnumSwitchMapping$7;
        public static final /* synthetic */ int[] $EnumSwitchMapping$8;
        public static final /* synthetic */ int[] $EnumSwitchMapping$9;

        static {
            int[] iArr = new int[DetailedInstrumentEntity.ExchangeSource.values().length];
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.CBOE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.ETLX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.MOTX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.MTAA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.TREU.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XAMS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XBRU.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XETR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XLON.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XMAD.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XMSM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XMTU.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XOFF.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XPAR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.UNKNOWN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XNAS.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XNYS.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AssetTypeEntity.values().length];
            try {
                iArr2[AssetTypeEntity.ETF.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[AssetTypeEntity.BOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[AssetTypeEntity.CERTIFICATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[AssetTypeEntity.RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[AssetTypeEntity.STOCK.ordinal()] = 6;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[AssetTypeEntity.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InvestmentStrategyEntity.values().length];
            try {
                iArr3[InvestmentStrategyEntity.Discretionary.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[InvestmentStrategyEntity.Advisory.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[InvestmentStrategyEntity.AdviceAndExecution.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[InvestmentStrategyEntity.XO.ordinal()] = 4;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[PortfolioTypeEntity.values().length];
            try {
                iArr4[PortfolioTypeEntity.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr4[PortfolioTypeEntity.JISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr4[PortfolioTypeEntity.ISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr4[PortfolioTypeEntity.LIFE_INSURANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr4[PortfolioTypeEntity.PIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr4[PortfolioTypeEntity.SIPP.ordinal()] = 6;
            } catch (NoSuchFieldError unused34) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[InstrumentInsightType.values().length];
            try {
                iArr5[InstrumentInsightType.Sectors.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr5[InstrumentInsightType.Geography.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[StockStatsInfo.values().length];
            try {
                iArr6[StockStatsInfo.AssetClassSpecification.ordinal()] = 1;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr6[StockStatsInfo.Currency.ordinal()] = 2;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr6[StockStatsInfo.MarketCap.ordinal()] = 3;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr6[StockStatsInfo.Revenue.ordinal()] = 4;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr6[StockStatsInfo.NetIncome.ordinal()] = 5;
            } catch (NoSuchFieldError unused41) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[EtpStatsInfo.values().length];
            try {
                iArr7[EtpStatsInfo.AssetClassSpecification.ordinal()] = 1;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr7[EtpStatsInfo.Currency.ordinal()] = 2;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr7[EtpStatsInfo.AssetUnderManagement.ordinal()] = 3;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr7[EtpStatsInfo.Issuer.ordinal()] = 4;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr7[EtpStatsInfo.Ter.ordinal()] = 5;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr7[EtpStatsInfo.Domicile.ordinal()] = 6;
            } catch (NoSuchFieldError unused47) {
            }
            $EnumSwitchMapping$6 = iArr7;
            int[] iArr8 = new int[MutualFundsStatsInfo.values().length];
            try {
                iArr8[MutualFundsStatsInfo.Issuer.ordinal()] = 1;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr8[MutualFundsStatsInfo.IssuerCountry.ordinal()] = 2;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr8[MutualFundsStatsInfo.IncomePreferences.ordinal()] = 3;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr8[MutualFundsStatsInfo.OngoingCharge.ordinal()] = 4;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr8[MutualFundsStatsInfo.FundSize.ordinal()] = 5;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr8[MutualFundsStatsInfo.Currency.ordinal()] = 6;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr8[MutualFundsStatsInfo.Type.ordinal()] = 7;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr8[MutualFundsStatsInfo.ProductType.ordinal()] = 8;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr8[MutualFundsStatsInfo.Geography.ordinal()] = 9;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr8[MutualFundsStatsInfo.Sector.ordinal()] = 10;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr8[MutualFundsStatsInfo.Risk.ordinal()] = 11;
            } catch (NoSuchFieldError unused58) {
            }
            $EnumSwitchMapping$7 = iArr8;
            int[] iArr9 = new int[StockOverviewInfo.values().length];
            try {
                iArr9[StockOverviewInfo.MarketOpen.ordinal()] = 1;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr9[StockOverviewInfo.OneYearChange.ordinal()] = 2;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr9[StockOverviewInfo.DailyHight.ordinal()] = 3;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr9[StockOverviewInfo.DailyLow.ordinal()] = 4;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr9[StockOverviewInfo.DividendYield.ordinal()] = 5;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr9[StockOverviewInfo.Beta.ordinal()] = 6;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr9[StockOverviewInfo.PERatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr9[StockOverviewInfo.Exchange.ordinal()] = 8;
            } catch (NoSuchFieldError unused66) {
            }
            $EnumSwitchMapping$8 = iArr9;
            int[] iArr10 = new int[EtpOverviewInfo.values().length];
            try {
                iArr10[EtpOverviewInfo.MarketOpen.ordinal()] = 1;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr10[EtpOverviewInfo.OneYearChange.ordinal()] = 2;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                iArr10[EtpOverviewInfo.DailyHight.ordinal()] = 3;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                iArr10[EtpOverviewInfo.DailyLow.ordinal()] = 4;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                iArr10[EtpOverviewInfo.Exchange.ordinal()] = 5;
            } catch (NoSuchFieldError unused71) {
            }
            $EnumSwitchMapping$9 = iArr10;
            int[] iArr11 = new int[YourInvestmentInfo.values().length];
            try {
                iArr11[YourInvestmentInfo.NShares.ordinal()] = 1;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                iArr11[YourInvestmentInfo.AvgPricePerShares.ordinal()] = 2;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                iArr11[YourInvestmentInfo.InvestmentGainLoss.ordinal()] = 3;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                iArr11[YourInvestmentInfo.InvestmentValue.ordinal()] = 4;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                iArr11[YourInvestmentInfo.FxRate.ordinal()] = 5;
            } catch (NoSuchFieldError unused76) {
            }
            $EnumSwitchMapping$10 = iArr11;
            int[] iArr12 = new int[YourInvestmentBondInfo.values().length];
            try {
                iArr12[YourInvestmentBondInfo.NominalValue.ordinal()] = 1;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                iArr12[YourInvestmentBondInfo.AvgPricePerShares.ordinal()] = 2;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                iArr12[YourInvestmentBondInfo.InvestmentGainLoss.ordinal()] = 3;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                iArr12[YourInvestmentBondInfo.InvestmentValue.ordinal()] = 4;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                iArr12[YourInvestmentBondInfo.FxRate.ordinal()] = 5;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                iArr12[YourInvestmentBondInfo.AccruedInterest.ordinal()] = 6;
            } catch (NoSuchFieldError unused82) {
            }
            $EnumSwitchMapping$11 = iArr12;
            int[] iArr13 = new int[DetailedInstrumentEntity.CertificateBarrierType.values().length];
            try {
                iArr13[DetailedInstrumentEntity.CertificateBarrierType.MONTHLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                iArr13[DetailedInstrumentEntity.CertificateBarrierType.QUARTERLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                iArr13[DetailedInstrumentEntity.CertificateBarrierType.SEMIANNUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                iArr13[DetailedInstrumentEntity.CertificateBarrierType.YEARLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                iArr13[DetailedInstrumentEntity.CertificateBarrierType.MATURITY.ordinal()] = 5;
            } catch (NoSuchFieldError unused87) {
            }
            $EnumSwitchMapping$12 = iArr13;
            int[] iArr14 = new int[XOProductEntity.values().length];
            try {
                iArr14[XOProductEntity.Isa.ordinal()] = 1;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                iArr14[XOProductEntity.Gia.ordinal()] = 2;
            } catch (NoSuchFieldError unused89) {
            }
            $EnumSwitchMapping$13 = iArr14;
            int[] iArr15 = new int[DetailedInstrumentEntity.MutualFundIncomePreference.values().length];
            try {
                iArr15[DetailedInstrumentEntity.MutualFundIncomePreference.ACCUMULATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                iArr15[DetailedInstrumentEntity.MutualFundIncomePreference.INCOME.ordinal()] = 2;
            } catch (NoSuchFieldError unused91) {
            }
            $EnumSwitchMapping$14 = iArr15;
            int[] iArr16 = new int[DetailedInstrumentEntity.MutualFundType.values().length];
            try {
                iArr16[DetailedInstrumentEntity.MutualFundType.OEIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                iArr16[DetailedInstrumentEntity.MutualFundType.UNIT_TRUST.ordinal()] = 2;
            } catch (NoSuchFieldError unused93) {
            }
            $EnumSwitchMapping$15 = iArr16;
        }
    }

    public InstrumentDetailsViewModel(InstrumentDetailsPageArgs args, InstrumentRepository instrumentRepository, PreferencesManager preferencesManager, InstrumentDetailsUseCase instrumentDetailsUseCase, Trackers trackers, UserDataSource userDataSource, GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase, FindXOProductPortfolioUseCase findXOProductPortfolioUseCase, AssetTypeRecurringPlanSupportUseCase assetTypeRecurringPlanSupportUseCase, GetFxRateUseCase getFxRateUseCase, CanTradeFxInstrumentUseCase canTradeFxInstrumentUseCase, PromoFreeFeesUseCase promoFreeFeesUseCase, GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase, ShouldShowEtnAlertUseCase shouldShowEtnAlertUseCase, GetEtnAppropriatenessUseCase getEtnAppropriatenessUseCase, PromoFreeCashbackMapper promoMapper) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(instrumentRepository, "instrumentRepository");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(instrumentDetailsUseCase, "instrumentDetailsUseCase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(getComplexProductMetaDataUseCase, "getComplexProductMetaDataUseCase");
        Intrinsics.checkNotNullParameter(findXOProductPortfolioUseCase, "findXOProductPortfolioUseCase");
        Intrinsics.checkNotNullParameter(assetTypeRecurringPlanSupportUseCase, "assetTypeRecurringPlanSupportUseCase");
        Intrinsics.checkNotNullParameter(getFxRateUseCase, "getFxRateUseCase");
        Intrinsics.checkNotNullParameter(canTradeFxInstrumentUseCase, "canTradeFxInstrumentUseCase");
        Intrinsics.checkNotNullParameter(promoFreeFeesUseCase, "promoFreeFeesUseCase");
        Intrinsics.checkNotNullParameter(generatePotentialOfPacChartUseCase, "generatePotentialOfPacChartUseCase");
        Intrinsics.checkNotNullParameter(shouldShowEtnAlertUseCase, "shouldShowEtnAlertUseCase");
        Intrinsics.checkNotNullParameter(getEtnAppropriatenessUseCase, "getEtnAppropriatenessUseCase");
        Intrinsics.checkNotNullParameter(promoMapper, "promoMapper");
        this.args = args;
        this.instrumentRepository = instrumentRepository;
        this.preferencesManager = preferencesManager;
        this.instrumentDetailsUseCase = instrumentDetailsUseCase;
        this.trackers = trackers;
        this.userDataSource = userDataSource;
        this.getComplexProductMetaDataUseCase = getComplexProductMetaDataUseCase;
        this.findXOProductPortfolioUseCase = findXOProductPortfolioUseCase;
        this.assetTypeRecurringPlanSupportUseCase = assetTypeRecurringPlanSupportUseCase;
        this.getFxRateUseCase = getFxRateUseCase;
        this.canTradeFxInstrumentUseCase = canTradeFxInstrumentUseCase;
        this.promoFreeFeesUseCase = promoFreeFeesUseCase;
        this.generatePotentialOfPacChartUseCase = generatePotentialOfPacChartUseCase;
        this.shouldShowEtnAlertUseCase = shouldShowEtnAlertUseCase;
        this.getEtnAppropriatenessUseCase = getEtnAppropriatenessUseCase;
        this.promoMapper = promoMapper;
        this._instrumentDetailSections = StateFlowKt.MutableStateFlow(InstrumentDetailState.Loading.INSTANCE);
        this._bottomSheetEffect = StateFlowKt.MutableStateFlow(BottomSheetEffect.Hide.INSTANCE);
        this._navigationEffect = StateFlowKt.MutableStateFlow(InstrumentDetailScreenAction.None.INSTANCE);
        this.isRefreshing = StateFlowKt.MutableStateFlow(false);
        this.timeFrameSelected = TimeFrame.Preset.ONE_MONTH;
        this.insightSelected = InstrumentInsightType.Sectors;
        this.animationCache = new LinkedHashMap();
        this.mutex = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Mutex mutex_delegate$lambda$0;
                mutex_delegate$lambda$0 = InstrumentDetailsViewModel.mutex_delegate$lambda$0();
                return mutex_delegate$lambda$0;
            }
        });
        this.isXoTradingBlocked = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean isXoTradingBlocked_delegate$lambda$1;
                isXoTradingBlocked_delegate$lambda$1 = InstrumentDetailsViewModel.isXoTradingBlocked_delegate$lambda$1();
                return Boolean.valueOf(isXoTradingBlocked_delegate$lambda$1);
            }
        });
        loadInitialData();
    }

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailsViewModel$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final StateFlow<InstrumentDetailState> getInstrumentDetailSections() {
        return FlowKt.stateIn(FlowKt.flowCombine(this._instrumentDetailSections, this.isRefreshing, new InstrumentDetailsViewModel$instrumentDetailSections$1(null)), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 500L, 0L, 2, null), InstrumentDetailState.Loading.INSTANCE);
    }

    public final StateFlow<BottomSheetEffect> getBottomSheetEffect() {
        return this._bottomSheetEffect;
    }

    public final StateFlow<InstrumentDetailScreenAction> getNavigationEffect() {
        return this._navigationEffect;
    }

    public final TimeFrame getTimeFrameSelected() {
        return this.timeFrameSelected;
    }

    public final void setTimeFrameSelected(TimeFrame timeFrame) {
        Intrinsics.checkNotNullParameter(timeFrame, "<set-?>");
        this.timeFrameSelected = timeFrame;
    }

    private final Mutex getMutex() {
        return (Mutex) this.mutex.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mutex mutex_delegate$lambda$0() {
        return MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isXoTradingBlocked_delegate$lambda$1() {
        return FeatureProviders.INSTANCE.isEnabled(new Feature.BlockTrading());
    }

    public final boolean isXoTradingBlocked() {
        return ((Boolean) this.isXoTradingBlocked.getValue()).booleanValue();
    }

    public final void loadInitialData() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InstrumentDetailsViewModel$loadInitialData$1(this, null), 3, null);
    }

    public final void onPullToRefreshTrigger() {
        Boolean value;
        MutableStateFlow<Boolean> mutableStateFlow = this.isRefreshing;
        do {
            value = mutableStateFlow.getValue();
            value.booleanValue();
        } while (!mutableStateFlow.compareAndSet(value, true));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InstrumentDetailsViewModel$onPullToRefreshTrigger$2(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:25:0x0077, B:27:0x007b, B:29:0x007f, B:33:0x00d9, B:35:0x00dd, B:36:0x00f8, B:37:0x00fd), top: B:24:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getInstrumentDetails(Continuation<? super Unit> continuation) {
        InstrumentDetailsViewModel$getInstrumentDetails$1 instrumentDetailsViewModel$getInstrumentDetails$1;
        int i;
        Mutex mutex;
        int i2;
        Mutex mutex2;
        Throwable th;
        Either<? extends MfErrorEntity, ? extends Pair<? extends Triple<? extends PortfolioDefinition, ? extends InvestmentStrategyEntity, ? extends PortfolioTypeEntity>, DetailsInstrumentUIModel>> either;
        try {
            if (continuation instanceof InstrumentDetailsViewModel$getInstrumentDetails$1) {
                instrumentDetailsViewModel$getInstrumentDetails$1 = (InstrumentDetailsViewModel$getInstrumentDetails$1) continuation;
                if ((instrumentDetailsViewModel$getInstrumentDetails$1.label & Integer.MIN_VALUE) != 0) {
                    instrumentDetailsViewModel$getInstrumentDetails$1.label -= Integer.MIN_VALUE;
                    Object obj = instrumentDetailsViewModel$getInstrumentDetails$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = instrumentDetailsViewModel$getInstrumentDetails$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        mutex = getMutex();
                        instrumentDetailsViewModel$getInstrumentDetails$1.L$0 = mutex;
                        instrumentDetailsViewModel$getInstrumentDetails$1.I$0 = 0;
                        instrumentDetailsViewModel$getInstrumentDetails$1.label = 1;
                        if (mutex.lock(null, instrumentDetailsViewModel$getInstrumentDetails$1) != coroutine_suspended) {
                            i2 = 0;
                        }
                        return coroutine_suspended;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i3 = instrumentDetailsViewModel$getInstrumentDetails$1.I$3;
                        int i4 = instrumentDetailsViewModel$getInstrumentDetails$1.I$2;
                        int i5 = instrumentDetailsViewModel$getInstrumentDetails$1.I$1;
                        int i6 = instrumentDetailsViewModel$getInstrumentDetails$1.I$0;
                        mutex2 = (Mutex) instrumentDetailsViewModel$getInstrumentDetails$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            mutex = mutex2;
                            mutex.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2.unlock(null);
                            throw th;
                        }
                    }
                    i2 = instrumentDetailsViewModel$getInstrumentDetails$1.I$0;
                    Mutex mutex3 = (Mutex) instrumentDetailsViewModel$getInstrumentDetails$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                    either = this.portfolioAndInstrumentDetail;
                    if (either != null) {
                        if (either instanceof Either.Right) {
                            Pair pair = (Pair) ((Either.Right) either).getValue();
                            Triple<? extends PortfolioDefinition, ? extends InvestmentStrategyEntity, ? extends PortfolioTypeEntity> triple = (Triple) pair.component1();
                            DetailsInstrumentUIModel detailsInstrumentUIModel = (DetailsInstrumentUIModel) pair.component2();
                            trackScreen(detailsInstrumentUIModel);
                            this.uiInstrumentDetail = detailsInstrumentUIModel;
                            InvestmentStrategyEntity investmentStrategyEntity = (InvestmentStrategyEntity) triple.component2();
                            this.isDiscretionary = ArraysKt.contains(new InvestmentStrategyEntity[]{InvestmentStrategyEntity.Advisory, InvestmentStrategyEntity.Discretionary}, investmentStrategyEntity);
                            instrumentDetailsViewModel$getInstrumentDetails$1.L$0 = mutex;
                            instrumentDetailsViewModel$getInstrumentDetails$1.L$1 = SpillingKt.nullOutSpilledVariable(either);
                            instrumentDetailsViewModel$getInstrumentDetails$1.L$2 = SpillingKt.nullOutSpilledVariable(triple);
                            instrumentDetailsViewModel$getInstrumentDetails$1.L$3 = detailsInstrumentUIModel;
                            instrumentDetailsViewModel$getInstrumentDetails$1.L$4 = SpillingKt.nullOutSpilledVariable(investmentStrategyEntity);
                            instrumentDetailsViewModel$getInstrumentDetails$1.I$0 = i2;
                            instrumentDetailsViewModel$getInstrumentDetails$1.I$1 = 0;
                            instrumentDetailsViewModel$getInstrumentDetails$1.I$2 = 0;
                            instrumentDetailsViewModel$getInstrumentDetails$1.I$3 = 0;
                            instrumentDetailsViewModel$getInstrumentDetails$1.label = 2;
                            if (addSection(triple, detailsInstrumentUIModel, instrumentDetailsViewModel$getInstrumentDetails$1) != coroutine_suspended) {
                                mutex2 = mutex;
                                mutex = mutex2;
                            }
                            return coroutine_suspended;
                        }
                        if (either instanceof Either.Left) {
                            Log.e(TAG, "Fail while getting instrument detail", ((MfErrorEntity) ((Either.Left) either).getValue()).getThrowable());
                            this._instrumentDetailSections.tryEmit(InstrumentDetailState.Error.INSTANCE);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    mutex.unlock(null);
                    return Unit.INSTANCE;
                }
            }
            either = this.portfolioAndInstrumentDetail;
            if (either != null) {
            }
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            mutex2 = mutex;
            th = th3;
            mutex2.unlock(null);
            throw th;
        }
        instrumentDetailsViewModel$getInstrumentDetails$1 = new InstrumentDetailsViewModel$getInstrumentDetails$1(this, continuation);
        Object obj2 = instrumentDetailsViewModel$getInstrumentDetails$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentDetailsViewModel$getInstrumentDetails$1.label;
        if (i != 0) {
        }
    }

    private final void trackScreen(DetailsInstrumentUIModel instrumentDetail) {
        List listOf;
        DetailedInstrumentEntity detailedInstrumentEntity = instrumentDetail.getDetailedInstrumentEntity();
        DetailedInstrumentEntity.ExchangeSource exchange = detailedInstrumentEntity != null ? detailedInstrumentEntity.getExchange() : null;
        switch (exchange == null ? -1 : WhenMappings.$EnumSwitchMapping$0[exchange.ordinal()]) {
            case -1:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                listOf = CollectionsKt.listOf(new TrackableEvent.ShareInvestingViewInstrumentDetails());
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 16:
            case 17:
                listOf = CollectionsKt.listOf((Object[]) new ITrackableEvent[]{new TrackableEvent.ShareInvestingViewInstrumentDetails(), new TrackableEvent.ShareInvestingViewUSInstrumentDetails()});
                break;
        }
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            this.trackers.trackEvent((ITrackableEvent) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(6:1|(2:3|(4:5|6|7|8))|159|6|7|8) */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x04b6, code lost:
    
        r16 = com.moneyfarm.sections.instrument.InstrumentDetailState.Error.INSTANCE;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0026. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02f6 A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x024f A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f6 A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0209 A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x03ec A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x03fb A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x040e A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x041d A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x044f A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x045e A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x046d A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x032c A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0340 A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x034f A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x035f A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x036e A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x037d A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x038c A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03a5 A[Catch: all -> 0x04b6, TryCatch #0 {all -> 0x04b6, blocks: (B:13:0x005f, B:16:0x03e8, B:18:0x03ec, B:19:0x03f5, B:21:0x03fb, B:22:0x0404, B:24:0x040e, B:25:0x0417, B:27:0x041d, B:28:0x0426, B:30:0x042a, B:32:0x0430, B:34:0x0436, B:36:0x043a, B:38:0x0440, B:39:0x0449, B:41:0x044f, B:42:0x0458, B:44:0x045e, B:45:0x0467, B:47:0x046d, B:48:0x0476, B:50:0x047c, B:52:0x0483, B:54:0x0489, B:55:0x0492, B:57:0x0498, B:59:0x049e, B:62:0x04a8, B:67:0x0096, B:68:0x0328, B:70:0x032c, B:71:0x0335, B:73:0x0340, B:75:0x034f, B:76:0x0359, B:78:0x035f, B:79:0x0368, B:81:0x036e, B:82:0x0377, B:84:0x037d, B:85:0x0386, B:87:0x038c, B:89:0x03a5, B:90:0x03ab, B:97:0x00d1, B:98:0x02d5, B:101:0x02f6, B:105:0x0106, B:106:0x0281, B:110:0x0297, B:116:0x0135, B:117:0x0246, B:119:0x024f, B:123:0x0160, B:124:0x01f2, B:126:0x01f6, B:127:0x01ff, B:129:0x0209, B:130:0x0213, B:135:0x0185, B:137:0x018d, B:139:0x0190, B:141:0x0194, B:143:0x019a, B:145:0x019e, B:147:0x01a4, B:149:0x01ab, B:150:0x01b3, B:152:0x01b9, B:153:0x01c2), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addSection(Triple<? extends PortfolioDefinition, ? extends InvestmentStrategyEntity, ? extends PortfolioTypeEntity> triple, DetailsInstrumentUIModel detailsInstrumentUIModel, Continuation<? super Unit> continuation) {
        InstrumentDetailsViewModel$addSection$1 instrumentDetailsViewModel$addSection$1;
        PortfolioDefinition component1;
        InvestmentStrategyEntity component2;
        PortfolioTypeEntity component3;
        ArrayList arrayList;
        UserEntity cachedUserEntity;
        Triple<? extends PortfolioDefinition, ? extends InvestmentStrategyEntity, ? extends PortfolioTypeEntity> triple2;
        List list;
        DetailsInstrumentUIModel detailsInstrumentUIModel2;
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon;
        int i;
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailsInstrumentUIModel detailsInstrumentUIModel3;
        DetailedInstrumentEntity detailedInstrumentEntity2;
        SectionInstrumentDetail.Alert alert;
        SectionInstrumentDetail.Header header;
        Object performanceData;
        SectionInstrumentDetail.Header header2;
        Triple<? extends PortfolioDefinition, ? extends InvestmentStrategyEntity, ? extends PortfolioTypeEntity> triple3;
        DetailsInstrumentUIModel detailsInstrumentUIModel4;
        PortfolioDefinition portfolioDefinition;
        InvestmentStrategyEntity investmentStrategyEntity;
        PortfolioTypeEntity portfolioTypeEntity;
        List list2;
        UserEntity userEntity;
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon2;
        List list3;
        DetailsInstrumentUIModel detailsInstrumentUIModel5;
        List list4;
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon3;
        UserEntity userEntity2;
        List list5;
        PortfolioTypeEntity portfolioTypeEntity2;
        InvestmentStrategyEntity investmentStrategyEntity2;
        PortfolioDefinition portfolioDefinition2;
        DetailsInstrumentUIModel detailsInstrumentUIModel6;
        Triple<? extends PortfolioDefinition, ? extends InvestmentStrategyEntity, ? extends PortfolioTypeEntity> triple4;
        SectionInstrumentDetail.Header header3;
        Triple<? extends PortfolioDefinition, ? extends InvestmentStrategyEntity, ? extends PortfolioTypeEntity> triple5;
        InvestmentStrategyEntity investmentStrategyEntity3;
        UserEntity userEntity3;
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon4;
        DetailsInstrumentUIModel detailsInstrumentUIModel7;
        PortfolioTypeEntity portfolioTypeEntity3;
        PortfolioDefinition portfolioDefinition3;
        List list6;
        List list7;
        SectionInstrumentDetail.PotentialRecurringPlan potentialRecurringPlan;
        SectionInstrumentDetail.PotentialRecurringPlan potentialRecurringPlan2;
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon5;
        DetailsInstrumentUIModel detailsInstrumentUIModel8;
        List list8;
        TradingRecurringOrderEntity m18925getActiveRecurringPlan5Wa45Hg;
        SectionInstrumentDetail.YourInvestment investmentSection;
        SectionInstrumentDetail.Overview overview;
        SectionInstrumentDetail.Details details;
        Pair<SectionInstrumentDetail.CertificateFeatures, SectionInstrumentDetail.CertificateInfo> certificateData;
        Triple<? extends PortfolioDefinition, ? extends InvestmentStrategyEntity, ? extends PortfolioTypeEntity> triple6;
        String str;
        List list9;
        PortfolioTypeEntity portfolioTypeEntity4;
        SectionInstrumentDetail.Alert alert2;
        SectionInstrumentDetail.CorporateActionsCalendar corporateActionsCalendar;
        SectionInstrumentDetail.CertificateStats certificateStats;
        SectionInstrumentDetail.InstrumentContent sectorAndGeography;
        SectionInstrumentDetail.About aboutInfo;
        DetailsInstrumentUIModel detailsInstrumentUIModel9;
        SectionInstrumentDetail.CertificateCosts certificateCost;
        SectionInstrumentDetail.Kiid kiidInvestorInformation;
        SectionInstrumentDetail.Kiid kiidInformationDocument;
        DetailedInstrumentEntity detailedInstrumentEntity3;
        String isin;
        StockDetailUIModel portfolioBasedStock;
        SectionInstrumentDetail.CertificateProductBrochure certificateBrochure;
        DetailedInstrumentEntity detailedInstrumentEntity4;
        SectionInstrumentDetail.Fees feesDetail;
        if (continuation instanceof InstrumentDetailsViewModel$addSection$1) {
            instrumentDetailsViewModel$addSection$1 = (InstrumentDetailsViewModel$addSection$1) continuation;
            if ((instrumentDetailsViewModel$addSection$1.label & Integer.MIN_VALUE) != 0) {
                instrumentDetailsViewModel$addSection$1.label -= Integer.MIN_VALUE;
                Object obj = instrumentDetailsViewModel$addSection$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (instrumentDetailsViewModel$addSection$1.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        component1 = triple.component1();
                        component2 = triple.component2();
                        component3 = triple.component3();
                        arrayList = new ArrayList();
                        cachedUserEntity = this.userDataSource.getCachedUserEntity();
                        if (cachedUserEntity == null) {
                            return Unit.INSTANCE;
                        }
                        DetailsInstrumentUIModel detailsInstrumentUIModel10 = this.uiInstrumentDetail;
                        GetComplexProductMetaDataUseCase.ComplexProductCommon invoke = (detailsInstrumentUIModel10 == null || (detailedInstrumentEntity = detailsInstrumentUIModel10.getDetailedInstrumentEntity()) == null || (detailsInstrumentUIModel3 = this.uiInstrumentDetail) == null || (detailedInstrumentEntity2 = detailsInstrumentUIModel3.getDetailedInstrumentEntity()) == null || !DetailedInstrumentEntityExtKt.isComplexProduct(detailedInstrumentEntity2)) ? null : this.getComplexProductMetaDataUseCase.invoke(detailedInstrumentEntity);
                        SectionInstrumentDetail.Alert notificationMarketClose = getNotificationMarketClose(component2);
                        if (notificationMarketClose != null) {
                            Boxing.boxBoolean(arrayList.add(notificationMarketClose));
                        }
                        DetailedInstrumentEntity detailedInstrumentEntity5 = detailsInstrumentUIModel.getDetailedInstrumentEntity();
                        instrumentDetailsViewModel$addSection$1.L$0 = SpillingKt.nullOutSpilledVariable(triple);
                        instrumentDetailsViewModel$addSection$1.L$1 = detailsInstrumentUIModel;
                        instrumentDetailsViewModel$addSection$1.L$2 = component1;
                        instrumentDetailsViewModel$addSection$1.L$3 = component2;
                        instrumentDetailsViewModel$addSection$1.L$4 = component3;
                        instrumentDetailsViewModel$addSection$1.L$5 = arrayList;
                        instrumentDetailsViewModel$addSection$1.L$6 = cachedUserEntity;
                        instrumentDetailsViewModel$addSection$1.L$7 = invoke;
                        instrumentDetailsViewModel$addSection$1.L$8 = arrayList;
                        instrumentDetailsViewModel$addSection$1.I$0 = 0;
                        instrumentDetailsViewModel$addSection$1.label = 1;
                        Object stickyBanner = getStickyBanner(detailedInstrumentEntity5, instrumentDetailsViewModel$addSection$1);
                        if (stickyBanner == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        triple2 = triple;
                        list = arrayList;
                        detailsInstrumentUIModel2 = detailsInstrumentUIModel;
                        complexProductCommon = invoke;
                        obj = stickyBanner;
                        i = 0;
                        alert = (SectionInstrumentDetail.Alert) obj;
                        if (alert != null) {
                            Boxing.boxBoolean(arrayList.add(alert));
                        }
                        header = getHeader(detailsInstrumentUIModel2.getDetailedInstrumentEntity());
                        if (header != null) {
                            Boxing.boxBoolean(arrayList.add(header));
                        }
                        instrumentDetailsViewModel$addSection$1.L$0 = SpillingKt.nullOutSpilledVariable(triple2);
                        instrumentDetailsViewModel$addSection$1.L$1 = detailsInstrumentUIModel2;
                        instrumentDetailsViewModel$addSection$1.L$2 = component1;
                        instrumentDetailsViewModel$addSection$1.L$3 = component2;
                        instrumentDetailsViewModel$addSection$1.L$4 = component3;
                        instrumentDetailsViewModel$addSection$1.L$5 = list;
                        instrumentDetailsViewModel$addSection$1.L$6 = cachedUserEntity;
                        instrumentDetailsViewModel$addSection$1.L$7 = complexProductCommon;
                        instrumentDetailsViewModel$addSection$1.L$8 = arrayList;
                        instrumentDetailsViewModel$addSection$1.L$9 = header;
                        instrumentDetailsViewModel$addSection$1.I$0 = i;
                        instrumentDetailsViewModel$addSection$1.label = 2;
                        performanceData = getPerformanceData(detailsInstrumentUIModel2, component2, instrumentDetailsViewModel$addSection$1);
                        if (performanceData != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        List list10 = arrayList;
                        header2 = header;
                        obj = performanceData;
                        triple3 = triple2;
                        detailsInstrumentUIModel4 = detailsInstrumentUIModel2;
                        portfolioDefinition = component1;
                        investmentStrategyEntity = component2;
                        portfolioTypeEntity = component3;
                        list2 = list;
                        userEntity = cachedUserEntity;
                        complexProductCommon2 = complexProductCommon;
                        list3 = list10;
                        list3.add((SectionInstrumentDetail) obj);
                        detailsInstrumentUIModel5 = this.uiInstrumentDetail;
                        if (detailsInstrumentUIModel5 != null) {
                            instrumentDetailsViewModel$addSection$1.L$0 = SpillingKt.nullOutSpilledVariable(triple3);
                            instrumentDetailsViewModel$addSection$1.L$1 = detailsInstrumentUIModel4;
                            instrumentDetailsViewModel$addSection$1.L$2 = portfolioDefinition;
                            instrumentDetailsViewModel$addSection$1.L$3 = SpillingKt.nullOutSpilledVariable(investmentStrategyEntity);
                            instrumentDetailsViewModel$addSection$1.L$4 = portfolioTypeEntity;
                            instrumentDetailsViewModel$addSection$1.L$5 = list2;
                            instrumentDetailsViewModel$addSection$1.L$6 = userEntity;
                            instrumentDetailsViewModel$addSection$1.L$7 = complexProductCommon2;
                            instrumentDetailsViewModel$addSection$1.L$8 = list3;
                            instrumentDetailsViewModel$addSection$1.L$9 = header2;
                            instrumentDetailsViewModel$addSection$1.L$10 = SpillingKt.nullOutSpilledVariable(detailsInstrumentUIModel5);
                            instrumentDetailsViewModel$addSection$1.I$0 = i;
                            instrumentDetailsViewModel$addSection$1.I$1 = 0;
                            instrumentDetailsViewModel$addSection$1.label = 3;
                            obj = getButtons(portfolioDefinition, investmentStrategyEntity, detailsInstrumentUIModel5, instrumentDetailsViewModel$addSection$1);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Boxing.boxBoolean(list3.add((SectionInstrumentDetail) obj));
                        }
                        list4 = list3;
                        complexProductCommon3 = complexProductCommon2;
                        userEntity2 = userEntity;
                        list5 = list2;
                        portfolioTypeEntity2 = portfolioTypeEntity;
                        investmentStrategyEntity2 = investmentStrategyEntity;
                        portfolioDefinition2 = portfolioDefinition;
                        detailsInstrumentUIModel6 = detailsInstrumentUIModel4;
                        triple4 = triple3;
                        if (header2 == null) {
                            header3 = header2;
                            triple5 = triple4;
                            investmentStrategyEntity3 = investmentStrategyEntity2;
                            userEntity3 = userEntity2;
                            complexProductCommon4 = complexProductCommon3;
                            detailsInstrumentUIModel7 = detailsInstrumentUIModel6;
                            portfolioTypeEntity3 = portfolioTypeEntity2;
                            portfolioDefinition3 = portfolioDefinition2;
                            list6 = list5;
                            list7 = list4;
                            potentialRecurringPlan = null;
                            if (potentialRecurringPlan == null) {
                            }
                            int i2 = i;
                            complexProductCommon5 = complexProductCommon4;
                            detailsInstrumentUIModel8 = detailsInstrumentUIModel7;
                            SectionInstrumentDetail.Header header4 = header3;
                            list8 = list6;
                            m18925getActiveRecurringPlan5Wa45Hg = m18925getActiveRecurringPlan5Wa45Hg(detailsInstrumentUIModel8);
                            if (m18925getActiveRecurringPlan5Wa45Hg != null) {
                            }
                            if (potentialRecurringPlan != null) {
                            }
                            investmentSection = getInvestmentSection(detailsInstrumentUIModel8);
                            if (investmentSection != null) {
                            }
                            overview = getOverview(detailsInstrumentUIModel8);
                            if (overview != null) {
                            }
                            details = getDetails(detailsInstrumentUIModel8);
                            if (details != null) {
                            }
                            certificateData = getCertificateData(complexProductCommon5);
                            if (certificateData != null) {
                            }
                            if (portfolioDefinition3 != null) {
                            }
                            instrumentDetailsViewModel$addSection$1.L$0 = SpillingKt.nullOutSpilledVariable(triple6);
                            instrumentDetailsViewModel$addSection$1.L$1 = detailsInstrumentUIModel8;
                            instrumentDetailsViewModel$addSection$1.L$2 = SpillingKt.nullOutSpilledVariable(portfolioDefinition3);
                            instrumentDetailsViewModel$addSection$1.L$3 = SpillingKt.nullOutSpilledVariable(investmentStrategyEntity3);
                            instrumentDetailsViewModel$addSection$1.L$4 = portfolioTypeEntity3;
                            instrumentDetailsViewModel$addSection$1.L$5 = list8;
                            instrumentDetailsViewModel$addSection$1.L$6 = userEntity3;
                            instrumentDetailsViewModel$addSection$1.L$7 = complexProductCommon5;
                            instrumentDetailsViewModel$addSection$1.L$8 = list7;
                            instrumentDetailsViewModel$addSection$1.L$9 = SpillingKt.nullOutSpilledVariable(header4);
                            instrumentDetailsViewModel$addSection$1.L$10 = SpillingKt.nullOutSpilledVariable(potentialRecurringPlan);
                            str = null;
                            instrumentDetailsViewModel$addSection$1.L$11 = null;
                            instrumentDetailsViewModel$addSection$1.I$0 = i2;
                            instrumentDetailsViewModel$addSection$1.label = 6;
                            obj = getCorporateActions(r5, instrumentDetailsViewModel$addSection$1);
                            if (obj != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        }
                        if (portfolioDefinition2 != null) {
                            instrumentDetailsViewModel$addSection$1.L$0 = SpillingKt.nullOutSpilledVariable(triple4);
                            instrumentDetailsViewModel$addSection$1.L$1 = detailsInstrumentUIModel6;
                            instrumentDetailsViewModel$addSection$1.L$2 = portfolioDefinition2;
                            instrumentDetailsViewModel$addSection$1.L$3 = SpillingKt.nullOutSpilledVariable(investmentStrategyEntity2);
                            instrumentDetailsViewModel$addSection$1.L$4 = portfolioTypeEntity2;
                            instrumentDetailsViewModel$addSection$1.L$5 = list5;
                            instrumentDetailsViewModel$addSection$1.L$6 = userEntity2;
                            instrumentDetailsViewModel$addSection$1.L$7 = complexProductCommon3;
                            instrumentDetailsViewModel$addSection$1.L$8 = list4;
                            instrumentDetailsViewModel$addSection$1.L$9 = SpillingKt.nullOutSpilledVariable(header2);
                            instrumentDetailsViewModel$addSection$1.L$10 = SpillingKt.nullOutSpilledVariable(header2);
                            instrumentDetailsViewModel$addSection$1.L$11 = SpillingKt.nullOutSpilledVariable(portfolioDefinition2);
                            instrumentDetailsViewModel$addSection$1.I$0 = i;
                            instrumentDetailsViewModel$addSection$1.I$1 = 0;
                            instrumentDetailsViewModel$addSection$1.I$2 = 0;
                            instrumentDetailsViewModel$addSection$1.label = 4;
                            obj = getPotentialOfPac(header2, portfolioDefinition2, detailsInstrumentUIModel6, instrumentDetailsViewModel$addSection$1);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            potentialRecurringPlan2 = (SectionInstrumentDetail.PotentialRecurringPlan) obj;
                            UserEntity userEntity4 = userEntity2;
                            header3 = header2;
                            triple5 = triple4;
                            investmentStrategyEntity3 = investmentStrategyEntity2;
                            userEntity3 = userEntity4;
                            PortfolioTypeEntity portfolioTypeEntity5 = portfolioTypeEntity2;
                            complexProductCommon4 = complexProductCommon3;
                            detailsInstrumentUIModel7 = detailsInstrumentUIModel6;
                            portfolioTypeEntity3 = portfolioTypeEntity5;
                            portfolioDefinition3 = portfolioDefinition2;
                            list6 = list5;
                            list7 = list4;
                            potentialRecurringPlan = potentialRecurringPlan2;
                            if (potentialRecurringPlan == null) {
                                instrumentDetailsViewModel$addSection$1.L$0 = SpillingKt.nullOutSpilledVariable(triple5);
                                instrumentDetailsViewModel$addSection$1.L$1 = detailsInstrumentUIModel7;
                                instrumentDetailsViewModel$addSection$1.L$2 = portfolioDefinition3;
                                instrumentDetailsViewModel$addSection$1.L$3 = SpillingKt.nullOutSpilledVariable(investmentStrategyEntity3);
                                instrumentDetailsViewModel$addSection$1.L$4 = portfolioTypeEntity3;
                                instrumentDetailsViewModel$addSection$1.L$5 = list6;
                                instrumentDetailsViewModel$addSection$1.L$6 = userEntity3;
                                instrumentDetailsViewModel$addSection$1.L$7 = complexProductCommon4;
                                instrumentDetailsViewModel$addSection$1.L$8 = list7;
                                instrumentDetailsViewModel$addSection$1.L$9 = SpillingKt.nullOutSpilledVariable(header3);
                                instrumentDetailsViewModel$addSection$1.L$10 = potentialRecurringPlan;
                                instrumentDetailsViewModel$addSection$1.L$11 = null;
                                instrumentDetailsViewModel$addSection$1.I$0 = i;
                                instrumentDetailsViewModel$addSection$1.label = 5;
                                obj = getNotificationBanner(instrumentDetailsViewModel$addSection$1);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                alert2 = (SectionInstrumentDetail.Alert) obj;
                                if (alert2 != null) {
                                    Boxing.boxBoolean(list7.add(alert2));
                                }
                            }
                            int i22 = i;
                            complexProductCommon5 = complexProductCommon4;
                            detailsInstrumentUIModel8 = detailsInstrumentUIModel7;
                            SectionInstrumentDetail.Header header42 = header3;
                            list8 = list6;
                            m18925getActiveRecurringPlan5Wa45Hg = m18925getActiveRecurringPlan5Wa45Hg(detailsInstrumentUIModel8);
                            if (m18925getActiveRecurringPlan5Wa45Hg != null) {
                                Boxing.boxBoolean(list7.add(SectionInstrumentDetail.ActiveRecurringPlan.m18936boximpl(m18925getActiveRecurringPlan5Wa45Hg)));
                            }
                            if (potentialRecurringPlan != null) {
                                Boxing.boxBoolean(list7.add(potentialRecurringPlan));
                            }
                            investmentSection = getInvestmentSection(detailsInstrumentUIModel8);
                            if (investmentSection != null) {
                                Boxing.boxBoolean(list7.add(investmentSection));
                            }
                            overview = getOverview(detailsInstrumentUIModel8);
                            if (overview != null) {
                                Boxing.boxBoolean(list7.add(overview));
                            }
                            details = getDetails(detailsInstrumentUIModel8);
                            if (details != null) {
                                Boxing.boxBoolean(list7.add(details));
                            }
                            certificateData = getCertificateData(complexProductCommon5);
                            if (certificateData != null) {
                                triple6 = triple5;
                                list7.add(certificateData.getFirst());
                                Boxing.boxBoolean(list7.add(certificateData.getSecond()));
                            } else {
                                triple6 = triple5;
                            }
                            String id = portfolioDefinition3 != null ? portfolioDefinition3.getId() : null;
                            instrumentDetailsViewModel$addSection$1.L$0 = SpillingKt.nullOutSpilledVariable(triple6);
                            instrumentDetailsViewModel$addSection$1.L$1 = detailsInstrumentUIModel8;
                            instrumentDetailsViewModel$addSection$1.L$2 = SpillingKt.nullOutSpilledVariable(portfolioDefinition3);
                            instrumentDetailsViewModel$addSection$1.L$3 = SpillingKt.nullOutSpilledVariable(investmentStrategyEntity3);
                            instrumentDetailsViewModel$addSection$1.L$4 = portfolioTypeEntity3;
                            instrumentDetailsViewModel$addSection$1.L$5 = list8;
                            instrumentDetailsViewModel$addSection$1.L$6 = userEntity3;
                            instrumentDetailsViewModel$addSection$1.L$7 = complexProductCommon5;
                            instrumentDetailsViewModel$addSection$1.L$8 = list7;
                            instrumentDetailsViewModel$addSection$1.L$9 = SpillingKt.nullOutSpilledVariable(header42);
                            instrumentDetailsViewModel$addSection$1.L$10 = SpillingKt.nullOutSpilledVariable(potentialRecurringPlan);
                            str = null;
                            instrumentDetailsViewModel$addSection$1.L$11 = null;
                            instrumentDetailsViewModel$addSection$1.I$0 = i22;
                            instrumentDetailsViewModel$addSection$1.label = 6;
                            obj = getCorporateActions(id, instrumentDetailsViewModel$addSection$1);
                            if (obj != coroutine_suspended) {
                                list9 = list7;
                                portfolioTypeEntity4 = portfolioTypeEntity3;
                                List list11 = list8;
                                corporateActionsCalendar = (SectionInstrumentDetail.CorporateActionsCalendar) obj;
                                if (corporateActionsCalendar != null) {
                                    Boxing.boxBoolean(list9.add(corporateActionsCalendar));
                                }
                                certificateStats = getCertificateStats(complexProductCommon5);
                                if (certificateStats != null) {
                                    Boxing.boxBoolean(list9.add(certificateStats));
                                }
                                sectorAndGeography = getSectorAndGeography(detailsInstrumentUIModel8.getDetailedInstrumentEntity());
                                if (sectorAndGeography != null) {
                                    Boxing.boxBoolean(list9.add(sectorAndGeography));
                                }
                                aboutInfo = getAboutInfo(detailsInstrumentUIModel8);
                                if (aboutInfo != null) {
                                    Boxing.boxBoolean(list9.add(aboutInfo));
                                }
                                detailsInstrumentUIModel9 = this.uiInstrumentDetail;
                                if (detailsInstrumentUIModel9 != null && (detailedInstrumentEntity4 = detailsInstrumentUIModel9.getDetailedInstrumentEntity()) != null && !detailedInstrumentEntity4.isGSachs() && !this.isDiscretionary && (feesDetail = getFeesDetail(portfolioTypeEntity4, userEntity3)) != null) {
                                    Boxing.boxBoolean(list9.add(feesDetail));
                                }
                                certificateCost = getCertificateCost(complexProductCommon5);
                                if (certificateCost != null) {
                                    Boxing.boxBoolean(list9.add(certificateCost));
                                }
                                kiidInvestorInformation = getKiidInvestorInformation();
                                if (kiidInvestorInformation != null) {
                                    Boxing.boxBoolean(list9.add(kiidInvestorInformation));
                                }
                                kiidInformationDocument = getKiidInformationDocument();
                                if (kiidInformationDocument != null) {
                                    Boxing.boxBoolean(list9.add(kiidInformationDocument));
                                }
                                detailedInstrumentEntity3 = detailsInstrumentUIModel8.getDetailedInstrumentEntity();
                                if (detailedInstrumentEntity3 != null && detailedInstrumentEntity3.isGSachs() && (certificateBrochure = getCertificateBrochure()) != null) {
                                    Boxing.boxBoolean(list9.add(certificateBrochure));
                                }
                                DetailsInstrumentUIModel detailsInstrumentUIModel11 = this.uiInstrumentDetail;
                                isin = (detailsInstrumentUIModel11 != null || (portfolioBasedStock = detailsInstrumentUIModel11.getPortfolioBasedStock()) == null) ? str : portfolioBasedStock.getIsin();
                                if (isin == null) {
                                    isin = "";
                                }
                                InstrumentDetailState.Error error = new InstrumentDetailState.InstrumentContentState(isin, list11, false, 4, null);
                                this._instrumentDetailSections.tryEmit(error);
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        }
                        potentialRecurringPlan2 = null;
                        UserEntity userEntity42 = userEntity2;
                        header3 = header2;
                        triple5 = triple4;
                        investmentStrategyEntity3 = investmentStrategyEntity2;
                        userEntity3 = userEntity42;
                        PortfolioTypeEntity portfolioTypeEntity52 = portfolioTypeEntity2;
                        complexProductCommon4 = complexProductCommon3;
                        detailsInstrumentUIModel7 = detailsInstrumentUIModel6;
                        portfolioTypeEntity3 = portfolioTypeEntity52;
                        portfolioDefinition3 = portfolioDefinition2;
                        list6 = list5;
                        list7 = list4;
                        potentialRecurringPlan = potentialRecurringPlan2;
                        if (potentialRecurringPlan == null) {
                        }
                        int i222 = i;
                        complexProductCommon5 = complexProductCommon4;
                        detailsInstrumentUIModel8 = detailsInstrumentUIModel7;
                        SectionInstrumentDetail.Header header422 = header3;
                        list8 = list6;
                        m18925getActiveRecurringPlan5Wa45Hg = m18925getActiveRecurringPlan5Wa45Hg(detailsInstrumentUIModel8);
                        if (m18925getActiveRecurringPlan5Wa45Hg != null) {
                        }
                        if (potentialRecurringPlan != null) {
                        }
                        investmentSection = getInvestmentSection(detailsInstrumentUIModel8);
                        if (investmentSection != null) {
                        }
                        overview = getOverview(detailsInstrumentUIModel8);
                        if (overview != null) {
                        }
                        details = getDetails(detailsInstrumentUIModel8);
                        if (details != null) {
                        }
                        certificateData = getCertificateData(complexProductCommon5);
                        if (certificateData != null) {
                        }
                        if (portfolioDefinition3 != null) {
                        }
                        instrumentDetailsViewModel$addSection$1.L$0 = SpillingKt.nullOutSpilledVariable(triple6);
                        instrumentDetailsViewModel$addSection$1.L$1 = detailsInstrumentUIModel8;
                        instrumentDetailsViewModel$addSection$1.L$2 = SpillingKt.nullOutSpilledVariable(portfolioDefinition3);
                        instrumentDetailsViewModel$addSection$1.L$3 = SpillingKt.nullOutSpilledVariable(investmentStrategyEntity3);
                        instrumentDetailsViewModel$addSection$1.L$4 = portfolioTypeEntity3;
                        instrumentDetailsViewModel$addSection$1.L$5 = list8;
                        instrumentDetailsViewModel$addSection$1.L$6 = userEntity3;
                        instrumentDetailsViewModel$addSection$1.L$7 = complexProductCommon5;
                        instrumentDetailsViewModel$addSection$1.L$8 = list7;
                        instrumentDetailsViewModel$addSection$1.L$9 = SpillingKt.nullOutSpilledVariable(header422);
                        instrumentDetailsViewModel$addSection$1.L$10 = SpillingKt.nullOutSpilledVariable(potentialRecurringPlan);
                        str = null;
                        instrumentDetailsViewModel$addSection$1.L$11 = null;
                        instrumentDetailsViewModel$addSection$1.I$0 = i222;
                        instrumentDetailsViewModel$addSection$1.label = 6;
                        obj = getCorporateActions(id, instrumentDetailsViewModel$addSection$1);
                        if (obj != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    case 1:
                        i = instrumentDetailsViewModel$addSection$1.I$0;
                        arrayList = (List) instrumentDetailsViewModel$addSection$1.L$8;
                        complexProductCommon = (GetComplexProductMetaDataUseCase.ComplexProductCommon) instrumentDetailsViewModel$addSection$1.L$7;
                        cachedUserEntity = (UserEntity) instrumentDetailsViewModel$addSection$1.L$6;
                        list = (List) instrumentDetailsViewModel$addSection$1.L$5;
                        component3 = (PortfolioTypeEntity) instrumentDetailsViewModel$addSection$1.L$4;
                        component2 = (InvestmentStrategyEntity) instrumentDetailsViewModel$addSection$1.L$3;
                        component1 = (PortfolioDefinition) instrumentDetailsViewModel$addSection$1.L$2;
                        detailsInstrumentUIModel2 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$addSection$1.L$1;
                        triple2 = (Triple) instrumentDetailsViewModel$addSection$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        alert = (SectionInstrumentDetail.Alert) obj;
                        if (alert != null) {
                        }
                        header = getHeader(detailsInstrumentUIModel2.getDetailedInstrumentEntity());
                        if (header != null) {
                        }
                        instrumentDetailsViewModel$addSection$1.L$0 = SpillingKt.nullOutSpilledVariable(triple2);
                        instrumentDetailsViewModel$addSection$1.L$1 = detailsInstrumentUIModel2;
                        instrumentDetailsViewModel$addSection$1.L$2 = component1;
                        instrumentDetailsViewModel$addSection$1.L$3 = component2;
                        instrumentDetailsViewModel$addSection$1.L$4 = component3;
                        instrumentDetailsViewModel$addSection$1.L$5 = list;
                        instrumentDetailsViewModel$addSection$1.L$6 = cachedUserEntity;
                        instrumentDetailsViewModel$addSection$1.L$7 = complexProductCommon;
                        instrumentDetailsViewModel$addSection$1.L$8 = arrayList;
                        instrumentDetailsViewModel$addSection$1.L$9 = header;
                        instrumentDetailsViewModel$addSection$1.I$0 = i;
                        instrumentDetailsViewModel$addSection$1.label = 2;
                        performanceData = getPerformanceData(detailsInstrumentUIModel2, component2, instrumentDetailsViewModel$addSection$1);
                        if (performanceData != coroutine_suspended) {
                        }
                        break;
                    case 2:
                        i = instrumentDetailsViewModel$addSection$1.I$0;
                        header2 = (SectionInstrumentDetail.Header) instrumentDetailsViewModel$addSection$1.L$9;
                        list3 = (List) instrumentDetailsViewModel$addSection$1.L$8;
                        complexProductCommon2 = (GetComplexProductMetaDataUseCase.ComplexProductCommon) instrumentDetailsViewModel$addSection$1.L$7;
                        userEntity = (UserEntity) instrumentDetailsViewModel$addSection$1.L$6;
                        list2 = (List) instrumentDetailsViewModel$addSection$1.L$5;
                        portfolioTypeEntity = (PortfolioTypeEntity) instrumentDetailsViewModel$addSection$1.L$4;
                        investmentStrategyEntity = (InvestmentStrategyEntity) instrumentDetailsViewModel$addSection$1.L$3;
                        portfolioDefinition = (PortfolioDefinition) instrumentDetailsViewModel$addSection$1.L$2;
                        detailsInstrumentUIModel4 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$addSection$1.L$1;
                        triple3 = (Triple) instrumentDetailsViewModel$addSection$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        list3.add((SectionInstrumentDetail) obj);
                        detailsInstrumentUIModel5 = this.uiInstrumentDetail;
                        if (detailsInstrumentUIModel5 != null) {
                        }
                        list4 = list3;
                        complexProductCommon3 = complexProductCommon2;
                        userEntity2 = userEntity;
                        list5 = list2;
                        portfolioTypeEntity2 = portfolioTypeEntity;
                        investmentStrategyEntity2 = investmentStrategyEntity;
                        portfolioDefinition2 = portfolioDefinition;
                        detailsInstrumentUIModel6 = detailsInstrumentUIModel4;
                        triple4 = triple3;
                        if (header2 == null) {
                        }
                        break;
                    case 3:
                        int i3 = instrumentDetailsViewModel$addSection$1.I$1;
                        i = instrumentDetailsViewModel$addSection$1.I$0;
                        header2 = (SectionInstrumentDetail.Header) instrumentDetailsViewModel$addSection$1.L$9;
                        list3 = (List) instrumentDetailsViewModel$addSection$1.L$8;
                        complexProductCommon2 = (GetComplexProductMetaDataUseCase.ComplexProductCommon) instrumentDetailsViewModel$addSection$1.L$7;
                        userEntity = (UserEntity) instrumentDetailsViewModel$addSection$1.L$6;
                        list2 = (List) instrumentDetailsViewModel$addSection$1.L$5;
                        portfolioTypeEntity = (PortfolioTypeEntity) instrumentDetailsViewModel$addSection$1.L$4;
                        investmentStrategyEntity = (InvestmentStrategyEntity) instrumentDetailsViewModel$addSection$1.L$3;
                        portfolioDefinition = (PortfolioDefinition) instrumentDetailsViewModel$addSection$1.L$2;
                        detailsInstrumentUIModel4 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$addSection$1.L$1;
                        triple3 = (Triple) instrumentDetailsViewModel$addSection$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        Boxing.boxBoolean(list3.add((SectionInstrumentDetail) obj));
                        list4 = list3;
                        complexProductCommon3 = complexProductCommon2;
                        userEntity2 = userEntity;
                        list5 = list2;
                        portfolioTypeEntity2 = portfolioTypeEntity;
                        investmentStrategyEntity2 = investmentStrategyEntity;
                        portfolioDefinition2 = portfolioDefinition;
                        detailsInstrumentUIModel6 = detailsInstrumentUIModel4;
                        triple4 = triple3;
                        if (header2 == null) {
                        }
                        break;
                    case 4:
                        int i4 = instrumentDetailsViewModel$addSection$1.I$2;
                        int i5 = instrumentDetailsViewModel$addSection$1.I$1;
                        i = instrumentDetailsViewModel$addSection$1.I$0;
                        header2 = (SectionInstrumentDetail.Header) instrumentDetailsViewModel$addSection$1.L$9;
                        list4 = (List) instrumentDetailsViewModel$addSection$1.L$8;
                        complexProductCommon3 = (GetComplexProductMetaDataUseCase.ComplexProductCommon) instrumentDetailsViewModel$addSection$1.L$7;
                        userEntity2 = (UserEntity) instrumentDetailsViewModel$addSection$1.L$6;
                        list5 = (List) instrumentDetailsViewModel$addSection$1.L$5;
                        portfolioTypeEntity2 = (PortfolioTypeEntity) instrumentDetailsViewModel$addSection$1.L$4;
                        investmentStrategyEntity2 = (InvestmentStrategyEntity) instrumentDetailsViewModel$addSection$1.L$3;
                        portfolioDefinition2 = (PortfolioDefinition) instrumentDetailsViewModel$addSection$1.L$2;
                        detailsInstrumentUIModel6 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$addSection$1.L$1;
                        triple4 = (Triple) instrumentDetailsViewModel$addSection$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        potentialRecurringPlan2 = (SectionInstrumentDetail.PotentialRecurringPlan) obj;
                        UserEntity userEntity422 = userEntity2;
                        header3 = header2;
                        triple5 = triple4;
                        investmentStrategyEntity3 = investmentStrategyEntity2;
                        userEntity3 = userEntity422;
                        PortfolioTypeEntity portfolioTypeEntity522 = portfolioTypeEntity2;
                        complexProductCommon4 = complexProductCommon3;
                        detailsInstrumentUIModel7 = detailsInstrumentUIModel6;
                        portfolioTypeEntity3 = portfolioTypeEntity522;
                        portfolioDefinition3 = portfolioDefinition2;
                        list6 = list5;
                        list7 = list4;
                        potentialRecurringPlan = potentialRecurringPlan2;
                        if (potentialRecurringPlan == null) {
                        }
                        int i2222 = i;
                        complexProductCommon5 = complexProductCommon4;
                        detailsInstrumentUIModel8 = detailsInstrumentUIModel7;
                        SectionInstrumentDetail.Header header4222 = header3;
                        list8 = list6;
                        m18925getActiveRecurringPlan5Wa45Hg = m18925getActiveRecurringPlan5Wa45Hg(detailsInstrumentUIModel8);
                        if (m18925getActiveRecurringPlan5Wa45Hg != null) {
                        }
                        if (potentialRecurringPlan != null) {
                        }
                        investmentSection = getInvestmentSection(detailsInstrumentUIModel8);
                        if (investmentSection != null) {
                        }
                        overview = getOverview(detailsInstrumentUIModel8);
                        if (overview != null) {
                        }
                        details = getDetails(detailsInstrumentUIModel8);
                        if (details != null) {
                        }
                        certificateData = getCertificateData(complexProductCommon5);
                        if (certificateData != null) {
                        }
                        if (portfolioDefinition3 != null) {
                        }
                        instrumentDetailsViewModel$addSection$1.L$0 = SpillingKt.nullOutSpilledVariable(triple6);
                        instrumentDetailsViewModel$addSection$1.L$1 = detailsInstrumentUIModel8;
                        instrumentDetailsViewModel$addSection$1.L$2 = SpillingKt.nullOutSpilledVariable(portfolioDefinition3);
                        instrumentDetailsViewModel$addSection$1.L$3 = SpillingKt.nullOutSpilledVariable(investmentStrategyEntity3);
                        instrumentDetailsViewModel$addSection$1.L$4 = portfolioTypeEntity3;
                        instrumentDetailsViewModel$addSection$1.L$5 = list8;
                        instrumentDetailsViewModel$addSection$1.L$6 = userEntity3;
                        instrumentDetailsViewModel$addSection$1.L$7 = complexProductCommon5;
                        instrumentDetailsViewModel$addSection$1.L$8 = list7;
                        instrumentDetailsViewModel$addSection$1.L$9 = SpillingKt.nullOutSpilledVariable(header4222);
                        instrumentDetailsViewModel$addSection$1.L$10 = SpillingKt.nullOutSpilledVariable(potentialRecurringPlan);
                        str = null;
                        instrumentDetailsViewModel$addSection$1.L$11 = null;
                        instrumentDetailsViewModel$addSection$1.I$0 = i2222;
                        instrumentDetailsViewModel$addSection$1.label = 6;
                        obj = getCorporateActions(id, instrumentDetailsViewModel$addSection$1);
                        if (obj != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    case 5:
                        i = instrumentDetailsViewModel$addSection$1.I$0;
                        potentialRecurringPlan = (SectionInstrumentDetail.PotentialRecurringPlan) instrumentDetailsViewModel$addSection$1.L$10;
                        header3 = (SectionInstrumentDetail.Header) instrumentDetailsViewModel$addSection$1.L$9;
                        list7 = (List) instrumentDetailsViewModel$addSection$1.L$8;
                        complexProductCommon4 = (GetComplexProductMetaDataUseCase.ComplexProductCommon) instrumentDetailsViewModel$addSection$1.L$7;
                        userEntity3 = (UserEntity) instrumentDetailsViewModel$addSection$1.L$6;
                        list6 = (List) instrumentDetailsViewModel$addSection$1.L$5;
                        portfolioTypeEntity3 = (PortfolioTypeEntity) instrumentDetailsViewModel$addSection$1.L$4;
                        investmentStrategyEntity3 = (InvestmentStrategyEntity) instrumentDetailsViewModel$addSection$1.L$3;
                        portfolioDefinition3 = (PortfolioDefinition) instrumentDetailsViewModel$addSection$1.L$2;
                        detailsInstrumentUIModel7 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$addSection$1.L$1;
                        triple5 = (Triple) instrumentDetailsViewModel$addSection$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        alert2 = (SectionInstrumentDetail.Alert) obj;
                        if (alert2 != null) {
                        }
                        int i22222 = i;
                        complexProductCommon5 = complexProductCommon4;
                        detailsInstrumentUIModel8 = detailsInstrumentUIModel7;
                        SectionInstrumentDetail.Header header42222 = header3;
                        list8 = list6;
                        m18925getActiveRecurringPlan5Wa45Hg = m18925getActiveRecurringPlan5Wa45Hg(detailsInstrumentUIModel8);
                        if (m18925getActiveRecurringPlan5Wa45Hg != null) {
                        }
                        if (potentialRecurringPlan != null) {
                        }
                        investmentSection = getInvestmentSection(detailsInstrumentUIModel8);
                        if (investmentSection != null) {
                        }
                        overview = getOverview(detailsInstrumentUIModel8);
                        if (overview != null) {
                        }
                        details = getDetails(detailsInstrumentUIModel8);
                        if (details != null) {
                        }
                        certificateData = getCertificateData(complexProductCommon5);
                        if (certificateData != null) {
                        }
                        if (portfolioDefinition3 != null) {
                        }
                        instrumentDetailsViewModel$addSection$1.L$0 = SpillingKt.nullOutSpilledVariable(triple6);
                        instrumentDetailsViewModel$addSection$1.L$1 = detailsInstrumentUIModel8;
                        instrumentDetailsViewModel$addSection$1.L$2 = SpillingKt.nullOutSpilledVariable(portfolioDefinition3);
                        instrumentDetailsViewModel$addSection$1.L$3 = SpillingKt.nullOutSpilledVariable(investmentStrategyEntity3);
                        instrumentDetailsViewModel$addSection$1.L$4 = portfolioTypeEntity3;
                        instrumentDetailsViewModel$addSection$1.L$5 = list8;
                        instrumentDetailsViewModel$addSection$1.L$6 = userEntity3;
                        instrumentDetailsViewModel$addSection$1.L$7 = complexProductCommon5;
                        instrumentDetailsViewModel$addSection$1.L$8 = list7;
                        instrumentDetailsViewModel$addSection$1.L$9 = SpillingKt.nullOutSpilledVariable(header42222);
                        instrumentDetailsViewModel$addSection$1.L$10 = SpillingKt.nullOutSpilledVariable(potentialRecurringPlan);
                        str = null;
                        instrumentDetailsViewModel$addSection$1.L$11 = null;
                        instrumentDetailsViewModel$addSection$1.I$0 = i22222;
                        instrumentDetailsViewModel$addSection$1.label = 6;
                        obj = getCorporateActions(id, instrumentDetailsViewModel$addSection$1);
                        if (obj != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    case 6:
                        int i6 = instrumentDetailsViewModel$addSection$1.I$0;
                        list9 = (List) instrumentDetailsViewModel$addSection$1.L$8;
                        complexProductCommon5 = (GetComplexProductMetaDataUseCase.ComplexProductCommon) instrumentDetailsViewModel$addSection$1.L$7;
                        UserEntity userEntity5 = (UserEntity) instrumentDetailsViewModel$addSection$1.L$6;
                        list8 = (List) instrumentDetailsViewModel$addSection$1.L$5;
                        portfolioTypeEntity4 = (PortfolioTypeEntity) instrumentDetailsViewModel$addSection$1.L$4;
                        detailsInstrumentUIModel8 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$addSection$1.L$1;
                        ResultKt.throwOnFailure(obj);
                        userEntity3 = userEntity5;
                        str = null;
                        List list112 = list8;
                        corporateActionsCalendar = (SectionInstrumentDetail.CorporateActionsCalendar) obj;
                        if (corporateActionsCalendar != null) {
                        }
                        certificateStats = getCertificateStats(complexProductCommon5);
                        if (certificateStats != null) {
                        }
                        sectorAndGeography = getSectorAndGeography(detailsInstrumentUIModel8.getDetailedInstrumentEntity());
                        if (sectorAndGeography != null) {
                        }
                        aboutInfo = getAboutInfo(detailsInstrumentUIModel8);
                        if (aboutInfo != null) {
                        }
                        detailsInstrumentUIModel9 = this.uiInstrumentDetail;
                        if (detailsInstrumentUIModel9 != null) {
                            Boxing.boxBoolean(list9.add(feesDetail));
                            break;
                        }
                        certificateCost = getCertificateCost(complexProductCommon5);
                        if (certificateCost != null) {
                        }
                        kiidInvestorInformation = getKiidInvestorInformation();
                        if (kiidInvestorInformation != null) {
                        }
                        kiidInformationDocument = getKiidInformationDocument();
                        if (kiidInformationDocument != null) {
                        }
                        detailedInstrumentEntity3 = detailsInstrumentUIModel8.getDetailedInstrumentEntity();
                        if (detailedInstrumentEntity3 != null) {
                            Boxing.boxBoolean(list9.add(certificateBrochure));
                            break;
                        }
                        DetailsInstrumentUIModel detailsInstrumentUIModel112 = this.uiInstrumentDetail;
                        if (detailsInstrumentUIModel112 != null) {
                            break;
                        }
                        if (isin == null) {
                        }
                        InstrumentDetailState.Error error2 = new InstrumentDetailState.InstrumentContentState(isin, list112, false, 4, null);
                        this._instrumentDetailSections.tryEmit(error2);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        instrumentDetailsViewModel$addSection$1 = new InstrumentDetailsViewModel$addSection$1(this, continuation);
        Object obj2 = instrumentDetailsViewModel$addSection$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (instrumentDetailsViewModel$addSection$1.label) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.animationCache.clear();
        this._navigationEffect.tryEmit(InstrumentDetailScreenAction.None.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getStickyBanner(DetailedInstrumentEntity detailedInstrumentEntity, Continuation<? super SectionInstrumentDetail.Alert> continuation) {
        InstrumentDetailsViewModel$getStickyBanner$1 instrumentDetailsViewModel$getStickyBanner$1;
        Object obj;
        int i;
        if (continuation instanceof InstrumentDetailsViewModel$getStickyBanner$1) {
            instrumentDetailsViewModel$getStickyBanner$1 = (InstrumentDetailsViewModel$getStickyBanner$1) continuation;
            if ((instrumentDetailsViewModel$getStickyBanner$1.label & Integer.MIN_VALUE) != 0) {
                instrumentDetailsViewModel$getStickyBanner$1.label -= Integer.MIN_VALUE;
                obj = instrumentDetailsViewModel$getStickyBanner$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentDetailsViewModel$getStickyBanner$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (detailedInstrumentEntity != null) {
                        UserEntity cachedUserEntity = this.userDataSource.getCachedUserEntity();
                        int i2 = (cachedUserEntity != null ? cachedUserEntity.getPlatform() : null) == PlatformEntity.GB ? 1 : 0;
                        if (i2 != 0) {
                            ShouldShowEtnAlertUseCase shouldShowEtnAlertUseCase = this.shouldShowEtnAlertUseCase;
                            instrumentDetailsViewModel$getStickyBanner$1.L$0 = SpillingKt.nullOutSpilledVariable(detailedInstrumentEntity);
                            instrumentDetailsViewModel$getStickyBanner$1.L$1 = SpillingKt.nullOutSpilledVariable(detailedInstrumentEntity);
                            instrumentDetailsViewModel$getStickyBanner$1.I$0 = 0;
                            instrumentDetailsViewModel$getStickyBanner$1.I$1 = i2;
                            instrumentDetailsViewModel$getStickyBanner$1.label = 1;
                            obj = shouldShowEtnAlertUseCase.execute2(detailedInstrumentEntity, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) instrumentDetailsViewModel$getStickyBanner$1);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return null;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = instrumentDetailsViewModel$getStickyBanner$1.I$1;
                int i4 = instrumentDetailsViewModel$getStickyBanner$1.I$0;
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(((Either) obj).getOrNull(), Boxing.boxBoolean(true))) {
                    return new SectionInstrumentDetail.Alert(new NotificationUiModel(NotificationType.Tip.INSTANCE, null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14977getPortfolioAssetsInstrumentAlertEtnJxLJQgU(), new MfSParam[0]), null, null, new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit stickyBanner$lambda$33$lambda$32;
                            stickyBanner$lambda$33$lambda$32 = InstrumentDetailsViewModel.getStickyBanner$lambda$33$lambda$32(InstrumentDetailsViewModel.this, (View) obj2);
                            return stickyBanner$lambda$33$lambda$32;
                        }
                    }, null, 90, null), true);
                }
                return null;
            }
        }
        instrumentDetailsViewModel$getStickyBanner$1 = new InstrumentDetailsViewModel$getStickyBanner$1(this, continuation);
        obj = instrumentDetailsViewModel$getStickyBanner$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentDetailsViewModel$getStickyBanner$1.label;
        if (i != 0) {
        }
        if (Intrinsics.areEqual(((Either) obj).getOrNull(), Boxing.boxBoolean(true))) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getStickyBanner$lambda$33$lambda$32(InstrumentDetailsViewModel instrumentDetailsViewModel, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        instrumentDetailsViewModel._navigationEffect.tryEmit(new InstrumentDetailScreenAction.Navigate(new AppRoute.ModalRouteContactUs(null, null, null, false, 15, null)));
        return Unit.INSTANCE;
    }

    public final SectionInstrumentDetail.Header getHeader(DetailedInstrumentEntity detailedInstrumentEntity) {
        int i;
        if (detailedInstrumentEntity == null) {
            return null;
        }
        String displayName = this.isDiscretionary ? detailedInstrumentEntity.getDisplayName() : detailedInstrumentEntity.getName();
        String str = InstrumentUtils.INSTANCE.getAssetTypeDescription(detailedInstrumentEntity) + " • " + detailedInstrumentEntity.getIsin();
        String logo = detailedInstrumentEntity.getLogo();
        switch (WhenMappings.$EnumSwitchMapping$1[detailedInstrumentEntity.getAssetType().ordinal()]) {
            case 1:
                i = R.drawable.ic_placeholder_etf;
                break;
            case 2:
                i = R.drawable.ic_placeholder_bond;
                break;
            case 3:
                i = R.drawable.ic_placeholder_cert;
                break;
            case 4:
                i = R.drawable.ic_placeholder_mf;
                break;
            case 5:
                i = R.drawable.ic_placeholder_right;
                break;
            case 6:
                i = R.drawable.ic_placeholder_stock;
                break;
            default:
                i = R.drawable.ic_placeholder_etf;
                break;
        }
        int i2 = i;
        String isin = detailedInstrumentEntity.getIsin();
        return new SectionInstrumentDetail.Header(displayName, null, str, logo, i2, !StringsKt.isBlank(isin) ? isin : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0125, code lost:
    
        if (r3 != null) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPerformanceData(DetailsInstrumentUIModel detailsInstrumentUIModel, InvestmentStrategyEntity investmentStrategyEntity, Continuation<? super SectionInstrumentDetail.PerformanceChart> continuation) {
        InstrumentDetailsViewModel$getPerformanceData$1 instrumentDetailsViewModel$getPerformanceData$1;
        int i;
        TimeFrameType timeFrameType;
        TimeFrameType timeFrameType2;
        DetailsInstrumentUIModel detailsInstrumentUIModel2;
        final HistoriesUIModel.Histories histories;
        HistoriesUIModel.Histories.PriceUnit priceUnit;
        PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener;
        PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener2;
        List<String> emptyList;
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailedInstrumentEntity.InstrumentPrice price;
        Boolean bool;
        boolean z;
        List<HistoryMarketPriceEntity> series;
        HistoryMarketPriceEntity historyMarketPriceEntity;
        UIMarketStatus marketStatus;
        List<HistoryMarketPriceEntity> series2;
        DetailedInstrumentEntity.InstrumentPrice price2;
        Double previousEndOfDay;
        if (continuation instanceof InstrumentDetailsViewModel$getPerformanceData$1) {
            instrumentDetailsViewModel$getPerformanceData$1 = (InstrumentDetailsViewModel$getPerformanceData$1) continuation;
            if ((instrumentDetailsViewModel$getPerformanceData$1.label & Integer.MIN_VALUE) != 0) {
                instrumentDetailsViewModel$getPerformanceData$1.label -= Integer.MIN_VALUE;
                Object obj = instrumentDetailsViewModel$getPerformanceData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentDetailsViewModel$getPerformanceData$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = WhenMappings.$EnumSwitchMapping$2[investmentStrategyEntity.ordinal()];
                    if (i2 == 1 || i2 == 2 || i2 == 3) {
                        timeFrameType = TimeFrameType.Discretionary;
                    } else {
                        if (i2 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        timeFrameType = TimeFrameType.XO;
                    }
                    instrumentDetailsViewModel$getPerformanceData$1.L$0 = detailsInstrumentUIModel;
                    instrumentDetailsViewModel$getPerformanceData$1.L$1 = SpillingKt.nullOutSpilledVariable(investmentStrategyEntity);
                    instrumentDetailsViewModel$getPerformanceData$1.L$2 = timeFrameType;
                    instrumentDetailsViewModel$getPerformanceData$1.label = 1;
                    Object historyMarketPrice = getHistoryMarketPrice(instrumentDetailsViewModel$getPerformanceData$1);
                    if (historyMarketPrice == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    timeFrameType2 = timeFrameType;
                    obj = historyMarketPrice;
                    detailsInstrumentUIModel2 = detailsInstrumentUIModel;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    timeFrameType2 = (TimeFrameType) instrumentDetailsViewModel$getPerformanceData$1.L$2;
                    detailsInstrumentUIModel2 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$getPerformanceData$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                HistoriesUIModel historiesUIModel = (HistoriesUIModel) obj;
                HistoryMarketPriceEntity historyMarketPriceEntity2 = null;
                histories = !(historiesUIModel instanceof HistoriesUIModel.Histories) ? (HistoriesUIModel.Histories) historiesUIModel : null;
                EnumEntries<TimeFrame.Preset> entries = TimeFrame.Preset.getEntries();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : entries) {
                    if (((TimeFrame.Preset) obj2).visibilityByType(timeFrameType2, detailsInstrumentUIModel2.getPortfolioBasedStock().getAssetType())) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                DetailedInstrumentEntity detailedInstrumentEntity2 = detailsInstrumentUIModel2.getDetailedInstrumentEntity();
                BigDecimal bigDecimal = (detailedInstrumentEntity2 != null || (price2 = detailedInstrumentEntity2.getPrice()) == null || (previousEndOfDay = price2.getPreviousEndOfDay()) == null) ? null : new BigDecimal(String.valueOf(previousEndOfDay.doubleValue()));
                TimeFrame timeFrame = this.timeFrameSelected;
                priceUnit = histories == null ? histories.getPriceUnit() : null;
                if (!Intrinsics.areEqual(priceUnit, HistoriesUIModel.Histories.PriceUnit.Percentage.INSTANCE)) {
                    onPerformanceLinearChartListener2 = new PerformanceLinearChartView.OnPerformanceLinearChartListener() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$getPerformanceData$3
                        @Override // com.moneyfarm.ui.common.PerformanceLinearChartView.OnPerformanceLinearChartListener
                        public String formatHeadingPriceValue(BigDecimal value) {
                            InstrumentUtils instrumentUtils = InstrumentUtils.INSTANCE;
                            if (value == null) {
                                value = BigDecimal.ZERO;
                            }
                            Intrinsics.checkNotNull(value);
                            return InstrumentUtils.formatPercentageBasedInstrumentPrice$default(instrumentUtils, value, 0, 0, 6, null);
                        }

                        @Override // com.moneyfarm.ui.common.PerformanceLinearChartView.OnPerformanceLinearChartListener
                        public String formatHeadingPriceValue(double value, int decimals, boolean showSymbol) {
                            return InstrumentUtils.formatPercentageBasedInstrumentPrice$default(InstrumentUtils.INSTANCE, Double.valueOf(value), 0, decimals, 2, null);
                        }
                    };
                } else if (priceUnit instanceof HistoriesUIModel.Histories.PriceUnit.CurrencyValue) {
                    onPerformanceLinearChartListener2 = new PerformanceLinearChartView.OnPerformanceLinearChartListener() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$getPerformanceData$4
                        @Override // com.moneyfarm.ui.common.PerformanceLinearChartView.OnPerformanceLinearChartListener
                        public String formatHeadingPriceValue(BigDecimal value) {
                            InstrumentUtils instrumentUtils = InstrumentUtils.INSTANCE;
                            if (value == null) {
                                value = BigDecimal.ZERO;
                            }
                            Intrinsics.checkNotNull(value);
                            return InstrumentUtils.formatCurrencyBasedInstrumentPrice$default(instrumentUtils, value, 0, 0, ((HistoriesUIModel.Histories.PriceUnit.CurrencyValue) HistoriesUIModel.Histories.this.getPriceUnit()).getCurrency(), 6, null);
                        }

                        @Override // com.moneyfarm.ui.common.PerformanceLinearChartView.OnPerformanceLinearChartListener
                        public String formatHeadingPriceValue(double value, int decimals, boolean showSymbol) {
                            return InstrumentUtils.formatCurrencyBasedInstrumentPrice$default(InstrumentUtils.INSTANCE, Double.valueOf(value), 0, decimals, ((HistoriesUIModel.Histories.PriceUnit.CurrencyValue) HistoriesUIModel.Histories.this.getPriceUnit()).getCurrency(), 2, null);
                        }

                        @Override // com.moneyfarm.ui.common.PerformanceLinearChartView.OnPerformanceLinearChartListener
                        public String formatPriceAxisValue(float value) {
                            return MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, value, false, false, ((HistoriesUIModel.Histories.PriceUnit.CurrencyValue) HistoriesUIModel.Histories.this.getPriceUnit()).getCurrency(), false, 22, (Object) null);
                        }
                    };
                } else {
                    onPerformanceLinearChartListener = null;
                    boolean dataSourceIsVisible = dataSourceIsVisible();
                    if (histories != null && (series2 = histories.getSeries()) != null) {
                        ChartUtils chartUtils = ChartUtils.INSTANCE;
                        TimeFrame timeFrame2 = this.timeFrameSelected;
                        DetailsInstrumentUIModel detailsInstrumentUIModel3 = this.uiInstrumentDetail;
                        emptyList = chartUtils.getLegendMappedPoints(series2, timeFrame2, detailsInstrumentUIModel3 == null ? detailsInstrumentUIModel3.getMarketStatus() : null);
                    }
                    emptyList = CollectionsKt.emptyList();
                    List<String> list = emptyList;
                    DetailsInstrumentUIModel detailsInstrumentUIModel4 = this.uiInstrumentDetail;
                    boolean z2 = ((detailsInstrumentUIModel4 != null || (marketStatus = detailsInstrumentUIModel4.getMarketStatus()) == null) ? null : marketStatus.getStatus()) == MarketStatus.Open;
                    if (histories != null && (series = histories.getSeries()) != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : series) {
                            if (!((HistoryMarketPriceEntity) obj3).isDummy()) {
                                arrayList3.add(obj3);
                            }
                        }
                        historyMarketPriceEntity = (HistoryMarketPriceEntity) CollectionsKt.lastOrNull((List) arrayList3);
                        if (historyMarketPriceEntity != null) {
                            historyMarketPriceEntity2 = historyMarketPriceEntity;
                            bool = this.animationCache.get(this.timeFrameSelected);
                            if (bool == null) {
                                bool.booleanValue();
                                this.animationCache.put(this.timeFrameSelected, Boxing.boxBoolean(false));
                                z = false;
                            } else {
                                this.animationCache.put(this.timeFrameSelected, Boxing.boxBoolean(true));
                                z = true;
                            }
                            return new SectionInstrumentDetail.PerformanceChart(timeFrame, bigDecimal, historiesUIModel, arrayList2, list, historyMarketPriceEntity2, limitChartPrice(), z2, dataSourceIsVisible, z, onPerformanceLinearChartListener);
                        }
                    }
                    detailedInstrumentEntity = detailsInstrumentUIModel2.getDetailedInstrumentEntity();
                    if (detailedInstrumentEntity != null && (price = detailedInstrumentEntity.getPrice()) != null) {
                        historyMarketPriceEntity2 = new HistoryMarketPriceEntity(Boxing.boxLong(System.currentTimeMillis()), new BigDecimal(String.valueOf(price.getCurrent())), false, 4, null);
                    }
                    bool = this.animationCache.get(this.timeFrameSelected);
                    if (bool == null) {
                    }
                    return new SectionInstrumentDetail.PerformanceChart(timeFrame, bigDecimal, historiesUIModel, arrayList2, list, historyMarketPriceEntity2, limitChartPrice(), z2, dataSourceIsVisible, z, onPerformanceLinearChartListener);
                }
                onPerformanceLinearChartListener = onPerformanceLinearChartListener2;
                boolean dataSourceIsVisible2 = dataSourceIsVisible();
                if (histories != null) {
                    ChartUtils chartUtils2 = ChartUtils.INSTANCE;
                    TimeFrame timeFrame22 = this.timeFrameSelected;
                    DetailsInstrumentUIModel detailsInstrumentUIModel32 = this.uiInstrumentDetail;
                    emptyList = chartUtils2.getLegendMappedPoints(series2, timeFrame22, detailsInstrumentUIModel32 == null ? detailsInstrumentUIModel32.getMarketStatus() : null);
                }
                emptyList = CollectionsKt.emptyList();
                List<String> list2 = emptyList;
                DetailsInstrumentUIModel detailsInstrumentUIModel42 = this.uiInstrumentDetail;
                if (((detailsInstrumentUIModel42 != null || (marketStatus = detailsInstrumentUIModel42.getMarketStatus()) == null) ? null : marketStatus.getStatus()) == MarketStatus.Open) {
                }
                if (histories != null) {
                    ArrayList arrayList32 = new ArrayList();
                    while (r1.hasNext()) {
                    }
                    historyMarketPriceEntity = (HistoryMarketPriceEntity) CollectionsKt.lastOrNull((List) arrayList32);
                    if (historyMarketPriceEntity != null) {
                    }
                }
                detailedInstrumentEntity = detailsInstrumentUIModel2.getDetailedInstrumentEntity();
                if (detailedInstrumentEntity != null) {
                    historyMarketPriceEntity2 = new HistoryMarketPriceEntity(Boxing.boxLong(System.currentTimeMillis()), new BigDecimal(String.valueOf(price.getCurrent())), false, 4, null);
                }
                bool = this.animationCache.get(this.timeFrameSelected);
                if (bool == null) {
                }
                return new SectionInstrumentDetail.PerformanceChart(timeFrame, bigDecimal, historiesUIModel, arrayList2, list2, historyMarketPriceEntity2, limitChartPrice(), z2, dataSourceIsVisible2, z, onPerformanceLinearChartListener);
            }
        }
        instrumentDetailsViewModel$getPerformanceData$1 = new InstrumentDetailsViewModel$getPerformanceData$1(this, continuation);
        Object obj4 = instrumentDetailsViewModel$getPerformanceData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentDetailsViewModel$getPerformanceData$1.label;
        if (i != 0) {
        }
        HistoriesUIModel historiesUIModel2 = (HistoriesUIModel) obj4;
        HistoryMarketPriceEntity historyMarketPriceEntity22 = null;
        if (!(historiesUIModel2 instanceof HistoriesUIModel.Histories)) {
        }
        EnumEntries<TimeFrame.Preset> entries2 = TimeFrame.Preset.getEntries();
        ArrayList arrayList4 = new ArrayList();
        while (r6.hasNext()) {
        }
        ArrayList arrayList22 = arrayList4;
        DetailedInstrumentEntity detailedInstrumentEntity22 = detailsInstrumentUIModel2.getDetailedInstrumentEntity();
        if (detailedInstrumentEntity22 != null) {
        }
        TimeFrame timeFrame3 = this.timeFrameSelected;
        if (histories == null) {
        }
        if (!Intrinsics.areEqual(priceUnit, HistoriesUIModel.Histories.PriceUnit.Percentage.INSTANCE)) {
        }
        onPerformanceLinearChartListener = onPerformanceLinearChartListener2;
        boolean dataSourceIsVisible22 = dataSourceIsVisible();
        if (histories != null) {
        }
        emptyList = CollectionsKt.emptyList();
        List<String> list22 = emptyList;
        DetailsInstrumentUIModel detailsInstrumentUIModel422 = this.uiInstrumentDetail;
        if (((detailsInstrumentUIModel422 != null || (marketStatus = detailsInstrumentUIModel422.getMarketStatus()) == null) ? null : marketStatus.getStatus()) == MarketStatus.Open) {
        }
        if (histories != null) {
        }
        detailedInstrumentEntity = detailsInstrumentUIModel2.getDetailedInstrumentEntity();
        if (detailedInstrumentEntity != null) {
        }
        bool = this.animationCache.get(this.timeFrameSelected);
        if (bool == null) {
        }
        return new SectionInstrumentDetail.PerformanceChart(timeFrame3, bigDecimal, historiesUIModel2, arrayList22, list22, historyMarketPriceEntity22, limitChartPrice(), z2, dataSourceIsVisible22, z, onPerformanceLinearChartListener);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0038, code lost:
    
        if (r0.length() > 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
    
        if (r0.length() > 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0060, code lost:
    
        if (r0.length() > 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r0.length() > 0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final SectionInstrumentDetail.Kiid getKiidInvestorInformation() {
        String keyInvestorInformationDocument;
        String m15227getPortfolioAssetsInstrumentKiidCtaJxLJQgU;
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailedInstrumentEntity detailedInstrumentEntity2;
        DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
        DetailedInstrumentEntity.Detail details = (detailsInstrumentUIModel == null || (detailedInstrumentEntity2 = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null) ? null : detailedInstrumentEntity2.getDetails();
        if (details instanceof DetailedInstrumentEntity.Detail.Certificate) {
            keyInvestorInformationDocument = ((DetailedInstrumentEntity.Detail.Certificate) details).getKeyInvestorInformationDocumentUrl();
        } else {
            if (details instanceof DetailedInstrumentEntity.Detail.Bond) {
                keyInvestorInformationDocument = ((DetailedInstrumentEntity.Detail.Bond) details).getKeyInvestorInformationDocumentUrl();
                if (keyInvestorInformationDocument != null) {
                }
                keyInvestorInformationDocument = null;
                if (keyInvestorInformationDocument != null) {
                    return null;
                }
                MfS.Companion companion = MfS.INSTANCE;
                DetailsInstrumentUIModel detailsInstrumentUIModel2 = this.uiInstrumentDetail;
                if (detailsInstrumentUIModel2 != null && (detailedInstrumentEntity = detailsInstrumentUIModel2.getDetailedInstrumentEntity()) != null && DetailedInstrumentEntityExtKt.isComplexProduct(detailedInstrumentEntity)) {
                    m15227getPortfolioAssetsInstrumentKiidCtaJxLJQgU = MfSSmithersKey.INSTANCE.m15028getPortfolioAssetsInstrumentCertificateKeyDocumentLabelJxLJQgU();
                } else {
                    m15227getPortfolioAssetsInstrumentKiidCtaJxLJQgU = MfSSmithersKey.INSTANCE.m15227getPortfolioAssetsInstrumentKiidCtaJxLJQgU();
                }
                return new SectionInstrumentDetail.Kiid(companion.m12700smithersCeaDx_A(m15227getPortfolioAssetsInstrumentKiidCtaJxLJQgU, new MfSParam[0]), keyInvestorInformationDocument);
            }
            if (details instanceof DetailedInstrumentEntity.Detail.Etp) {
                keyInvestorInformationDocument = ((DetailedInstrumentEntity.Detail.Etp) details).getKeyInvestorInformationDocument();
            } else {
                if (details instanceof DetailedInstrumentEntity.Detail.MutualFunds) {
                    keyInvestorInformationDocument = ((DetailedInstrumentEntity.Detail.MutualFunds) details).getKeyInvestorInformationDocument();
                } else if (!(details instanceof DetailedInstrumentEntity.Detail.Stock) && !(details instanceof DetailedInstrumentEntity.Detail.Unknown) && details != null) {
                    throw new NoWhenBranchMatchedException();
                }
                keyInvestorInformationDocument = null;
                if (keyInvestorInformationDocument != null) {
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        if (r0.length() > 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r0.length() > 0) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final SectionInstrumentDetail.Kiid getKiidInformationDocument() {
        String keyInformationDocument;
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
        DetailedInstrumentEntity.Detail details = (detailsInstrumentUIModel == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null) ? null : detailedInstrumentEntity.getDetails();
        if (!(details instanceof DetailedInstrumentEntity.Detail.Etp)) {
            if (details instanceof DetailedInstrumentEntity.Detail.MutualFunds) {
                keyInformationDocument = ((DetailedInstrumentEntity.Detail.MutualFunds) details).getKeyInformationDocument();
            } else if (!(details instanceof DetailedInstrumentEntity.Detail.Bond) && !(details instanceof DetailedInstrumentEntity.Detail.Certificate) && !(details instanceof DetailedInstrumentEntity.Detail.Stock) && !(details instanceof DetailedInstrumentEntity.Detail.Unknown) && details != null) {
                throw new NoWhenBranchMatchedException();
            }
            keyInformationDocument = null;
            if (keyInformationDocument != null) {
                return new SectionInstrumentDetail.Kiid(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15226getPortfolioAssetsInstrumentKidCtaJxLJQgU(), new MfSParam[0]), keyInformationDocument);
            }
            return null;
        }
        keyInformationDocument = ((DetailedInstrumentEntity.Detail.Etp) details).getKeyInformationDocument();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        if (r0.length() > 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
    
        if (r0.length() > 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final SectionInstrumentDetail.CertificateProductBrochure getCertificateBrochure() {
        String productBrochureAndTargetMarketUrl;
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
        DetailedInstrumentEntity.Detail details = (detailsInstrumentUIModel == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null) ? null : detailedInstrumentEntity.getDetails();
        if (details instanceof DetailedInstrumentEntity.Detail.Bond) {
            productBrochureAndTargetMarketUrl = ((DetailedInstrumentEntity.Detail.Bond) details).getProductBrochureAndTargetMarketUrl();
            if (productBrochureAndTargetMarketUrl != null) {
            }
            productBrochureAndTargetMarketUrl = null;
        } else {
            if (details instanceof DetailedInstrumentEntity.Detail.Certificate) {
                productBrochureAndTargetMarketUrl = ((DetailedInstrumentEntity.Detail.Certificate) details).getProductBrochureAndTargetMarketUrl();
            } else if (!(details instanceof DetailedInstrumentEntity.Detail.Etp) && !(details instanceof DetailedInstrumentEntity.Detail.MutualFunds) && !(details instanceof DetailedInstrumentEntity.Detail.Stock) && !Intrinsics.areEqual(details, DetailedInstrumentEntity.Detail.Unknown.INSTANCE) && details != null) {
                throw new NoWhenBranchMatchedException();
            }
            productBrochureAndTargetMarketUrl = null;
        }
        if (productBrochureAndTargetMarketUrl != null) {
            return new SectionInstrumentDetail.CertificateProductBrochure(productBrochureAndTargetMarketUrl);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getButtons(PortfolioDefinition portfolioDefinition, InvestmentStrategyEntity investmentStrategyEntity, DetailsInstrumentUIModel detailsInstrumentUIModel, Continuation<? super SectionInstrumentDetail.ButtonsSection> continuation) {
        InstrumentDetailsViewModel$getButtons$1 instrumentDetailsViewModel$getButtons$1;
        int i;
        Set<SectionInstrumentDetail.Performance.Button> emptySet;
        Set<SectionInstrumentDetail.Performance.Button> set;
        String minimumInvestmentLabel;
        Iterator<T> it;
        Object obj;
        if (continuation instanceof InstrumentDetailsViewModel$getButtons$1) {
            instrumentDetailsViewModel$getButtons$1 = (InstrumentDetailsViewModel$getButtons$1) continuation;
            if ((instrumentDetailsViewModel$getButtons$1.label & Integer.MIN_VALUE) != 0) {
                instrumentDetailsViewModel$getButtons$1.label -= Integer.MIN_VALUE;
                Object obj2 = instrumentDetailsViewModel$getButtons$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentDetailsViewModel$getButtons$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    int i2 = WhenMappings.$EnumSwitchMapping$2[investmentStrategyEntity.ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        emptySet = SetsKt.emptySet();
                    } else if (i2 == 3) {
                        emptySet = buildAdviceAndExecutionInstrumentActions(portfolioDefinition, detailsInstrumentUIModel);
                    } else {
                        if (i2 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        boolean isXoTradingBlocked = isXoTradingBlocked();
                        instrumentDetailsViewModel$getButtons$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                        instrumentDetailsViewModel$getButtons$1.L$1 = SpillingKt.nullOutSpilledVariable(investmentStrategyEntity);
                        instrumentDetailsViewModel$getButtons$1.L$2 = detailsInstrumentUIModel;
                        instrumentDetailsViewModel$getButtons$1.label = 1;
                        obj2 = buildXOInstrumentActions(portfolioDefinition, detailsInstrumentUIModel, isXoTradingBlocked, instrumentDetailsViewModel$getButtons$1);
                        if (obj2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    set = emptySet;
                    if ((set instanceof Collection) || !set.isEmpty()) {
                        for (SectionInstrumentDetail.Performance.Button button : set) {
                            if ((button instanceof SectionInstrumentDetail.Performance.Button.Buy) || (button instanceof SectionInstrumentDetail.Performance.Button.CreateXOPortfolio) || (button instanceof SectionInstrumentDetail.Performance.Button.ResumeXOApplication)) {
                                minimumInvestmentLabel = minimumInvestmentLabel(detailsInstrumentUIModel.getPortfolioBasedStock());
                                break;
                            }
                        }
                    }
                    MfS.Companion companion = MfS.INSTANCE;
                    it = set.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (((SectionInstrumentDetail.Performance.Button) obj).getMessage() != null) {
                            break;
                        }
                    }
                    SectionInstrumentDetail.Performance.Button button2 = (SectionInstrumentDetail.Performance.Button) obj;
                    minimumInvestmentLabel = companion.smithers(button2 != null ? button2.getMessage() : null, new MfSParam[0]);
                    return new SectionInstrumentDetail.ButtonsSection(emptySet, minimumInvestmentLabel);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                detailsInstrumentUIModel = (DetailsInstrumentUIModel) instrumentDetailsViewModel$getButtons$1.L$2;
                ResultKt.throwOnFailure(obj2);
                emptySet = (Set) obj2;
                set = emptySet;
                if (set instanceof Collection) {
                }
                while (r6.hasNext()) {
                }
                MfS.Companion companion2 = MfS.INSTANCE;
                it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                    }
                }
                SectionInstrumentDetail.Performance.Button button22 = (SectionInstrumentDetail.Performance.Button) obj;
                minimumInvestmentLabel = companion2.smithers(button22 != null ? button22.getMessage() : null, new MfSParam[0]);
                return new SectionInstrumentDetail.ButtonsSection(emptySet, minimumInvestmentLabel);
            }
        }
        instrumentDetailsViewModel$getButtons$1 = new InstrumentDetailsViewModel$getButtons$1(this, continuation);
        Object obj22 = instrumentDetailsViewModel$getButtons$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentDetailsViewModel$getButtons$1.label;
        if (i != 0) {
        }
        emptySet = (Set) obj22;
        set = emptySet;
        if (set instanceof Collection) {
        }
        while (r6.hasNext()) {
        }
        MfS.Companion companion22 = MfS.INSTANCE;
        it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
            }
        }
        SectionInstrumentDetail.Performance.Button button222 = (SectionInstrumentDetail.Performance.Button) obj;
        minimumInvestmentLabel = companion22.smithers(button222 != null ? button222.getMessage() : null, new MfSParam[0]);
        return new SectionInstrumentDetail.ButtonsSection(emptySet, minimumInvestmentLabel);
    }

    /* renamed from: getActiveRecurringPlan-5Wa45Hg, reason: not valid java name */
    private final TradingRecurringOrderEntity m18925getActiveRecurringPlan5Wa45Hg(DetailsInstrumentUIModel instrumentDetail) {
        TradingRecurringOrderEntity activeRecurringOrder = instrumentDetail.getActiveRecurringOrder();
        if (activeRecurringOrder != null) {
            return SectionInstrumentDetail.ActiveRecurringPlan.m18937constructorimpl(activeRecurringOrder);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPotentialOfPac(SectionInstrumentDetail.Header header, PortfolioDefinition portfolioDefinition, DetailsInstrumentUIModel detailsInstrumentUIModel, Continuation<? super SectionInstrumentDetail.PotentialRecurringPlan> continuation) {
        InstrumentDetailsViewModel$getPotentialOfPac$1 instrumentDetailsViewModel$getPotentialOfPac$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        int i2;
        SectionInstrumentDetail.Header header2;
        PortfolioDefinition portfolioDefinition2;
        DetailsInstrumentUIModel detailsInstrumentUIModel2;
        PromoFreeFeesEntity promoFreeFeesEntity;
        boolean hasRecurringPromo;
        DetailsInstrumentUIModel detailsInstrumentUIModel3;
        SectionInstrumentDetail.Header header3;
        PortfolioDefinition portfolioDefinition3;
        IbbotsonChartData ibbotsonChartData;
        if (continuation instanceof InstrumentDetailsViewModel$getPotentialOfPac$1) {
            instrumentDetailsViewModel$getPotentialOfPac$1 = (InstrumentDetailsViewModel$getPotentialOfPac$1) continuation;
            if ((instrumentDetailsViewModel$getPotentialOfPac$1.label & Integer.MIN_VALUE) != 0) {
                instrumentDetailsViewModel$getPotentialOfPac$1.label -= Integer.MIN_VALUE;
                obj = instrumentDetailsViewModel$getPotentialOfPac$1.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentDetailsViewModel$getPotentialOfPac$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    DetailedInstrumentEntity detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity();
                    i2 = (detailedInstrumentEntity != null ? detailedInstrumentEntity.getAssetType() : null) == AssetTypeEntity.ETF ? 1 : 0;
                    PromoFreeFeesUseCase promoFreeFeesUseCase = this.promoFreeFeesUseCase;
                    header2 = header;
                    instrumentDetailsViewModel$getPotentialOfPac$1.L$0 = header2;
                    portfolioDefinition2 = portfolioDefinition;
                    instrumentDetailsViewModel$getPotentialOfPac$1.L$1 = portfolioDefinition2;
                    instrumentDetailsViewModel$getPotentialOfPac$1.L$2 = detailsInstrumentUIModel;
                    instrumentDetailsViewModel$getPotentialOfPac$1.I$0 = i2;
                    instrumentDetailsViewModel$getPotentialOfPac$1.label = 1;
                    obj = promoFreeFeesUseCase.invoke(instrumentDetailsViewModel$getPotentialOfPac$1);
                    if (obj != coroutine_suspended) {
                        detailsInstrumentUIModel2 = detailsInstrumentUIModel;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z = instrumentDetailsViewModel$getPotentialOfPac$1.Z$0;
                    int i3 = instrumentDetailsViewModel$getPotentialOfPac$1.I$0;
                    detailsInstrumentUIModel3 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$getPotentialOfPac$1.L$2;
                    portfolioDefinition3 = (PortfolioDefinition) instrumentDetailsViewModel$getPotentialOfPac$1.L$1;
                    SectionInstrumentDetail.Header header4 = (SectionInstrumentDetail.Header) instrumentDetailsViewModel$getPotentialOfPac$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    header3 = header4;
                    ibbotsonChartData = (IbbotsonChartData) ((Either) obj).getOrNull();
                    if (ibbotsonChartData != null) {
                        Double latestProjectionValue = ibbotsonChartData.getLatestProjectionValue();
                        return new SectionInstrumentDetail.PotentialRecurringPlan(portfolioDefinition3.getAccount().getProduct().getId(), portfolioDefinition3.getId(), portfolioDefinition3.getName(), this.args.getInstrumentId(), detailsInstrumentUIModel3.getInstrumentBasedStock(), header3, latestProjectionValue != null ? MfStringUtils.INSTANCE.formatAmountShort(Boxing.boxDouble(latestProjectionValue.doubleValue()), detailsInstrumentUIModel3.getDetailedInstrumentEntity().getCurrency()) : null);
                    }
                    return null;
                }
                i2 = instrumentDetailsViewModel$getPotentialOfPac$1.I$0;
                detailsInstrumentUIModel2 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$getPotentialOfPac$1.L$2;
                PortfolioDefinition portfolioDefinition4 = (PortfolioDefinition) instrumentDetailsViewModel$getPotentialOfPac$1.L$1;
                SectionInstrumentDetail.Header header5 = (SectionInstrumentDetail.Header) instrumentDetailsViewModel$getPotentialOfPac$1.L$0;
                ResultKt.throwOnFailure(obj);
                portfolioDefinition2 = portfolioDefinition4;
                header2 = header5;
                promoFreeFeesEntity = (PromoFreeFeesEntity) ((Either) obj).getOrNull();
                hasRecurringPromo = this.promoMapper.hasRecurringPromo(promoFreeFeesEntity, this.args.getInstrumentId());
                if (FeatureProviders.INSTANCE.isEnabled(new Feature.XoPacForecast()) && i2 != 0 && hasRecurringPromo) {
                    GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase = this.generatePotentialOfPacChartUseCase;
                    GeneratePotentialOfPacChartUseCase.Params params = new GeneratePotentialOfPacChartUseCase.Params(portfolioDefinition2.getId(), this.args.getInstrumentId(), 0.0d, 0, 12, null);
                    instrumentDetailsViewModel$getPotentialOfPac$1.L$0 = header2;
                    instrumentDetailsViewModel$getPotentialOfPac$1.L$1 = portfolioDefinition2;
                    instrumentDetailsViewModel$getPotentialOfPac$1.L$2 = detailsInstrumentUIModel2;
                    instrumentDetailsViewModel$getPotentialOfPac$1.L$3 = SpillingKt.nullOutSpilledVariable(promoFreeFeesEntity);
                    instrumentDetailsViewModel$getPotentialOfPac$1.I$0 = i2;
                    instrumentDetailsViewModel$getPotentialOfPac$1.Z$0 = hasRecurringPromo;
                    instrumentDetailsViewModel$getPotentialOfPac$1.label = 2;
                    obj = generatePotentialOfPacChartUseCase.execute2(params, (Continuation<? super Either<? extends MfErrorEntity, IbbotsonChartData>>) instrumentDetailsViewModel$getPotentialOfPac$1);
                    if (obj != coroutine_suspended) {
                        detailsInstrumentUIModel3 = detailsInstrumentUIModel2;
                        header3 = header2;
                        portfolioDefinition3 = portfolioDefinition2;
                        ibbotsonChartData = (IbbotsonChartData) ((Either) obj).getOrNull();
                        if (ibbotsonChartData != null) {
                        }
                    }
                    return coroutine_suspended;
                }
                return null;
            }
        }
        instrumentDetailsViewModel$getPotentialOfPac$1 = new InstrumentDetailsViewModel$getPotentialOfPac$1(this, continuation);
        obj = instrumentDetailsViewModel$getPotentialOfPac$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentDetailsViewModel$getPotentialOfPac$1.label;
        if (i != 0) {
        }
        promoFreeFeesEntity = (PromoFreeFeesEntity) ((Either) obj).getOrNull();
        hasRecurringPromo = this.promoMapper.hasRecurringPromo(promoFreeFeesEntity, this.args.getInstrumentId());
        if (FeatureProviders.INSTANCE.isEnabled(new Feature.XoPacForecast())) {
            GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase2 = this.generatePotentialOfPacChartUseCase;
            GeneratePotentialOfPacChartUseCase.Params params2 = new GeneratePotentialOfPacChartUseCase.Params(portfolioDefinition2.getId(), this.args.getInstrumentId(), 0.0d, 0, 12, null);
            instrumentDetailsViewModel$getPotentialOfPac$1.L$0 = header2;
            instrumentDetailsViewModel$getPotentialOfPac$1.L$1 = portfolioDefinition2;
            instrumentDetailsViewModel$getPotentialOfPac$1.L$2 = detailsInstrumentUIModel2;
            instrumentDetailsViewModel$getPotentialOfPac$1.L$3 = SpillingKt.nullOutSpilledVariable(promoFreeFeesEntity);
            instrumentDetailsViewModel$getPotentialOfPac$1.I$0 = i2;
            instrumentDetailsViewModel$getPotentialOfPac$1.Z$0 = hasRecurringPromo;
            instrumentDetailsViewModel$getPotentialOfPac$1.label = 2;
            obj = generatePotentialOfPacChartUseCase2.execute2(params2, (Continuation<? super Either<? extends MfErrorEntity, IbbotsonChartData>>) instrumentDetailsViewModel$getPotentialOfPac$1);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        return null;
    }

    private final SectionInstrumentDetail.CertificateCosts getCertificateCost(GetComplexProductMetaDataUseCase.ComplexProductCommon certificateMetaData) {
        DetailedInstrumentEntity detailedInstrumentEntity;
        List<InfoBoxItemModel> complexProductCosts;
        DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
        if (detailsInstrumentUIModel == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null || certificateMetaData == null || (complexProductCosts = getComplexProductCosts(detailedInstrumentEntity, certificateMetaData)) == null) {
            return null;
        }
        return new SectionInstrumentDetail.CertificateCosts(complexProductCosts);
    }

    private final SectionInstrumentDetail.Fees getFeesDetail(PortfolioTypeEntity portfolioType, UserEntity user) {
        switch (WhenMappings.$EnumSwitchMapping$3[portfolioType.ordinal()]) {
            case 1:
                return new SectionInstrumentDetail.Fees(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15211getPortfolioAssetsInstrumentFeesCtaJxLJQgU(), new MfSParam[0]), GiaXoFees.INSTANCE.getBottomSheetDataSync(user.getPlatform()));
            case 2:
            case 3:
                return new SectionInstrumentDetail.Fees(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15211getPortfolioAssetsInstrumentFeesCtaJxLJQgU(), new MfSParam[0]), IsaXoFees.INSTANCE.getBottomSheetDataSync());
            case 4:
            case 5:
            case 6:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final SectionInstrumentDetail.CertificateStats getCertificateStats(GetComplexProductMetaDataUseCase.ComplexProductCommon certificateMetaData) {
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
        if (detailsInstrumentUIModel == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null || certificateMetaData == null) {
            return null;
        }
        return new SectionInstrumentDetail.CertificateStats(getComplexProductStats(detailedInstrumentEntity, certificateMetaData));
    }

    private final SectionInstrumentDetail.InstrumentContent getSectorAndGeography(DetailedInstrumentEntity detailedInstrumentEntity) {
        EnumEntries<InstrumentInsightType> emptyList;
        List sectors;
        if ((detailedInstrumentEntity != null ? detailedInstrumentEntity.getAssetType() : null) != AssetTypeEntity.MUTUAL_FUND) {
            if ((detailedInstrumentEntity != null ? detailedInstrumentEntity.getAssetType() : null) != AssetTypeEntity.ETF) {
                return null;
            }
        }
        List<InstrumentInsight.Sector> sectors2 = getSectors(detailedInstrumentEntity.getSectors());
        List<InstrumentInsight.Geography> geography = getGeography(detailedInstrumentEntity.getGeographicArea());
        List<InstrumentInsight.Sector> list = sectors2;
        if (!list.isEmpty() && !geography.isEmpty()) {
            emptyList = InstrumentInsightType.getEntries();
        } else if (sectors2.isEmpty() && !geography.isEmpty()) {
            emptyList = CollectionsKt.listOf(InstrumentInsightType.Geography);
        } else if (!list.isEmpty()) {
            emptyList = CollectionsKt.listOf(InstrumentInsightType.Sectors);
        } else {
            emptyList = CollectionsKt.emptyList();
        }
        List list2 = emptyList;
        int i = WhenMappings.$EnumSwitchMapping$4[this.insightSelected.ordinal()];
        if (i == 1) {
            sectors = getSectors(detailedInstrumentEntity.getSectors());
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            sectors = getGeography(detailedInstrumentEntity.getGeographicArea());
        }
        return new SectionInstrumentDetail.InstrumentContent(null, list2, sectors, 1, null);
    }

    private final List<InfoBoxItemModel> getComplexProductCosts(DetailedInstrumentEntity detailedInstrumentEntity, GetComplexProductMetaDataUseCase.ComplexProductCommon certificateMetaData) {
        GetComplexProductMetaDataUseCase.Meta<Float> annualEquivalentCost = certificateMetaData.getAnnualEquivalentCost();
        if (annualEquivalentCost != null) {
            if (!detailedInstrumentEntity.isGSachs()) {
                annualEquivalentCost = null;
            }
            if (annualEquivalentCost != null) {
                List createListBuilder = CollectionsKt.createListBuilder();
                addInstrumentBoxWith$default(this, createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14996getPortfolioAssetsInstrumentCertificateCostLabelJxLJQgU(), new MfSParam[0]), annualEquivalentCost.getFormatted(), null, 4, null);
                return CollectionsKt.build(createListBuilder);
            }
        }
        return null;
    }

    private final List<InfoBoxItemModel> getComplexProductStats(DetailedInstrumentEntity detailedInstrumentEntity, GetComplexProductMetaDataUseCase.ComplexProductCommon certificateMetaData) {
        String issuerCountry;
        List<InfoBoxItemModel> createListBuilder = CollectionsKt.createListBuilder();
        addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15027getPortfolioAssetsInstrumentCertificateIssuerLabelJxLJQgU(), new MfSParam[0]), detailedInstrumentEntity.getIssuer(), null);
        GetComplexProductMetaDataUseCase.BondMetaData bondMetaData = certificateMetaData instanceof GetComplexProductMetaDataUseCase.BondMetaData ? (GetComplexProductMetaDataUseCase.BondMetaData) certificateMetaData : null;
        if (bondMetaData != null && (issuerCountry = bondMetaData.getIssuerCountry()) != null) {
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14997getPortfolioAssetsInstrumentCertificateCountryLabelJxLJQgU(), new MfSParam[0]), issuerCountry, null);
        }
        addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14998getPortfolioAssetsInstrumentCertificateCurrencyLabelJxLJQgU(), new MfSParam[0]), detailedInstrumentEntity.getCurrency(), null);
        addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15006getPortfolioAssetsInstrumentCertificateExchangeLabelJxLJQgU(), new MfSParam[0]), DetailedInstrumentEntityExtKt.toDescription(detailedInstrumentEntity.getExchange()), null);
        addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14980x79c76d4c(), new MfSParam[0]), detailedInstrumentEntity.getAssetClassName(), null);
        if (!detailedInstrumentEntity.getSectors().isEmpty()) {
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15071getPortfolioAssetsInstrumentCertificateSectorLabelJxLJQgU(), new MfSParam[0]), CollectionsKt.joinToString$default(detailedInstrumentEntity.getSectors(), ",", null, null, 0, null, new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    CharSequence complexProductStats$lambda$66$lambda$65;
                    complexProductStats$lambda$66$lambda$65 = InstrumentDetailsViewModel.getComplexProductStats$lambda$66$lambda$65((InstrumentComponentWeightEntity) obj);
                    return complexProductStats$lambda$66$lambda$65;
                }
            }, 30, null), null);
        }
        return CollectionsKt.build(createListBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getComplexProductStats$lambda$66$lambda$65(InstrumentComponentWeightEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("sectors." + it.getCode()), new MfSParam[0]);
    }

    private final SectionInstrumentDetail.Details getDetails(DetailsInstrumentUIModel detailsInstrumentUIModel) {
        DetailedInstrumentEntity detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity();
        if (detailedInstrumentEntity != null) {
            DetailedInstrumentEntity.Detail details = detailedInstrumentEntity.getDetails();
            if (details instanceof DetailedInstrumentEntity.Detail.Stock) {
                return new SectionInstrumentDetail.Details(getStockDetailsData(detailedInstrumentEntity));
            }
            if (details instanceof DetailedInstrumentEntity.Detail.Etp) {
                return new SectionInstrumentDetail.Details(getEtpDetailsData(detailedInstrumentEntity));
            }
            if (details instanceof DetailedInstrumentEntity.Detail.MutualFunds) {
                return new SectionInstrumentDetail.Details(getMutualFundsDetailsData(detailsInstrumentUIModel.getDetailedInstrumentEntity()));
            }
            if (!(details instanceof DetailedInstrumentEntity.Detail.Certificate) && !(details instanceof DetailedInstrumentEntity.Detail.Bond) && !(details instanceof DetailedInstrumentEntity.Detail.Unknown)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return null;
    }

    private final List<InfoBoxItemModel> getStockDetailsData(final DetailedInstrumentEntity detailedInstrumentEntity) {
        String assetClassName;
        EnumEntries<StockStatsInfo> entries = StockStatsInfo.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (StockStatsInfo stockStatsInfo : entries) {
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(stockStatsInfo.getTitle(), new MfSParam[0]);
            int i = WhenMappings.$EnumSwitchMapping$5[stockStatsInfo.ordinal()];
            if (i == 1) {
                assetClassName = detailedInstrumentEntity.getAssetClassName();
            } else if (i == 2) {
                assetClassName = detailedInstrumentEntity.getCurrency();
            } else if (i == 3) {
                assetClassName = (String) detailedInstrumentEntity.getDetails().asStockDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String stockDetailsData$lambda$72$lambda$71$lambda$68;
                        stockDetailsData$lambda$72$lambda$71$lambda$68 = InstrumentDetailsViewModel.getStockDetailsData$lambda$72$lambda$71$lambda$68(DetailedInstrumentEntity.this, (DetailedInstrumentEntity.Detail.Stock) obj);
                        return stockDetailsData$lambda$72$lambda$71$lambda$68;
                    }
                });
            } else if (i == 4) {
                assetClassName = (String) detailedInstrumentEntity.getDetails().asStockDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String stockDetailsData$lambda$72$lambda$71$lambda$69;
                        stockDetailsData$lambda$72$lambda$71$lambda$69 = InstrumentDetailsViewModel.getStockDetailsData$lambda$72$lambda$71$lambda$69(DetailedInstrumentEntity.this, (DetailedInstrumentEntity.Detail.Stock) obj);
                        return stockDetailsData$lambda$72$lambda$71$lambda$69;
                    }
                });
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                assetClassName = (String) detailedInstrumentEntity.getDetails().asStockDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String stockDetailsData$lambda$72$lambda$71$lambda$70;
                        stockDetailsData$lambda$72$lambda$71$lambda$70 = InstrumentDetailsViewModel.getStockDetailsData$lambda$72$lambda$71$lambda$70(DetailedInstrumentEntity.this, (DetailedInstrumentEntity.Detail.Stock) obj);
                        return stockDetailsData$lambda$72$lambda$71$lambda$70;
                    }
                });
            }
            if (assetClassName == null) {
                assetClassName = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
            }
            arrayList.add(new InfoBoxItemModel(m12700smithersCeaDx_A, assetClassName, null, null, false, null, 56, null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getStockDetailsData$lambda$72$lambda$71$lambda$68(DetailedInstrumentEntity detailedInstrumentEntity, DetailedInstrumentEntity.Detail.Stock details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return MfStringUtils.INSTANCE.formatAmountShort(Double.valueOf(details.getCapitalization()), detailedInstrumentEntity.getCurrency());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getStockDetailsData$lambda$72$lambda$71$lambda$69(DetailedInstrumentEntity detailedInstrumentEntity, DetailedInstrumentEntity.Detail.Stock details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return MfStringUtils.INSTANCE.formatAmountShort(Double.valueOf(details.getRevenue()), detailedInstrumentEntity.getCurrency());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getStockDetailsData$lambda$72$lambda$71$lambda$70(DetailedInstrumentEntity detailedInstrumentEntity, DetailedInstrumentEntity.Detail.Stock details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return MfStringUtils.INSTANCE.formatAmountShort(Double.valueOf(details.getNetIncome()), detailedInstrumentEntity.getCurrency());
    }

    private final List<InfoBoxItemModel> getEtpDetailsData(DetailedInstrumentEntity detailedInstrumentEntity) {
        String assetClassName;
        BigDecimal bigDecimal;
        EnumEntries<EtpStatsInfo> entries = EtpStatsInfo.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (EtpStatsInfo etpStatsInfo : entries) {
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(etpStatsInfo.getTitle(), new MfSParam[0]);
            switch (WhenMappings.$EnumSwitchMapping$6[etpStatsInfo.ordinal()]) {
                case 1:
                    assetClassName = detailedInstrumentEntity.getAssetClassName();
                    break;
                case 2:
                    assetClassName = detailedInstrumentEntity.getCurrency();
                    break;
                case 3:
                    DetailedInstrumentEntity.Detail details = detailedInstrumentEntity.getDetails();
                    if (details instanceof DetailedInstrumentEntity.Detail.Etp) {
                        bigDecimal = new BigDecimal(((DetailedInstrumentEntity.Detail.Etp) details).getAssetsUnderManagement());
                    } else if (details instanceof DetailedInstrumentEntity.Detail.Stock) {
                        bigDecimal = new BigDecimal(((DetailedInstrumentEntity.Detail.Stock) details).getCapitalization());
                    } else {
                        if (!(details instanceof DetailedInstrumentEntity.Detail.MutualFunds)) {
                            boolean z = details instanceof DetailedInstrumentEntity.Detail.Certificate;
                        }
                        bigDecimal = null;
                    }
                    if (bigDecimal != null) {
                        assetClassName = MfStringUtils.INSTANCE.formatAmountShort(bigDecimal, detailedInstrumentEntity.getCurrency());
                        break;
                    } else {
                        assetClassName = null;
                        break;
                    }
                case 4:
                    assetClassName = detailedInstrumentEntity.getIssuer();
                    break;
                case 5:
                    assetClassName = (String) detailedInstrumentEntity.getDetails().asEtpDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String etpDetailsData$lambda$77$lambda$76$lambda$74;
                            etpDetailsData$lambda$77$lambda$76$lambda$74 = InstrumentDetailsViewModel.getEtpDetailsData$lambda$77$lambda$76$lambda$74((DetailedInstrumentEntity.Detail.Etp) obj);
                            return etpDetailsData$lambda$77$lambda$76$lambda$74;
                        }
                    });
                    break;
                case 6:
                    assetClassName = (String) detailedInstrumentEntity.getDetails().asEtpDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String etpDetailsData$lambda$77$lambda$76$lambda$75;
                            etpDetailsData$lambda$77$lambda$76$lambda$75 = InstrumentDetailsViewModel.getEtpDetailsData$lambda$77$lambda$76$lambda$75((DetailedInstrumentEntity.Detail.Etp) obj);
                            return etpDetailsData$lambda$77$lambda$76$lambda$75;
                        }
                    });
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (assetClassName == null) {
                assetClassName = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
            }
            arrayList.add(new InfoBoxItemModel(m12700smithersCeaDx_A, assetClassName, null, null, false, null, 56, null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getEtpDetailsData$lambda$77$lambda$76$lambda$74(DetailedInstrumentEntity.Detail.Etp details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(details.getTotalExpenseRatio()), false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getEtpDetailsData$lambda$77$lambda$76$lambda$75(DetailedInstrumentEntity.Detail.Etp detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        return detail.getIssuerCountry();
    }

    private final SectionInstrumentDetail.Alert getNotificationMarketClose(InvestmentStrategyEntity investmentStrategy) {
        NotificationUiModel notificationUiModel = (investmentStrategy == InvestmentStrategyEntity.XO && isXoTradingBlocked()) ? new NotificationUiModel(NotificationType.Warning.INSTANCE, null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15082getPortfolioAssetsInstrumentChartAlertMarketCloseTextJxLJQgU(), new MfSParam[0]), null, null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InstrumentDetailsViewModel.getNotificationMarketClose$lambda$78(InstrumentDetailsViewModel.this, view);
            }
        }, 58, null) : null;
        if (notificationUiModel != null) {
            return new SectionInstrumentDetail.Alert(notificationUiModel, false, 2, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getNotificationMarketClose$lambda$78(InstrumentDetailsViewModel instrumentDetailsViewModel, View view) {
        instrumentDetailsViewModel._navigationEffect.tryEmit(new InstrumentDetailScreenAction.Navigate(new AppRoute.ModalRouteContactUs(null, null, null, false, 15, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getNotificationBanner(Continuation<? super SectionInstrumentDetail.Alert> continuation) {
        InstrumentDetailsViewModel$getNotificationBanner$1 instrumentDetailsViewModel$getNotificationBanner$1;
        int i;
        NotificationUiModel notificationUiModel;
        StockDetailUIModel portfolioBasedStock;
        String id;
        String str;
        if (continuation instanceof InstrumentDetailsViewModel$getNotificationBanner$1) {
            instrumentDetailsViewModel$getNotificationBanner$1 = (InstrumentDetailsViewModel$getNotificationBanner$1) continuation;
            if ((instrumentDetailsViewModel$getNotificationBanner$1.label & Integer.MIN_VALUE) != 0) {
                instrumentDetailsViewModel$getNotificationBanner$1.label -= Integer.MIN_VALUE;
                Object obj = instrumentDetailsViewModel$getNotificationBanner$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentDetailsViewModel$getNotificationBanner$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
                    if (detailsInstrumentUIModel == null || (portfolioBasedStock = detailsInstrumentUIModel.getPortfolioBasedStock()) == null || (id = portfolioBasedStock.getId()) == null) {
                        notificationUiModel = null;
                        if (notificationUiModel != null) {
                            return new SectionInstrumentDetail.Alert(notificationUiModel, false, 2, null);
                        }
                        return null;
                    }
                    PromoFreeFeesUseCase promoFreeFeesUseCase = this.promoFreeFeesUseCase;
                    instrumentDetailsViewModel$getNotificationBanner$1.L$0 = id;
                    instrumentDetailsViewModel$getNotificationBanner$1.I$0 = 0;
                    instrumentDetailsViewModel$getNotificationBanner$1.label = 1;
                    Object invoke = promoFreeFeesUseCase.invoke(instrumentDetailsViewModel$getNotificationBanner$1);
                    if (invoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = id;
                    obj = invoke;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = instrumentDetailsViewModel$getNotificationBanner$1.I$0;
                    str = (String) instrumentDetailsViewModel$getNotificationBanner$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                notificationUiModel = this.promoMapper.alertText((PromoFreeFeesEntity) ((Either) obj).getOrNull(), str);
                if (notificationUiModel != null) {
                }
            }
        }
        instrumentDetailsViewModel$getNotificationBanner$1 = new InstrumentDetailsViewModel$getNotificationBanner$1(this, continuation);
        Object obj2 = instrumentDetailsViewModel$getNotificationBanner$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentDetailsViewModel$getNotificationBanner$1.label;
        if (i != 0) {
        }
        notificationUiModel = this.promoMapper.alertText((PromoFreeFeesEntity) ((Either) obj2).getOrNull(), str);
        if (notificationUiModel != null) {
        }
    }

    private final Pair<SectionInstrumentDetail.CertificateFeatures, SectionInstrumentDetail.CertificateInfo> getCertificateData(GetComplexProductMetaDataUseCase.ComplexProductCommon certificateMetaData) {
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
        if (detailsInstrumentUIModel == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null || certificateMetaData == null) {
            return null;
        }
        return new Pair<>(new SectionInstrumentDetail.CertificateFeatures(getComplexProductFeatures(detailedInstrumentEntity, certificateMetaData)), new SectionInstrumentDetail.CertificateInfo(getComplexProductKeyInfo(detailedInstrumentEntity, certificateMetaData)));
    }

    private final List<InfoBoxItemModel> getComplexProductKeyInfo(DetailedInstrumentEntity detailedInstrumentEntity, GetComplexProductMetaDataUseCase.ComplexProductCommon certificateMetaData) {
        String underlyingDescription;
        GetComplexProductMetaDataUseCase.Meta<Number> issuerPrice;
        DetailedInstrumentEntity.BondDayCountConvention dayCountConvention;
        GetComplexProductMetaDataUseCase.Meta<Number> issuerPrice2;
        List<InfoBoxItemModel> createListBuilder = CollectionsKt.createListBuilder();
        addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15025getPortfolioAssetsInstrumentCertificateIssueDateLabelJxLJQgU(), new MfSParam[0]), certificateMetaData.getIssuerDate().getFormatted(), null);
        addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15029getPortfolioAssetsInstrumentCertificateMaturityDateLabelJxLJQgU(), new MfSParam[0]), certificateMetaData.getMaturityDate().getFormatted(), null);
        boolean z = certificateMetaData instanceof GetComplexProductMetaDataUseCase.CertificateMetaData;
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData2 = z ? (GetComplexProductMetaDataUseCase.CertificateMetaData) certificateMetaData : null;
        if (certificateMetaData2 != null && (issuerPrice2 = certificateMetaData2.getIssuerPrice()) != null) {
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15026getPortfolioAssetsInstrumentCertificateIssuePriceLabelJxLJQgU(), new MfSParam[0]), issuerPrice2.getFormatted(), null);
        }
        boolean z2 = certificateMetaData instanceof GetComplexProductMetaDataUseCase.BondMetaData;
        if ((z2 ? (GetComplexProductMetaDataUseCase.BondMetaData) certificateMetaData : null) != null) {
            GetComplexProductMetaDataUseCase.BondMetaData bondMetaData = (GetComplexProductMetaDataUseCase.BondMetaData) certificateMetaData;
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15026getPortfolioAssetsInstrumentCertificateIssuePriceLabelJxLJQgU(), new MfSParam[0]), bondMetaData.getIssuerPrice().getFormatted(), null);
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15059xd1bd41f7(), new MfSParam[0]), bondMetaData.getRedemptionPrice().getFormatted(), null);
        }
        if (detailedInstrumentEntity.isGSachs()) {
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15067getPortfolioAssetsInstrumentCertificateRiskLevelLabelJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15070getPortfolioAssetsInstrumentCertificateRiskLevelValueJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Level.INSTANCE, certificateMetaData.getRiskLevel())), TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15069x7e28ee2b()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15068x6108580c())));
        }
        if ((z2 ? (GetComplexProductMetaDataUseCase.BondMetaData) certificateMetaData : null) != null) {
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15034xadad8601(), new MfSParam[0]), ((GetComplexProductMetaDataUseCase.BondMetaData) certificateMetaData).getNominalAmount().getFormatted(), null);
        }
        GetComplexProductMetaDataUseCase.BondMetaData bondMetaData2 = z2 ? (GetComplexProductMetaDataUseCase.BondMetaData) certificateMetaData : null;
        if (bondMetaData2 != null && (dayCountConvention = bondMetaData2.getDayCountConvention()) != null) {
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14999xa1780adb(), new MfSParam[0]), InstrumentUtils.INSTANCE.toDescription(dayCountConvention), null);
        }
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData3 = z ? (GetComplexProductMetaDataUseCase.CertificateMetaData) certificateMetaData : null;
        if (certificateMetaData3 != null && (issuerPrice = certificateMetaData3.getIssuerPrice()) != null) {
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15026getPortfolioAssetsInstrumentCertificateIssuePriceLabelJxLJQgU(), new MfSParam[0]), issuerPrice.getFormatted(), null);
        }
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData4 = z ? (GetComplexProductMetaDataUseCase.CertificateMetaData) certificateMetaData : null;
        if (certificateMetaData4 != null && (underlyingDescription = certificateMetaData4.getUnderlyingDescription()) != null) {
            String str = underlyingDescription.length() > 0 ? underlyingDescription : null;
            if (str != null) {
                addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15076getPortfolioAssetsInstrumentCertificateUnderlyingLabelJxLJQgU(), new MfSParam[0]), str, TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15078x20478f29()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15077xf602b18a())));
            }
        }
        return CollectionsKt.build(createListBuilder);
    }

    private final SectionInstrumentDetail.YourInvestment getInvestmentSection(DetailsInstrumentUIModel details) {
        List<InfoBoxItemModel> instrumentData;
        List<InfoBoxItemModel> instrumentData2;
        if (!details.getPortfolioBasedStock().getHasHoldings()) {
            return null;
        }
        List createListBuilder = CollectionsKt.createListBuilder();
        String currencySymbol = MfStringUtils.INSTANCE.getCurrencySymbol(details.getPortfolioBasedStock().getCurrency());
        if (currencySymbol == null) {
            currencySymbol = "";
        }
        if (WhenMappings.$EnumSwitchMapping$1[details.getPortfolioBasedStock().getAssetType().ordinal()] == 2) {
            instrumentData = getBondInstrumentData(details.getPortfolioBasedStock());
        } else {
            instrumentData = getInstrumentData(details.getPortfolioBasedStock());
        }
        createListBuilder.add(new SegmentedInformationModel(currencySymbol, instrumentData));
        if (!Intrinsics.areEqual(details.getPortfolioBasedStock().getCurrency(), details.getInstrumentBasedStock().getCurrency())) {
            String currencySymbol2 = MfStringUtils.INSTANCE.getCurrencySymbol(details.getInstrumentBasedStock().getCurrency());
            String str = currencySymbol2 != null ? currencySymbol2 : "";
            if (WhenMappings.$EnumSwitchMapping$1[details.getInstrumentBasedStock().getAssetType().ordinal()] == 2) {
                instrumentData2 = getBondInstrumentData(details.getInstrumentBasedStock());
            } else {
                instrumentData2 = getInstrumentData(details.getInstrumentBasedStock());
            }
            createListBuilder.add(new SegmentedInformationModel(str, instrumentData2));
        }
        return new SectionInstrumentDetail.YourInvestment(CollectionsKt.build(createListBuilder));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0035. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List<InfoBoxItemModel> getMutualFundsDetailsData(final DetailedInstrumentEntity detailedInstrumentEntity) {
        String issuer;
        String str;
        int i;
        Function0 function0;
        Function0 function02;
        InfoBoxItemModel infoBoxItemModel;
        EnumEntries<MutualFundsStatsInfo> entries = MutualFundsStatsInfo.getEntries();
        ArrayList arrayList = new ArrayList();
        for (MutualFundsStatsInfo mutualFundsStatsInfo : entries) {
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(mutualFundsStatsInfo.getTitle(), new MfSParam[0]);
            switch (WhenMappings.$EnumSwitchMapping$7[mutualFundsStatsInfo.ordinal()]) {
                case 1:
                    issuer = detailedInstrumentEntity.getIssuer();
                    str = issuer;
                    i = WhenMappings.$EnumSwitchMapping$7[mutualFundsStatsInfo.ordinal()];
                    if (i != 4) {
                        function0 = new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit mutualFundsDetailsData$lambda$105$lambda$101;
                                mutualFundsDetailsData$lambda$105$lambda$101 = InstrumentDetailsViewModel.getMutualFundsDetailsData$lambda$105$lambda$101(InstrumentDetailsViewModel.this);
                                return mutualFundsDetailsData$lambda$105$lambda$101;
                            }
                        };
                    } else if (i != 11) {
                        function02 = null;
                        infoBoxItemModel = str != null ? new InfoBoxItemModel(m12700smithersCeaDx_A, str, null, null, false, function02, 28, null) : null;
                        if (infoBoxItemModel != null) {
                            arrayList.add(infoBoxItemModel);
                        }
                    } else {
                        function0 = new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit mutualFundsDetailsData$lambda$105$lambda$103;
                                mutualFundsDetailsData$lambda$105$lambda$103 = InstrumentDetailsViewModel.getMutualFundsDetailsData$lambda$105$lambda$103(InstrumentDetailsViewModel.this);
                                return mutualFundsDetailsData$lambda$105$lambda$103;
                            }
                        };
                    }
                    function02 = function0;
                    if (str != null) {
                    }
                    if (infoBoxItemModel != null) {
                    }
                case 2:
                    issuer = detailedInstrumentEntity.getIssuerCountryCode();
                    str = issuer;
                    i = WhenMappings.$EnumSwitchMapping$7[mutualFundsStatsInfo.ordinal()];
                    if (i != 4) {
                    }
                    function02 = function0;
                    if (str != null) {
                    }
                    if (infoBoxItemModel != null) {
                    }
                    break;
                case 3:
                    issuer = (String) detailedInstrumentEntity.getDetails().asMutualFundsDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String mutualFundsDetailsData$lambda$105$lambda$99$lambda$94;
                            mutualFundsDetailsData$lambda$105$lambda$99$lambda$94 = InstrumentDetailsViewModel.getMutualFundsDetailsData$lambda$105$lambda$99$lambda$94(InstrumentDetailsViewModel.this, (DetailedInstrumentEntity.Detail.MutualFunds) obj);
                            return mutualFundsDetailsData$lambda$105$lambda$99$lambda$94;
                        }
                    });
                    str = issuer;
                    i = WhenMappings.$EnumSwitchMapping$7[mutualFundsStatsInfo.ordinal()];
                    if (i != 4) {
                    }
                    function02 = function0;
                    if (str != null) {
                    }
                    if (infoBoxItemModel != null) {
                    }
                    break;
                case 4:
                    issuer = (String) detailedInstrumentEntity.getDetails().asMutualFundsDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String mutualFundsDetailsData$lambda$105$lambda$99$lambda$95;
                            mutualFundsDetailsData$lambda$105$lambda$99$lambda$95 = InstrumentDetailsViewModel.getMutualFundsDetailsData$lambda$105$lambda$99$lambda$95((DetailedInstrumentEntity.Detail.MutualFunds) obj);
                            return mutualFundsDetailsData$lambda$105$lambda$99$lambda$95;
                        }
                    });
                    str = issuer;
                    i = WhenMappings.$EnumSwitchMapping$7[mutualFundsStatsInfo.ordinal()];
                    if (i != 4) {
                    }
                    function02 = function0;
                    if (str != null) {
                    }
                    if (infoBoxItemModel != null) {
                    }
                    break;
                case 5:
                    issuer = (String) detailedInstrumentEntity.getDetails().asMutualFundsDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String mutualFundsDetailsData$lambda$105$lambda$99$lambda$96;
                            mutualFundsDetailsData$lambda$105$lambda$99$lambda$96 = InstrumentDetailsViewModel.getMutualFundsDetailsData$lambda$105$lambda$99$lambda$96(DetailedInstrumentEntity.this, (DetailedInstrumentEntity.Detail.MutualFunds) obj);
                            return mutualFundsDetailsData$lambda$105$lambda$99$lambda$96;
                        }
                    });
                    str = issuer;
                    i = WhenMappings.$EnumSwitchMapping$7[mutualFundsStatsInfo.ordinal()];
                    if (i != 4) {
                    }
                    function02 = function0;
                    if (str != null) {
                    }
                    if (infoBoxItemModel != null) {
                    }
                    break;
                case 6:
                    issuer = detailedInstrumentEntity.getCurrency();
                    str = issuer;
                    i = WhenMappings.$EnumSwitchMapping$7[mutualFundsStatsInfo.ordinal()];
                    if (i != 4) {
                    }
                    function02 = function0;
                    if (str != null) {
                    }
                    if (infoBoxItemModel != null) {
                    }
                    break;
                case 7:
                    issuer = detailedInstrumentEntity.getAssetClassName();
                    str = issuer;
                    i = WhenMappings.$EnumSwitchMapping$7[mutualFundsStatsInfo.ordinal()];
                    if (i != 4) {
                    }
                    function02 = function0;
                    if (str != null) {
                    }
                    if (infoBoxItemModel != null) {
                    }
                    break;
                case 8:
                    issuer = (String) detailedInstrumentEntity.getDetails().asMutualFundsDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String mutualFundsDetailsData$lambda$105$lambda$99$lambda$97;
                            mutualFundsDetailsData$lambda$105$lambda$99$lambda$97 = InstrumentDetailsViewModel.getMutualFundsDetailsData$lambda$105$lambda$99$lambda$97(InstrumentDetailsViewModel.this, (DetailedInstrumentEntity.Detail.MutualFunds) obj);
                            return mutualFundsDetailsData$lambda$105$lambda$99$lambda$97;
                        }
                    });
                    str = issuer;
                    i = WhenMappings.$EnumSwitchMapping$7[mutualFundsStatsInfo.ordinal()];
                    if (i != 4) {
                    }
                    function02 = function0;
                    if (str != null) {
                    }
                    if (infoBoxItemModel != null) {
                    }
                    break;
                case 9:
                case 10:
                    str = null;
                    i = WhenMappings.$EnumSwitchMapping$7[mutualFundsStatsInfo.ordinal()];
                    if (i != 4) {
                    }
                    function02 = function0;
                    if (str != null) {
                    }
                    if (infoBoxItemModel != null) {
                    }
                    break;
                case 11:
                    Integer num = (Integer) detailedInstrumentEntity.getDetails().asMutualFundsDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int mutualFundsDetailsData$lambda$105$lambda$99$lambda$98;
                            mutualFundsDetailsData$lambda$105$lambda$99$lambda$98 = InstrumentDetailsViewModel.getMutualFundsDetailsData$lambda$105$lambda$99$lambda$98((DetailedInstrumentEntity.Detail.MutualFunds) obj);
                            return Integer.valueOf(mutualFundsDetailsData$lambda$105$lambda$99$lambda$98);
                        }
                    });
                    issuer = String.valueOf(num != null ? num.intValue() : 0);
                    str = issuer;
                    i = WhenMappings.$EnumSwitchMapping$7[mutualFundsStatsInfo.ordinal()];
                    if (i != 4) {
                    }
                    function02 = function0;
                    if (str != null) {
                    }
                    if (infoBoxItemModel != null) {
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getMutualFundsDetailsData$lambda$105$lambda$99$lambda$94(InstrumentDetailsViewModel instrumentDetailsViewModel, DetailedInstrumentEntity.Detail.MutualFunds details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return instrumentDetailsViewModel.toTitle(details.getIncomePreference());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getMutualFundsDetailsData$lambda$105$lambda$99$lambda$95(DetailedInstrumentEntity.Detail.MutualFunds details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(details.getTotalExpenseRatio()), false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getMutualFundsDetailsData$lambda$105$lambda$99$lambda$96(DetailedInstrumentEntity detailedInstrumentEntity, DetailedInstrumentEntity.Detail.MutualFunds details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return MfStringUtils.INSTANCE.formatAmountShort(Long.valueOf(details.getAssetsUnderManagement()), detailedInstrumentEntity.getCurrency());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getMutualFundsDetailsData$lambda$105$lambda$99$lambda$97(InstrumentDetailsViewModel instrumentDetailsViewModel, DetailedInstrumentEntity.Detail.MutualFunds details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return instrumentDetailsViewModel.toTitle(details.getFundType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getMutualFundsDetailsData$lambda$105$lambda$99$lambda$98(DetailedInstrumentEntity.Detail.MutualFunds details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return details.getRiskLevel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getMutualFundsDetailsData$lambda$105$lambda$101(InstrumentDetailsViewModel instrumentDetailsViewModel) {
        MutableStateFlow<BottomSheetEffect> mutableStateFlow = instrumentDetailsViewModel._bottomSheetEffect;
        do {
        } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), new BottomSheetEffect.GenericKeyMessage(InfoAlert.OngoingChange.INSTANCE.getTitleKey(), InfoAlert.OngoingChange.INSTANCE.getDescriptionKey(), InfoAlert.OngoingChange.INSTANCE.getCtaLabelKey(), null)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getMutualFundsDetailsData$lambda$105$lambda$103(InstrumentDetailsViewModel instrumentDetailsViewModel) {
        MutableStateFlow<BottomSheetEffect> mutableStateFlow = instrumentDetailsViewModel._bottomSheetEffect;
        do {
        } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), new BottomSheetEffect.GenericKeyMessage(InfoAlert.SSRI.INSTANCE.getTitleKey(), InfoAlert.SSRI.INSTANCE.getDescriptionKey(), InfoAlert.SSRI.INSTANCE.getCtaLabelKey(), null)));
        return Unit.INSTANCE;
    }

    private final SectionInstrumentDetail.About getAboutInfo(DetailsInstrumentUIModel instrumentDetail) {
        String description;
        DetailedInstrumentEntity detailedInstrumentEntity = instrumentDetail.getDetailedInstrumentEntity();
        if (detailedInstrumentEntity == null || (description = detailedInstrumentEntity.getDescription()) == null || description.length() <= 0) {
            return null;
        }
        return new SectionInstrumentDetail.About(description);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x003f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x013e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List<InfoBoxItemModel> getStockOverviewDetails(DetailedInstrumentEntity instrument) {
        Double opening;
        DetailedInstrumentEntity detailedInstrumentEntity;
        AssetTypeEntity assetType;
        String formatInstrumentPrice;
        Double yearChange;
        Double dayHigh;
        DetailedInstrumentEntity detailedInstrumentEntity2;
        AssetTypeEntity assetType2;
        Double dayLow;
        DetailedInstrumentEntity detailedInstrumentEntity3;
        AssetTypeEntity assetType3;
        DetailedInstrumentEntity.Detail details = instrument.getDetails();
        EnumEntries<StockOverviewInfo> entries = StockOverviewInfo.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (StockOverviewInfo stockOverviewInfo : entries) {
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(stockOverviewInfo.getTitle(), new MfSParam[0]);
            String str = null;
            switch (WhenMappings.$EnumSwitchMapping$8[stockOverviewInfo.ordinal()]) {
                case 1:
                    DetailedInstrumentEntity.InstrumentPrice price = instrument.getPrice();
                    if (price != null && (opening = price.getOpening()) != null) {
                        double doubleValue = opening.doubleValue();
                        DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
                        if (detailsInstrumentUIModel != null && (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) != null && (assetType = detailedInstrumentEntity.getAssetType()) != null) {
                            formatInstrumentPrice = InstrumentUtils.INSTANCE.formatInstrumentPrice(Double.valueOf(doubleValue), assetType, instrument.getCurrency());
                            str = formatInstrumentPrice;
                        }
                    }
                    if (str != null) {
                        str = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                    }
                    arrayList.add(new InfoBoxItemModel(m12700smithersCeaDx_A, str, null, null, false, null, 60, null));
                    break;
                case 2:
                    DetailedInstrumentEntity.InstrumentPriceHistory priceHistory = instrument.getPriceHistory();
                    if (priceHistory != null && (yearChange = priceHistory.getYearChange()) != null) {
                        str = MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(yearChange.doubleValue()), false, 2, null);
                    }
                    if (str != null) {
                    }
                    arrayList.add(new InfoBoxItemModel(m12700smithersCeaDx_A, str, null, null, false, null, 60, null));
                    break;
                case 3:
                    DetailedInstrumentEntity.InstrumentPriceHistory priceHistory2 = instrument.getPriceHistory();
                    if (priceHistory2 != null && (dayHigh = priceHistory2.getDayHigh()) != null) {
                        double doubleValue2 = dayHigh.doubleValue();
                        DetailsInstrumentUIModel detailsInstrumentUIModel2 = this.uiInstrumentDetail;
                        if (detailsInstrumentUIModel2 != null && (detailedInstrumentEntity2 = detailsInstrumentUIModel2.getDetailedInstrumentEntity()) != null && (assetType2 = detailedInstrumentEntity2.getAssetType()) != null) {
                            formatInstrumentPrice = InstrumentUtils.INSTANCE.formatInstrumentPrice(Double.valueOf(doubleValue2), assetType2, instrument.getCurrency());
                            str = formatInstrumentPrice;
                        }
                    }
                    if (str != null) {
                    }
                    arrayList.add(new InfoBoxItemModel(m12700smithersCeaDx_A, str, null, null, false, null, 60, null));
                    break;
                case 4:
                    DetailedInstrumentEntity.InstrumentPriceHistory priceHistory3 = instrument.getPriceHistory();
                    if (priceHistory3 != null && (dayLow = priceHistory3.getDayLow()) != null) {
                        double doubleValue3 = dayLow.doubleValue();
                        DetailsInstrumentUIModel detailsInstrumentUIModel3 = this.uiInstrumentDetail;
                        if (detailsInstrumentUIModel3 != null && (detailedInstrumentEntity3 = detailsInstrumentUIModel3.getDetailedInstrumentEntity()) != null && (assetType3 = detailedInstrumentEntity3.getAssetType()) != null) {
                            formatInstrumentPrice = InstrumentUtils.INSTANCE.formatInstrumentPrice(Double.valueOf(doubleValue3), assetType3, instrument.getCurrency());
                            str = formatInstrumentPrice;
                        }
                    }
                    if (str != null) {
                    }
                    arrayList.add(new InfoBoxItemModel(m12700smithersCeaDx_A, str, null, null, false, null, 60, null));
                    break;
                case 5:
                    str = (String) details.asStockDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String stockOverviewDetails$lambda$117$lambda$114;
                            stockOverviewDetails$lambda$117$lambda$114 = InstrumentDetailsViewModel.getStockOverviewDetails$lambda$117$lambda$114((DetailedInstrumentEntity.Detail.Stock) obj);
                            return stockOverviewDetails$lambda$117$lambda$114;
                        }
                    });
                    if (str != null) {
                    }
                    arrayList.add(new InfoBoxItemModel(m12700smithersCeaDx_A, str, null, null, false, null, 60, null));
                    break;
                case 6:
                    str = (String) details.asStockDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String stockOverviewDetails$lambda$117$lambda$115;
                            stockOverviewDetails$lambda$117$lambda$115 = InstrumentDetailsViewModel.getStockOverviewDetails$lambda$117$lambda$115((DetailedInstrumentEntity.Detail.Stock) obj);
                            return stockOverviewDetails$lambda$117$lambda$115;
                        }
                    });
                    if (str != null) {
                    }
                    arrayList.add(new InfoBoxItemModel(m12700smithersCeaDx_A, str, null, null, false, null, 60, null));
                    break;
                case 7:
                    str = (String) details.asStockDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String stockOverviewDetails$lambda$117$lambda$116;
                            stockOverviewDetails$lambda$117$lambda$116 = InstrumentDetailsViewModel.getStockOverviewDetails$lambda$117$lambda$116((DetailedInstrumentEntity.Detail.Stock) obj);
                            return stockOverviewDetails$lambda$117$lambda$116;
                        }
                    });
                    if (str != null) {
                    }
                    arrayList.add(new InfoBoxItemModel(m12700smithersCeaDx_A, str, null, null, false, null, 60, null));
                    break;
                case 8:
                    str = DetailedInstrumentEntityExtKt.toDescription(instrument.getExchange());
                    if (str != null) {
                    }
                    arrayList.add(new InfoBoxItemModel(m12700smithersCeaDx_A, str, null, null, false, null, 60, null));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getStockOverviewDetails$lambda$117$lambda$114(DetailedInstrumentEntity.Detail.Stock detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        Double dividendYield = detail.getDividendYield();
        if (dividendYield != null) {
            return MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(dividendYield.doubleValue()), false, 2, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getStockOverviewDetails$lambda$117$lambda$115(DetailedInstrumentEntity.Detail.Stock detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        Float beta = detail.getBeta();
        if (beta != null) {
            return beta.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getStockOverviewDetails$lambda$117$lambda$116(DetailedInstrumentEntity.Detail.Stock detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        Float peRatio = detail.getPeRatio();
        if (peRatio != null) {
            return peRatio.toString();
        }
        return null;
    }

    private final List<InfoBoxItemModel> getEtpOverviewDetails(DetailedInstrumentEntity instrument) {
        Double opening;
        DetailedInstrumentEntity detailedInstrumentEntity;
        AssetTypeEntity assetType;
        String formatInstrumentPrice;
        Double yearChange;
        Double dayHigh;
        DetailedInstrumentEntity detailedInstrumentEntity2;
        AssetTypeEntity assetType2;
        Double dayLow;
        DetailedInstrumentEntity detailedInstrumentEntity3;
        AssetTypeEntity assetType3;
        EnumEntries<EtpOverviewInfo> entries = EtpOverviewInfo.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (EtpOverviewInfo etpOverviewInfo : entries) {
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(etpOverviewInfo.getTitle(), new MfSParam[0]);
            int i = WhenMappings.$EnumSwitchMapping$9[etpOverviewInfo.ordinal()];
            String str = null;
            if (i == 1) {
                DetailedInstrumentEntity.InstrumentPrice price = instrument.getPrice();
                if (price != null && (opening = price.getOpening()) != null) {
                    double doubleValue = opening.doubleValue();
                    DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
                    if (detailsInstrumentUIModel != null && (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) != null && (assetType = detailedInstrumentEntity.getAssetType()) != null) {
                        formatInstrumentPrice = InstrumentUtils.INSTANCE.formatInstrumentPrice(Double.valueOf(doubleValue), assetType, instrument.getCurrency());
                        str = formatInstrumentPrice;
                    }
                }
            } else if (i == 2) {
                DetailedInstrumentEntity.InstrumentPriceHistory priceHistory = instrument.getPriceHistory();
                if (priceHistory != null && (yearChange = priceHistory.getYearChange()) != null) {
                    str = MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(yearChange.doubleValue()), false, 2, null);
                }
            } else if (i == 3) {
                DetailedInstrumentEntity.InstrumentPriceHistory priceHistory2 = instrument.getPriceHistory();
                if (priceHistory2 != null && (dayHigh = priceHistory2.getDayHigh()) != null) {
                    double doubleValue2 = dayHigh.doubleValue();
                    DetailsInstrumentUIModel detailsInstrumentUIModel2 = this.uiInstrumentDetail;
                    if (detailsInstrumentUIModel2 != null && (detailedInstrumentEntity2 = detailsInstrumentUIModel2.getDetailedInstrumentEntity()) != null && (assetType2 = detailedInstrumentEntity2.getAssetType()) != null) {
                        formatInstrumentPrice = InstrumentUtils.INSTANCE.formatInstrumentPrice(Double.valueOf(doubleValue2), assetType2, instrument.getCurrency());
                        str = formatInstrumentPrice;
                    }
                }
            } else if (i == 4) {
                DetailedInstrumentEntity.InstrumentPriceHistory priceHistory3 = instrument.getPriceHistory();
                if (priceHistory3 != null && (dayLow = priceHistory3.getDayLow()) != null) {
                    double doubleValue3 = dayLow.doubleValue();
                    DetailsInstrumentUIModel detailsInstrumentUIModel3 = this.uiInstrumentDetail;
                    if (detailsInstrumentUIModel3 != null && (detailedInstrumentEntity3 = detailsInstrumentUIModel3.getDetailedInstrumentEntity()) != null && (assetType3 = detailedInstrumentEntity3.getAssetType()) != null) {
                        formatInstrumentPrice = InstrumentUtils.INSTANCE.formatInstrumentPrice(Double.valueOf(doubleValue3), assetType3, instrument.getCurrency());
                        str = formatInstrumentPrice;
                    }
                }
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                str = instrument.getExchange().getKey();
            }
            if (str == null) {
                str = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
            }
            arrayList.add(new InfoBoxItemModel(m12700smithersCeaDx_A, str, null, null, false, null, 60, null));
        }
        return arrayList;
    }

    private final SectionInstrumentDetail.DataSource getDataSource() {
        String xoPriceSourceLabel;
        String updatedAt;
        DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
        DetailedInstrumentEntity detailedInstrumentEntity = detailsInstrumentUIModel != null ? detailsInstrumentUIModel.getDetailedInstrumentEntity() : null;
        if (!dataSourceIsVisible() || detailedInstrumentEntity == null) {
            return null;
        }
        if (isMutualFound()) {
            xoPriceSourceLabel = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13659getExchangeAllfundsNameJxLJQgU(), new MfSParam[0]);
        } else if (this.isDiscretionary) {
            xoPriceSourceLabel = DetailedInstrumentEntityExtKt.toDescription(detailedInstrumentEntity.getExchange());
        } else {
            xoPriceSourceLabel = DetailedInstrumentEntityExtKt.toXoPriceSourceLabel(detailedInstrumentEntity.getExchange());
        }
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15115getPortfolioAssetsInstrumentDatasourceTitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, xoPriceSourceLabel));
        StringBuilder sb = new StringBuilder();
        DetailedInstrumentEntity.InstrumentPrice price = detailedInstrumentEntity.getPrice();
        if (price != null && (updatedAt = price.getUpdatedAt()) != null) {
            sb.append(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15116getPortfolioAssetsInstrumentDatasourceUpdateJxLJQgU(), new MfSParam(MfSParam.Key.Date.INSTANCE, MfStringUtils.INSTANCE.formatPerformanceChartTimeMonthShortHours(MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(updatedAt)))));
            sb.append("\n\n");
        }
        sb.append(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15114getPortfolioAssetsInstrumentDatasourceDisclaimerJxLJQgU(), new MfSParam[0]));
        return new SectionInstrumentDetail.DataSource(m12700smithersCeaDx_A, sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a8, code lost:
    
        if (r5 != null) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.moneyfarm.sections.instrument.composable.atoms.InfoBoxItemModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List<InfoBoxItemModel> getInstrumentData(StockDetailUIModel stockModel) {
        Pair<String, Integer> pair;
        EnumEntries<YourInvestmentInfo> entries = YourInvestmentInfo.getEntries();
        ArrayList arrayList = new ArrayList();
        for (YourInvestmentInfo yourInvestmentInfo : entries) {
            String titleFractional = titleFractional(yourInvestmentInfo, stockModel.getFractionalQuantityPrecision());
            int i = WhenMappings.$EnumSwitchMapping$10[yourInvestmentInfo.ordinal()];
            if (i == 1) {
                pair = TuplesKt.to(stockModel.getQuantityFormatted(), null);
            } else if (i == 2) {
                DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
                if (detailsInstrumentUIModel != null) {
                    DetailedInstrumentEntity detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity();
                    if (detailedInstrumentEntity != null) {
                        AssetTypeEntity assetType = detailedInstrumentEntity.getAssetType();
                        if (assetType != null) {
                            pair = TuplesKt.to(InstrumentUtils.INSTANCE.formatInstrumentPrice(Double.valueOf(stockModel.getAveragePriceGross()), assetType, stockModel.getCurrency()), null);
                        }
                    }
                }
                if (r9 != null) {
                }
            } else if (i == 3) {
                pair = stockModel.pricePerformanceGrossFormatted(this.preferencesManager.getPrivateModeEnabled(), stockModel.getCurrency());
            } else if (i == 4) {
                pair = TuplesKt.to(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, stockModel.getMarketValue(), false, false, stockModel.getCurrency(), false, 22, (Object) null), null);
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                String instrumentFxRate = getInstrumentFxRate(stockModel, this.uiInstrumentDetail);
                if (instrumentFxRate != null) {
                    pair = TuplesKt.to(instrumentFxRate, null);
                }
                if (r9 != null) {
                    arrayList.add(r9);
                }
            }
            r9 = new InfoBoxItemModel(titleFractional, pair.component1(), null, pair.component2(), !CollectionsKt.listOf((Object[]) new YourInvestmentInfo[]{YourInvestmentInfo.InvestmentGainLoss, YourInvestmentInfo.FxRate}).contains(yourInvestmentInfo), WhenMappings.$EnumSwitchMapping$10[yourInvestmentInfo.ordinal()] == 2 ? new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit instrumentData$lambda$131$lambda$130;
                    instrumentData$lambda$131$lambda$130 = InstrumentDetailsViewModel.getInstrumentData$lambda$131$lambda$130(InstrumentDetailsViewModel.this);
                    return instrumentData$lambda$131$lambda$130;
                }
            } : null, 4, null);
            if (r9 != null) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getInstrumentData$lambda$131$lambda$130(InstrumentDetailsViewModel instrumentDetailsViewModel) {
        MutableStateFlow<BottomSheetEffect> mutableStateFlow = instrumentDetailsViewModel._bottomSheetEffect;
        do {
        } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), new BottomSheetEffect.GenericKeyMessage(InfoAlert.AveragePrice.INSTANCE.getTitleKey(), InfoAlert.AveragePrice.INSTANCE.getDescriptionKey(), InfoAlert.AveragePrice.INSTANCE.getCtaLabelKey(), null)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002b. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v2, types: [com.moneyfarm.sections.instrument.composable.atoms.InfoBoxItemModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List<InfoBoxItemModel> getBondInstrumentData(StockDetailUIModel instrumentUiInstrumentModel) {
        Pair<String, Integer> pair;
        String m12700smithersCeaDx_A;
        EnumEntries<YourInvestmentBondInfo> entries = YourInvestmentBondInfo.getEntries();
        ArrayList arrayList = new ArrayList();
        for (YourInvestmentBondInfo yourInvestmentBondInfo : entries) {
            switch (WhenMappings.$EnumSwitchMapping$11[yourInvestmentBondInfo.ordinal()]) {
                case 1:
                    pair = TuplesKt.to(instrumentUiInstrumentModel.getQuantityFormatted(), null);
                    r7 = new InfoBoxItemModel(MfS.INSTANCE.m12700smithersCeaDx_A(yourInvestmentBondInfo.getTitle(), new MfSParam[0]), pair.getFirst(), null, pair.getSecond(), !CollectionsKt.listOf((Object[]) new YourInvestmentBondInfo[]{YourInvestmentBondInfo.InvestmentGainLoss, YourInvestmentBondInfo.FxRate}).contains(yourInvestmentBondInfo), WhenMappings.$EnumSwitchMapping$11[yourInvestmentBondInfo.ordinal()] == 2 ? new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit bondInstrumentData$lambda$134$lambda$133;
                            bondInstrumentData$lambda$134$lambda$133 = InstrumentDetailsViewModel.getBondInstrumentData$lambda$134$lambda$133(InstrumentDetailsViewModel.this);
                            return bondInstrumentData$lambda$134$lambda$133;
                        }
                    } : null, 4, null);
                    if (r7 == null) {
                        arrayList.add(r7);
                    }
                case 2:
                    MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
                    BigDecimal valueOf = BigDecimal.valueOf(instrumentUiInstrumentModel.getAveragePriceGross());
                    Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                    BigDecimal valueOf2 = BigDecimal.valueOf(100.0d);
                    Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
                    BigDecimal multiply = valueOf.multiply(valueOf2);
                    Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
                    pair = TuplesKt.to(mfStringUtils.formatBigDecimalToString(multiply), null);
                    r7 = new InfoBoxItemModel(MfS.INSTANCE.m12700smithersCeaDx_A(yourInvestmentBondInfo.getTitle(), new MfSParam[0]), pair.getFirst(), null, pair.getSecond(), !CollectionsKt.listOf((Object[]) new YourInvestmentBondInfo[]{YourInvestmentBondInfo.InvestmentGainLoss, YourInvestmentBondInfo.FxRate}).contains(yourInvestmentBondInfo), WhenMappings.$EnumSwitchMapping$11[yourInvestmentBondInfo.ordinal()] == 2 ? new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit bondInstrumentData$lambda$134$lambda$133;
                            bondInstrumentData$lambda$134$lambda$133 = InstrumentDetailsViewModel.getBondInstrumentData$lambda$134$lambda$133(InstrumentDetailsViewModel.this);
                            return bondInstrumentData$lambda$134$lambda$133;
                        }
                    } : null, 4, null);
                    if (r7 == null) {
                    }
                    break;
                case 3:
                    pair = instrumentUiInstrumentModel.pricePerformanceGrossFormatted(this.preferencesManager.getPrivateModeEnabled(), instrumentUiInstrumentModel.getCurrency());
                    r7 = new InfoBoxItemModel(MfS.INSTANCE.m12700smithersCeaDx_A(yourInvestmentBondInfo.getTitle(), new MfSParam[0]), pair.getFirst(), null, pair.getSecond(), !CollectionsKt.listOf((Object[]) new YourInvestmentBondInfo[]{YourInvestmentBondInfo.InvestmentGainLoss, YourInvestmentBondInfo.FxRate}).contains(yourInvestmentBondInfo), WhenMappings.$EnumSwitchMapping$11[yourInvestmentBondInfo.ordinal()] == 2 ? new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit bondInstrumentData$lambda$134$lambda$133;
                            bondInstrumentData$lambda$134$lambda$133 = InstrumentDetailsViewModel.getBondInstrumentData$lambda$134$lambda$133(InstrumentDetailsViewModel.this);
                            return bondInstrumentData$lambda$134$lambda$133;
                        }
                    } : null, 4, null);
                    if (r7 == null) {
                    }
                    break;
                case 4:
                    pair = TuplesKt.to(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, instrumentUiInstrumentModel.getMarketValue(), false, false, instrumentUiInstrumentModel.getCurrency(), false, 22, (Object) null), null);
                    r7 = new InfoBoxItemModel(MfS.INSTANCE.m12700smithersCeaDx_A(yourInvestmentBondInfo.getTitle(), new MfSParam[0]), pair.getFirst(), null, pair.getSecond(), !CollectionsKt.listOf((Object[]) new YourInvestmentBondInfo[]{YourInvestmentBondInfo.InvestmentGainLoss, YourInvestmentBondInfo.FxRate}).contains(yourInvestmentBondInfo), WhenMappings.$EnumSwitchMapping$11[yourInvestmentBondInfo.ordinal()] == 2 ? new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit bondInstrumentData$lambda$134$lambda$133;
                            bondInstrumentData$lambda$134$lambda$133 = InstrumentDetailsViewModel.getBondInstrumentData$lambda$134$lambda$133(InstrumentDetailsViewModel.this);
                            return bondInstrumentData$lambda$134$lambda$133;
                        }
                    } : null, 4, null);
                    if (r7 == null) {
                    }
                    break;
                case 5:
                    String instrumentFxRate = getInstrumentFxRate(instrumentUiInstrumentModel, this.uiInstrumentDetail);
                    if (instrumentFxRate != null) {
                        pair = TuplesKt.to(instrumentFxRate, null);
                        r7 = new InfoBoxItemModel(MfS.INSTANCE.m12700smithersCeaDx_A(yourInvestmentBondInfo.getTitle(), new MfSParam[0]), pair.getFirst(), null, pair.getSecond(), !CollectionsKt.listOf((Object[]) new YourInvestmentBondInfo[]{YourInvestmentBondInfo.InvestmentGainLoss, YourInvestmentBondInfo.FxRate}).contains(yourInvestmentBondInfo), WhenMappings.$EnumSwitchMapping$11[yourInvestmentBondInfo.ordinal()] == 2 ? new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit bondInstrumentData$lambda$134$lambda$133;
                                bondInstrumentData$lambda$134$lambda$133 = InstrumentDetailsViewModel.getBondInstrumentData$lambda$134$lambda$133(InstrumentDetailsViewModel.this);
                                return bondInstrumentData$lambda$134$lambda$133;
                            }
                        } : null, 4, null);
                    }
                    if (r7 == null) {
                    }
                    break;
                case 6:
                    Number accruedInterest = instrumentUiInstrumentModel.getAccruedInterest();
                    if (accruedInterest == null || (m12700smithersCeaDx_A = InstrumentUtils.formatCurrencyBasedInstrumentPrice$default(InstrumentUtils.INSTANCE, accruedInterest, 0, 0, instrumentUiInstrumentModel.getCurrency(), 6, null)) == null) {
                        m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15127getPortfolioAssetsInstrumentDetailsNotAvailableJxLJQgU(), new MfSParam[0]);
                    }
                    pair = TuplesKt.to(m12700smithersCeaDx_A, null);
                    r7 = new InfoBoxItemModel(MfS.INSTANCE.m12700smithersCeaDx_A(yourInvestmentBondInfo.getTitle(), new MfSParam[0]), pair.getFirst(), null, pair.getSecond(), !CollectionsKt.listOf((Object[]) new YourInvestmentBondInfo[]{YourInvestmentBondInfo.InvestmentGainLoss, YourInvestmentBondInfo.FxRate}).contains(yourInvestmentBondInfo), WhenMappings.$EnumSwitchMapping$11[yourInvestmentBondInfo.ordinal()] == 2 ? new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit bondInstrumentData$lambda$134$lambda$133;
                            bondInstrumentData$lambda$134$lambda$133 = InstrumentDetailsViewModel.getBondInstrumentData$lambda$134$lambda$133(InstrumentDetailsViewModel.this);
                            return bondInstrumentData$lambda$134$lambda$133;
                        }
                    } : null, 4, null);
                    if (r7 == null) {
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getBondInstrumentData$lambda$134$lambda$133(InstrumentDetailsViewModel instrumentDetailsViewModel) {
        instrumentDetailsViewModel._bottomSheetEffect.tryEmit(new BottomSheetEffect.GenericKeyMessage(InfoAlert.AveragePrice.INSTANCE.getTitleKey(), InfoAlert.AveragePrice.INSTANCE.getDescriptionKey(), InfoAlert.AveragePrice.INSTANCE.getCtaLabelKey(), null));
        return Unit.INSTANCE;
    }

    private final List<InfoBoxItemModel> getComplexProductFeatures(DetailedInstrumentEntity detailedInstrumentEntity, GetComplexProductMetaDataUseCase.ComplexProductCommon certificateMetaData) {
        DetailedInstrumentEntity.CertificateBarrierType barrierType;
        String m14992x8a0a163d;
        GetComplexProductMetaDataUseCase.Meta<Float> barrierLevel;
        GetComplexProductMetaDataUseCase.Meta<Float> interestTrigger;
        GetComplexProductMetaDataUseCase.Meta<Float> autoCall;
        GetComplexProductMetaDataUseCase.Meta<Float> participationLevel;
        DetailedInstrumentEntity.InterestType interestType;
        String description;
        GetComplexProductMetaDataUseCase.Meta<BigDecimal> annualYield;
        InfoBoxItemModel buildInstrumentBox;
        List<InfoBoxItemModel> createListBuilder = CollectionsKt.createListBuilder();
        GetComplexProductMetaDataUseCase.OutcomeType outcome = certificateMetaData.getOutcome();
        if (outcome != null && (buildInstrumentBox = buildInstrumentBox(outcome)) != null) {
            createListBuilder.add(buildInstrumentBox);
        }
        boolean z = certificateMetaData instanceof GetComplexProductMetaDataUseCase.BondMetaData;
        GetComplexProductMetaDataUseCase.BondMetaData bondMetaData = z ? (GetComplexProductMetaDataUseCase.BondMetaData) certificateMetaData : null;
        if (bondMetaData != null && (annualYield = bondMetaData.getAnnualYield()) != null) {
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15079getPortfolioAssetsInstrumentCertificateYieldMidLabelJxLJQgU(), new MfSParam[0]), annualYield.getFormatted(), TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15081x6f824e87()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15080x618b1168())));
        }
        GetComplexProductMetaDataUseCase.BondMetaData bondMetaData2 = z ? (GetComplexProductMetaDataUseCase.BondMetaData) certificateMetaData : null;
        if (bondMetaData2 != null && (interestType = bondMetaData2.getInterestType()) != null && (description = InstrumentUtils.INSTANCE.toDescription(interestType)) != null) {
            addInstrumentBoxWith$default(this, createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15021getPortfolioAssetsInstrumentCertificateInterestTypeLabelJxLJQgU(), new MfSParam[0]), description, null, 4, null);
        }
        GetComplexProductMetaDataUseCase.Meta<DetailedInstrumentEntity.DateFrequency> payoutFrequency = certificateMetaData.getPayoutFrequency();
        if (payoutFrequency != null) {
            addInstrumentBoxWith$default(this, createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15039x6408fc7f(), new MfSParam[0]), payoutFrequency.getFormatted(), null, 4, null);
        }
        boolean z2 = certificateMetaData instanceof GetComplexProductMetaDataUseCase.CertificateMetaData;
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData2 = z2 ? (GetComplexProductMetaDataUseCase.CertificateMetaData) certificateMetaData : null;
        if (certificateMetaData2 != null && (participationLevel = certificateMetaData2.getParticipationLevel()) != null) {
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15035xef2a1234(), new MfSParam[0]), participationLevel.getFormatted(), TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15037x5837cbf7()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15036xf2d6f2d8())));
        }
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData3 = z2 ? (GetComplexProductMetaDataUseCase.CertificateMetaData) certificateMetaData : null;
        if (certificateMetaData3 != null && (autoCall = certificateMetaData3.getAutoCall()) != null) {
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14981getPortfolioAssetsInstrumentCertificateAutoCallLabelJxLJQgU(), new MfSParam[0]), autoCall.getFormatted(), TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14983xe100fb39()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14982x6e11599a())));
        }
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData4 = z2 ? (GetComplexProductMetaDataUseCase.CertificateMetaData) certificateMetaData : null;
        if (certificateMetaData4 != null && (interestTrigger = certificateMetaData4.getInterestTrigger()) != null) {
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15015x28269aa7(), new MfSParam[0]), interestTrigger.getFormatted(), TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15017x340d9364()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15016x30589305())));
        }
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData5 = z2 ? (GetComplexProductMetaDataUseCase.CertificateMetaData) certificateMetaData : null;
        Boolean memoryFeature = certificateMetaData5 != null ? certificateMetaData5.getMemoryFeature() : null;
        if (!Intrinsics.areEqual((Object) memoryFeature, (Object) true)) {
            memoryFeature = null;
        }
        if (memoryFeature != null) {
            memoryFeature.booleanValue();
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15031x99623940(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15030xddd5cefc(), new MfSParam[0]), TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15033xf27a2c6b()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15032x603064c())));
        }
        GetComplexProductMetaDataUseCase.Meta<Float> protectionLevel = certificateMetaData.getProtectionLevel();
        if (protectionLevel != null) {
            if (!detailedInstrumentEntity.isGSachs()) {
                protectionLevel = null;
            }
            if (protectionLevel != null) {
                addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15056getPortfolioAssetsInstrumentCertificateProtectionLabelJxLJQgU(), new MfSParam[0]), protectionLevel.getFormatted(), TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15058xa37cfba5()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15057x818eef06())));
            }
        }
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData6 = z2 ? (GetComplexProductMetaDataUseCase.CertificateMetaData) certificateMetaData : null;
        if (certificateMetaData6 != null && (barrierLevel = certificateMetaData6.getBarrierLevel()) != null) {
            addInstrumentBoxWith(createListBuilder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14984getPortfolioAssetsInstrumentCertificateBarrierLevelLabelJxLJQgU(), new MfSParam[0]), barrierLevel.getFormatted(), TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14986x641d6319()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14985x9bb3497a())));
        }
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData7 = z2 ? (GetComplexProductMetaDataUseCase.CertificateMetaData) certificateMetaData : null;
        if (certificateMetaData7 != null && (barrierType = certificateMetaData7.getBarrierType()) != null) {
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14988getPortfolioAssetsInstrumentCertificateBarrierTypeLabelJxLJQgU(), new MfSParam[0]);
            MfS.Companion companion = MfS.INSTANCE;
            int i = WhenMappings.$EnumSwitchMapping$12[barrierType.ordinal()];
            if (i == 1) {
                m14992x8a0a163d = MfSSmithersKey.INSTANCE.m14992x8a0a163d();
            } else if (i == 2) {
                m14992x8a0a163d = MfSSmithersKey.INSTANCE.m14993x1a21f4e9();
            } else if (i == 3) {
                m14992x8a0a163d = MfSSmithersKey.INSTANCE.m14994x6a6d14a9();
            } else if (i == 4) {
                m14992x8a0a163d = MfSSmithersKey.INSTANCE.m14987getPortfolioAssetsInstrumentCertificateBarrierTypeAnnualJxLJQgU();
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                m14992x8a0a163d = MfSSmithersKey.INSTANCE.m14989xd95feeed();
            }
            addInstrumentBoxWith(createListBuilder, m12700smithersCeaDx_A, companion.m12700smithersCeaDx_A(m14992x8a0a163d, new MfSParam[0]), TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14991x69cd3b87()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14990xf4cebe68())));
        }
        return CollectionsKt.build(createListBuilder);
    }

    private final String minimumInvestmentLabel(StockDetailUIModel item) {
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailedInstrumentEntity.Detail details;
        Double d;
        double minimumInvestment = item.getMinimumInvestment();
        switch (WhenMappings.$EnumSwitchMapping$1[item.getAssetType().ordinal()]) {
            case 1:
                if (minimumInvestment > 1.0d) {
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15105getPortfolioAssetsInstrumentChartMinimumInvestmentUnitsJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, Double.valueOf(minimumInvestment), 0, 0, 6, null)));
                }
                return null;
            case 2:
                DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
                if (detailsInstrumentUIModel == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null || (details = detailedInstrumentEntity.getDetails()) == null || (d = (Double) details.asBondDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        double minimumInvestmentLabel$lambda$150;
                        minimumInvestmentLabel$lambda$150 = InstrumentDetailsViewModel.minimumInvestmentLabel$lambda$150((DetailedInstrumentEntity.Detail.Bond) obj);
                        return Double.valueOf(minimumInvestmentLabel$lambda$150);
                    }
                })) == null) {
                    return null;
                }
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15103getPortfolioAssetsInstrumentChartMinimumInvestmentBondJxLJQgU(), new MfSParam(MfSParam.Key.Min.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, Double.valueOf(item.getMinimumInvestment()), 0, 0, 6, null)), new MfSParam(MfSParam.Key.Multiple.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, Double.valueOf(d.doubleValue()), 0, 0, 6, null)));
            case 4:
                if (minimumInvestment > 0.0d) {
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15102getPortfolioAssetsInstrumentChartMinimumInvestmentJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, minimumInvestment, false, false, (String) null, false, 30, (Object) null)));
                }
            case 3:
            case 7:
                return null;
            case 5:
            case 6:
                if (minimumInvestment > 1.0d) {
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15104getPortfolioAssetsInstrumentChartMinimumInvestmentSharesJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, Double.valueOf(minimumInvestment), 0, 0, 6, null)));
                }
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double minimumInvestmentLabel$lambda$150(DetailedInstrumentEntity.Detail.Bond it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getNominalAmount();
    }

    private final Set<SectionInstrumentDetail.Performance.Button> buildAdviceAndExecutionInstrumentActions(PortfolioDefinition portfolio, DetailsInstrumentUIModel instrumentDetails) {
        DetailedInstrumentEntity detailedInstrumentEntity;
        if (portfolio != null && instrumentDetails.getPortfolioBasedStock().getTradableQuantity().doubleValue() > 0.0d && (detailedInstrumentEntity = instrumentDetails.getDetailedInstrumentEntity()) != null && DetailedInstrumentEntityExtKt.isComplexProduct(detailedInstrumentEntity)) {
            return SetsKt.setOf(new SectionInstrumentDetail.Performance.Button.SellGS(null, portfolio.getId(), instrumentDetails.getDetailedInstrumentEntity(), null, 9, null));
        }
        return SetsKt.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0184 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.moneyfarm.sections.instrument.InstrumentDetailsViewModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object buildXOInstrumentActions(PortfolioDefinition portfolioDefinition, DetailsInstrumentUIModel detailsInstrumentUIModel, boolean z, Continuation<? super Set<? extends SectionInstrumentDetail.Performance.Button>> continuation) {
        InstrumentDetailsViewModel$buildXOInstrumentActions$1 instrumentDetailsViewModel$buildXOInstrumentActions$1;
        int i;
        String m15089x1580de7d;
        String m15107x9484134;
        String str;
        String str2;
        PortfolioDefinition portfolioDefinition2;
        boolean z2;
        Object obj;
        PortfolioDefinition portfolioDefinition3;
        DetailsInstrumentUIModel detailsInstrumentUIModel2;
        int i2;
        Object buildXOInstrumentActionsWithPortfolio;
        int i3;
        PortfolioDefinition portfolioDefinition4;
        DetailsInstrumentUIModel detailsInstrumentUIModel3;
        int i4;
        Set set;
        Set set2;
        EtnAppropriateness etnAppropriateness;
        List list;
        SectionInstrumentDetail.Performance.Button.CreateXOPortfolio createXOPortfolio;
        PortfolioApplicationEntity portfolioApplicationEntity;
        String applicationId;
        if (continuation instanceof InstrumentDetailsViewModel$buildXOInstrumentActions$1) {
            instrumentDetailsViewModel$buildXOInstrumentActions$1 = (InstrumentDetailsViewModel$buildXOInstrumentActions$1) continuation;
            if ((instrumentDetailsViewModel$buildXOInstrumentActions$1.label & Integer.MIN_VALUE) != 0) {
                instrumentDetailsViewModel$buildXOInstrumentActions$1.label -= Integer.MIN_VALUE;
                InstrumentDetailsViewModel$buildXOInstrumentActions$1 instrumentDetailsViewModel$buildXOInstrumentActions$12 = instrumentDetailsViewModel$buildXOInstrumentActions$1;
                Object obj2 = instrumentDetailsViewModel$buildXOInstrumentActions$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentDetailsViewModel$buildXOInstrumentActions$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    InstrumentDetailsPageArgs instrumentDetailsPageArgs = this.args;
                    if (instrumentDetailsPageArgs instanceof InstrumentDetailsPageArgs.WithPortfolio) {
                        if (portfolioDefinition != null) {
                            ShouldShowEtnAlertUseCase shouldShowEtnAlertUseCase = this.shouldShowEtnAlertUseCase;
                            DetailedInstrumentEntity detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity();
                            instrumentDetailsViewModel$buildXOInstrumentActions$12.L$0 = portfolioDefinition;
                            instrumentDetailsViewModel$buildXOInstrumentActions$12.L$1 = detailsInstrumentUIModel;
                            instrumentDetailsViewModel$buildXOInstrumentActions$12.L$2 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                            instrumentDetailsViewModel$buildXOInstrumentActions$12.Z$0 = z;
                            instrumentDetailsViewModel$buildXOInstrumentActions$12.I$0 = 0;
                            instrumentDetailsViewModel$buildXOInstrumentActions$12.label = 1;
                            Object execute2 = shouldShowEtnAlertUseCase.execute2(detailedInstrumentEntity, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) instrumentDetailsViewModel$buildXOInstrumentActions$12);
                            if (execute2 != coroutine_suspended) {
                                portfolioDefinition2 = portfolioDefinition;
                                z2 = z;
                                obj = execute2;
                                portfolioDefinition3 = portfolioDefinition2;
                                detailsInstrumentUIModel2 = detailsInstrumentUIModel;
                                i2 = 0;
                                Boolean bool = (Boolean) ((Either) obj).getOrNull();
                                if (bool == null) {
                                }
                                InstrumentDetailsPageArgs.WithPortfolio withPortfolio = (InstrumentDetailsPageArgs.WithPortfolio) this.args;
                                instrumentDetailsViewModel$buildXOInstrumentActions$12.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition3);
                                instrumentDetailsViewModel$buildXOInstrumentActions$12.L$1 = SpillingKt.nullOutSpilledVariable(detailsInstrumentUIModel2);
                                instrumentDetailsViewModel$buildXOInstrumentActions$12.L$2 = SpillingKt.nullOutSpilledVariable(portfolioDefinition2);
                                instrumentDetailsViewModel$buildXOInstrumentActions$12.Z$0 = z2;
                                instrumentDetailsViewModel$buildXOInstrumentActions$12.I$0 = i2;
                                instrumentDetailsViewModel$buildXOInstrumentActions$12.I$1 = r13;
                                instrumentDetailsViewModel$buildXOInstrumentActions$12.label = 2;
                                buildXOInstrumentActionsWithPortfolio = buildXOInstrumentActionsWithPortfolio(detailsInstrumentUIModel2, withPortfolio, portfolioDefinition3, z2, instrumentDetailsViewModel$buildXOInstrumentActions$12);
                                if (buildXOInstrumentActionsWithPortfolio != coroutine_suspended) {
                                }
                            }
                        }
                    } else {
                        if (!(instrumentDetailsPageArgs instanceof InstrumentDetailsPageArgs.WithXoProduct)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (FeatureProviders.INSTANCE.isEnabled(new Feature.XOProducts())) {
                            int i5 = WhenMappings.$EnumSwitchMapping$13[((InstrumentDetailsPageArgs.WithXoProduct) this.args).getProduct().ordinal()];
                            if (i5 == 1) {
                                m15089x1580de7d = MfSSmithersKey.INSTANCE.m15089x1580de7d();
                            } else {
                                if (i5 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                m15089x1580de7d = MfSSmithersKey.INSTANCE.m15088x378dc435();
                            }
                            int i6 = WhenMappings.$EnumSwitchMapping$13[((InstrumentDetailsPageArgs.WithXoProduct) this.args).getProduct().ordinal()];
                            if (i6 == 1) {
                                m15107x9484134 = MfSSmithersKey.INSTANCE.m15107x9484134();
                            } else {
                                if (i6 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                m15107x9484134 = MfSSmithersKey.INSTANCE.m15106x2b5526ec();
                            }
                            UserDataSource userDataSource = this.userDataSource;
                            List<? extends ProductEntity> listOf = CollectionsKt.listOf(((InstrumentDetailsPageArgs.WithXoProduct) this.args).getProduct().getValue());
                            instrumentDetailsViewModel$buildXOInstrumentActions$12.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                            instrumentDetailsViewModel$buildXOInstrumentActions$12.L$1 = SpillingKt.nullOutSpilledVariable(detailsInstrumentUIModel);
                            instrumentDetailsViewModel$buildXOInstrumentActions$12.L$2 = m15089x1580de7d;
                            instrumentDetailsViewModel$buildXOInstrumentActions$12.L$3 = m15107x9484134;
                            instrumentDetailsViewModel$buildXOInstrumentActions$12.Z$0 = z;
                            instrumentDetailsViewModel$buildXOInstrumentActions$12.label = 4;
                            Object activePortfolioApplications = userDataSource.getActivePortfolioApplications(listOf, instrumentDetailsViewModel$buildXOInstrumentActions$12);
                            if (activePortfolioApplications != coroutine_suspended) {
                                str = m15089x1580de7d;
                                obj2 = activePortfolioApplications;
                                str2 = m15107x9484134;
                                list = (List) ((Either) obj2).getOrNull();
                                if (list == null) {
                                }
                                createXOPortfolio = new SectionInstrumentDetail.Performance.Button.CreateXOPortfolio(MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0]), ((InstrumentDetailsPageArgs.WithXoProduct) this.args).getProduct(), ((InstrumentDetailsPageArgs.WithXoProduct) this.args).getInstrumentId(), ((InstrumentDetailsPageArgs.WithXoProduct) this.args).getAddToRecurringPlan(), null, 16, null);
                                return SetsKt.setOf(createXOPortfolio);
                            }
                        } else {
                            return SetsKt.emptySet();
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    int i7 = instrumentDetailsViewModel$buildXOInstrumentActions$12.I$0;
                    boolean z3 = instrumentDetailsViewModel$buildXOInstrumentActions$12.Z$0;
                    PortfolioDefinition portfolioDefinition5 = (PortfolioDefinition) instrumentDetailsViewModel$buildXOInstrumentActions$12.L$2;
                    DetailsInstrumentUIModel detailsInstrumentUIModel4 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$buildXOInstrumentActions$12.L$1;
                    PortfolioDefinition portfolioDefinition6 = (PortfolioDefinition) instrumentDetailsViewModel$buildXOInstrumentActions$12.L$0;
                    ResultKt.throwOnFailure(obj2);
                    i2 = i7;
                    detailsInstrumentUIModel2 = detailsInstrumentUIModel4;
                    portfolioDefinition2 = portfolioDefinition5;
                    z2 = z3;
                    obj = obj2;
                    portfolioDefinition3 = portfolioDefinition6;
                    Boolean bool2 = (Boolean) ((Either) obj).getOrNull();
                    ?? booleanValue = bool2 == null ? bool2.booleanValue() : 0;
                    InstrumentDetailsPageArgs.WithPortfolio withPortfolio2 = (InstrumentDetailsPageArgs.WithPortfolio) this.args;
                    instrumentDetailsViewModel$buildXOInstrumentActions$12.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition3);
                    instrumentDetailsViewModel$buildXOInstrumentActions$12.L$1 = SpillingKt.nullOutSpilledVariable(detailsInstrumentUIModel2);
                    instrumentDetailsViewModel$buildXOInstrumentActions$12.L$2 = SpillingKt.nullOutSpilledVariable(portfolioDefinition2);
                    instrumentDetailsViewModel$buildXOInstrumentActions$12.Z$0 = z2;
                    instrumentDetailsViewModel$buildXOInstrumentActions$12.I$0 = i2;
                    instrumentDetailsViewModel$buildXOInstrumentActions$12.I$1 = booleanValue;
                    instrumentDetailsViewModel$buildXOInstrumentActions$12.label = 2;
                    buildXOInstrumentActionsWithPortfolio = buildXOInstrumentActionsWithPortfolio(detailsInstrumentUIModel2, withPortfolio2, portfolioDefinition3, z2, instrumentDetailsViewModel$buildXOInstrumentActions$12);
                    if (buildXOInstrumentActionsWithPortfolio != coroutine_suspended) {
                        PortfolioDefinition portfolioDefinition7 = portfolioDefinition3;
                        obj2 = buildXOInstrumentActionsWithPortfolio;
                        i3 = i2;
                        portfolioDefinition4 = portfolioDefinition7;
                        detailsInstrumentUIModel3 = detailsInstrumentUIModel2;
                        i4 = booleanValue;
                        set = (Set) obj2;
                        if (i4 != 0) {
                        }
                        if (set != null) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 2) {
                    i4 = instrumentDetailsViewModel$buildXOInstrumentActions$12.I$1;
                    i3 = instrumentDetailsViewModel$buildXOInstrumentActions$12.I$0;
                    z2 = instrumentDetailsViewModel$buildXOInstrumentActions$12.Z$0;
                    portfolioDefinition2 = (PortfolioDefinition) instrumentDetailsViewModel$buildXOInstrumentActions$12.L$2;
                    detailsInstrumentUIModel3 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$buildXOInstrumentActions$12.L$1;
                    portfolioDefinition4 = (PortfolioDefinition) instrumentDetailsViewModel$buildXOInstrumentActions$12.L$0;
                    ResultKt.throwOnFailure(obj2);
                    set = (Set) obj2;
                    if (i4 != 0) {
                        GetEtnAppropriatenessUseCase getEtnAppropriatenessUseCase = this.getEtnAppropriatenessUseCase;
                        None none = None.INSTANCE;
                        instrumentDetailsViewModel$buildXOInstrumentActions$12.L$0 = SpillingKt.nullOutSpilledVariable(portfolioDefinition4);
                        instrumentDetailsViewModel$buildXOInstrumentActions$12.L$1 = SpillingKt.nullOutSpilledVariable(detailsInstrumentUIModel3);
                        instrumentDetailsViewModel$buildXOInstrumentActions$12.L$2 = SpillingKt.nullOutSpilledVariable(portfolioDefinition2);
                        instrumentDetailsViewModel$buildXOInstrumentActions$12.L$3 = set;
                        instrumentDetailsViewModel$buildXOInstrumentActions$12.Z$0 = z2;
                        instrumentDetailsViewModel$buildXOInstrumentActions$12.I$0 = i3;
                        instrumentDetailsViewModel$buildXOInstrumentActions$12.I$1 = i4;
                        instrumentDetailsViewModel$buildXOInstrumentActions$12.label = 3;
                        Object execute = getEtnAppropriatenessUseCase.execute(none, (Continuation<? super Either<? extends MfErrorEntity, ? extends EtnAppropriateness>>) instrumentDetailsViewModel$buildXOInstrumentActions$12);
                        if (execute != coroutine_suspended) {
                            obj2 = execute;
                            set2 = set;
                            etnAppropriateness = (EtnAppropriateness) ((Either) obj2).getOrNull();
                            if (etnAppropriateness == EtnAppropriateness.ON) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (set != null) {
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z4 = instrumentDetailsViewModel$buildXOInstrumentActions$12.Z$0;
                        str2 = (String) instrumentDetailsViewModel$buildXOInstrumentActions$12.L$3;
                        str = (String) instrumentDetailsViewModel$buildXOInstrumentActions$12.L$2;
                        ResultKt.throwOnFailure(obj2);
                        list = (List) ((Either) obj2).getOrNull();
                        if (list == null && (portfolioApplicationEntity = (PortfolioApplicationEntity) CollectionsKt.firstOrNull(list)) != null && (applicationId = portfolioApplicationEntity.getApplicationId()) != null) {
                            createXOPortfolio = new SectionInstrumentDetail.Performance.Button.ResumeXOApplication(MfS.INSTANCE.m12700smithersCeaDx_A(str2, new MfSParam[0]), ((InstrumentDetailsPageArgs.WithXoProduct) this.args).getProduct(), applicationId, null, 8, null);
                        } else {
                            createXOPortfolio = new SectionInstrumentDetail.Performance.Button.CreateXOPortfolio(MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0]), ((InstrumentDetailsPageArgs.WithXoProduct) this.args).getProduct(), ((InstrumentDetailsPageArgs.WithXoProduct) this.args).getInstrumentId(), ((InstrumentDetailsPageArgs.WithXoProduct) this.args).getAddToRecurringPlan(), null, 16, null);
                        }
                        return SetsKt.setOf(createXOPortfolio);
                    }
                    int i8 = instrumentDetailsViewModel$buildXOInstrumentActions$12.I$1;
                    int i9 = instrumentDetailsViewModel$buildXOInstrumentActions$12.I$0;
                    boolean z5 = instrumentDetailsViewModel$buildXOInstrumentActions$12.Z$0;
                    set2 = (Set) instrumentDetailsViewModel$buildXOInstrumentActions$12.L$3;
                    ResultKt.throwOnFailure(obj2);
                    etnAppropriateness = (EtnAppropriateness) ((Either) obj2).getOrNull();
                    if (etnAppropriateness == EtnAppropriateness.ON) {
                        return SetsKt.setOf(new SectionInstrumentDetail.Performance.Button.FillEtnForm(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14974getPortfolioAssetsInstrumentActionQuestionnaireEtnJxLJQgU(), new MfSParam[0]), etnAppropriateness == EtnAppropriateness.OFF, etnAppropriateness == EtnAppropriateness.COOLING ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14976getPortfolioAssetsInstrumentActionSubtitleEtnJxLJQgU(), new MfSParam[0]) : null));
                    }
                    set = set2;
                    if (set != null) {
                        return set;
                    }
                }
                return SetsKt.emptySet();
            }
        }
        instrumentDetailsViewModel$buildXOInstrumentActions$1 = new InstrumentDetailsViewModel$buildXOInstrumentActions$1(this, continuation);
        InstrumentDetailsViewModel$buildXOInstrumentActions$1 instrumentDetailsViewModel$buildXOInstrumentActions$122 = instrumentDetailsViewModel$buildXOInstrumentActions$1;
        Object obj22 = instrumentDetailsViewModel$buildXOInstrumentActions$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentDetailsViewModel$buildXOInstrumentActions$122.label;
        if (i != 0) {
        }
        return SetsKt.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object buildXOInstrumentActionsWithPortfolio(DetailsInstrumentUIModel detailsInstrumentUIModel, InstrumentDetailsPageArgs.WithPortfolio withPortfolio, PortfolioDefinition portfolioDefinition, boolean z, Continuation<? super Set<? extends SectionInstrumentDetail.Performance.Button>> continuation) {
        InstrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1 instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1;
        Object coroutine_suspended;
        int i;
        Currency currency;
        Currency currency2;
        Currency currency3;
        Currency currency4;
        DetailsInstrumentUIModel detailsInstrumentUIModel2;
        InstrumentDetailsPageArgs.WithPortfolio withPortfolio2;
        boolean z2;
        Double d;
        PortfolioDefinition portfolioDefinition2;
        Object execute2;
        InstrumentDetailsPageArgs.WithPortfolio withPortfolio3;
        Currency currency5;
        Currency currency6;
        Double d2;
        boolean z3;
        boolean z4;
        String m15085getPortfolioAssetsInstrumentChartBuyJxLJQgU;
        boolean z5;
        int i2;
        PortfolioDefinition portfolioDefinition3;
        DetailsInstrumentUIModel detailsInstrumentUIModel3;
        String m15094getPortfolioAssetsInstrumentChartFromRecurringEditCancelJxLJQgU;
        if (continuation instanceof InstrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1) {
            instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1 = (InstrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1) continuation;
            if ((instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.label & Integer.MIN_VALUE) != 0) {
                instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.label -= Integer.MIN_VALUE;
                Object obj = instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!FeatureProviders.INSTANCE.isEnabled(new Feature.XOProducts())) {
                        return SetsKt.emptySet();
                    }
                    String currencyCode = I18n.INSTANCE.getCurrencyCode(I18n.INSTANCE.getPlatformData());
                    Currency[] values = Currency.values();
                    int length = values.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            currency = null;
                            break;
                        }
                        currency = values[i3];
                        Currency currency7 = currency;
                        if (currencyCode != null && StringsKt.equals(currencyCode, currency7.getKey(), true)) {
                            break;
                        }
                        i3++;
                    }
                    Currency currency8 = currency;
                    currency2 = currency8 == null ? Currency.Undefined : currency8;
                    String currency9 = detailsInstrumentUIModel.getInstrumentBasedStock().getCurrency();
                    Currency[] values2 = Currency.values();
                    int length2 = values2.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            currency3 = null;
                            break;
                        }
                        currency3 = values2[i4];
                        Currency currency10 = currency3;
                        if (currency9 != null && StringsKt.equals(currency9, currency10.getKey(), true)) {
                            break;
                        }
                        i4++;
                    }
                    Currency currency11 = currency3;
                    currency4 = currency11 == null ? Currency.Undefined : currency11;
                    if (currency2 != currency4) {
                        GetFxRateUseCase getFxRateUseCase = this.getFxRateUseCase;
                        GetFxRateUseCaseRequest getFxRateUseCaseRequest = new GetFxRateUseCaseRequest(currency4, currency2);
                        detailsInstrumentUIModel2 = detailsInstrumentUIModel;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$0 = detailsInstrumentUIModel2;
                        withPortfolio2 = withPortfolio;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$1 = withPortfolio2;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$2 = portfolioDefinition;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$3 = SpillingKt.nullOutSpilledVariable(currency2);
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$4 = SpillingKt.nullOutSpilledVariable(currency4);
                        z2 = z;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.Z$0 = z2;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.label = 1;
                        obj = getFxRateUseCase.execute2(getFxRateUseCaseRequest, (Continuation<? super Either<? extends MfErrorEntity, Double>>) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1);
                        if (obj != coroutine_suspended) {
                            portfolioDefinition2 = portfolioDefinition;
                        }
                        return coroutine_suspended;
                    }
                    detailsInstrumentUIModel2 = detailsInstrumentUIModel;
                    withPortfolio2 = withPortfolio;
                    z2 = z;
                    d = null;
                    portfolioDefinition2 = portfolioDefinition;
                    CanTradeFxInstrumentUseCase canTradeFxInstrumentUseCase = this.canTradeFxInstrumentUseCase;
                    instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$0 = detailsInstrumentUIModel2;
                    instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$1 = withPortfolio2;
                    instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$2 = portfolioDefinition2;
                    instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$3 = SpillingKt.nullOutSpilledVariable(currency2);
                    instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$4 = SpillingKt.nullOutSpilledVariable(currency4);
                    instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$5 = SpillingKt.nullOutSpilledVariable(d);
                    instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.Z$0 = z2;
                    instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.label = 2;
                    execute2 = canTradeFxInstrumentUseCase.execute2(d, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1);
                    if (execute2 != coroutine_suspended) {
                        withPortfolio3 = withPortfolio2;
                        currency5 = currency2;
                        currency6 = currency4;
                        d2 = d;
                        obj = execute2;
                        z3 = z2;
                        boolean areEqual = Intrinsics.areEqual(((Either) obj).getOrNull(), Boxing.boxBoolean(true));
                        boolean invoke = this.assetTypeRecurringPlanSupportUseCase.invoke(detailsInstrumentUIModel2.getPortfolioBasedStock().getAssetType());
                        z4 = true;
                        if (!FeatureProviders.INSTANCE.isEnabled(new Feature.RecurringPlan())) {
                        }
                        if (!withPortfolio3.getAddToRecurringPlan()) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i2 = instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.I$0;
                        boolean z6 = instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.Z$2;
                        z5 = instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.Z$1;
                        boolean z7 = instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.Z$0;
                        portfolioDefinition3 = (PortfolioDefinition) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$2;
                        withPortfolio3 = (InstrumentDetailsPageArgs.WithPortfolio) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$1;
                        detailsInstrumentUIModel3 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        z4 = true;
                        boolean hasRecurringPromo = this.promoMapper.hasRecurringPromo((PromoFreeFeesEntity) ((Either) obj).getOrNull(), withPortfolio3.getInstrumentId());
                        if (z5) {
                            m15094getPortfolioAssetsInstrumentChartFromRecurringEditCancelJxLJQgU = MfSSmithersKey.INSTANCE.m15087getPortfolioAssetsInstrumentChartBuyNotAvailableJxLJQgU();
                        } else if (hasRecurringPromo) {
                            m15094getPortfolioAssetsInstrumentChartFromRecurringEditCancelJxLJQgU = MfSSmithersKey.INSTANCE.m15095getPortfolioAssetsInstrumentChartFromRecurringPromoJxLJQgU();
                        } else {
                            m15094getPortfolioAssetsInstrumentChartFromRecurringEditCancelJxLJQgU = MfSSmithersKey.INSTANCE.m15094getPortfolioAssetsInstrumentChartFromRecurringEditCancelJxLJQgU();
                        }
                        return SetsKt.setOf(new SectionInstrumentDetail.Performance.Button.AddToRecurringPlan(null, portfolioDefinition3.getAccount().getProduct().getId(), portfolioDefinition3.getId(), portfolioDefinition3.getName(), detailsInstrumentUIModel3.getPortfolioBasedStock(), MfS.INSTANCE.m12700smithersCeaDx_A(m15094getPortfolioAssetsInstrumentChartFromRecurringEditCancelJxLJQgU, new MfSParam[0]), i2 == 0 ? z4 : false, 1, null));
                    }
                    z3 = instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.Z$0;
                    Double d3 = (Double) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$5;
                    Currency currency12 = (Currency) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$4;
                    Currency currency13 = (Currency) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$3;
                    portfolioDefinition2 = (PortfolioDefinition) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$2;
                    InstrumentDetailsPageArgs.WithPortfolio withPortfolio4 = (InstrumentDetailsPageArgs.WithPortfolio) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$1;
                    DetailsInstrumentUIModel detailsInstrumentUIModel4 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    d2 = d3;
                    withPortfolio3 = withPortfolio4;
                    detailsInstrumentUIModel2 = detailsInstrumentUIModel4;
                    currency5 = currency13;
                    currency6 = currency12;
                    boolean areEqual2 = Intrinsics.areEqual(((Either) obj).getOrNull(), Boxing.boxBoolean(true));
                    boolean invoke2 = this.assetTypeRecurringPlanSupportUseCase.invoke(detailsInstrumentUIModel2.getPortfolioBasedStock().getAssetType());
                    z4 = true;
                    int i5 = (!FeatureProviders.INSTANCE.isEnabled(new Feature.RecurringPlan()) && invoke2 && areEqual2) ? 1 : 0;
                    if (!withPortfolio3.getAddToRecurringPlan()) {
                        PromoFreeFeesUseCase promoFreeFeesUseCase = this.promoFreeFeesUseCase;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$0 = detailsInstrumentUIModel2;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$1 = withPortfolio3;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$2 = portfolioDefinition2;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$3 = SpillingKt.nullOutSpilledVariable(currency5);
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$4 = SpillingKt.nullOutSpilledVariable(currency6);
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$5 = SpillingKt.nullOutSpilledVariable(d2);
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.Z$0 = z3;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.Z$1 = areEqual2;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.Z$2 = invoke2;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.I$0 = i5;
                        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.label = 3;
                        Object invoke3 = promoFreeFeesUseCase.invoke(instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1);
                        if (invoke3 != coroutine_suspended) {
                            z5 = areEqual2;
                            obj = invoke3;
                            i2 = i5;
                            portfolioDefinition3 = portfolioDefinition2;
                            detailsInstrumentUIModel3 = detailsInstrumentUIModel2;
                            boolean hasRecurringPromo2 = this.promoMapper.hasRecurringPromo((PromoFreeFeesEntity) ((Either) obj).getOrNull(), withPortfolio3.getInstrumentId());
                            if (z5) {
                            }
                            return SetsKt.setOf(new SectionInstrumentDetail.Performance.Button.AddToRecurringPlan(null, portfolioDefinition3.getAccount().getProduct().getId(), portfolioDefinition3.getId(), portfolioDefinition3.getName(), detailsInstrumentUIModel3.getPortfolioBasedStock(), MfS.INSTANCE.m12700smithersCeaDx_A(m15094getPortfolioAssetsInstrumentChartFromRecurringEditCancelJxLJQgU, new MfSParam[0]), i2 == 0 ? z4 : false, 1, null));
                        }
                        return coroutine_suspended;
                    }
                    Set createSetBuilder = SetsKt.createSetBuilder();
                    if (detailsInstrumentUIModel2.getPortfolioBasedStock().getTradableQuantity().doubleValue() > 0.0d) {
                        createSetBuilder.add(new SectionInstrumentDetail.Performance.Button.Sell(null, portfolioDefinition2.getAccount().getProduct().getId(), portfolioDefinition2.getId(), portfolioDefinition2.getName(), detailsInstrumentUIModel2.getPortfolioBasedStock(), !z3, null, 65, null));
                    }
                    MfS.Companion companion = MfS.INSTANCE;
                    if (detailsInstrumentUIModel2.getPortfolioBasedStock().getTradableQuantity().doubleValue() > 0.0d) {
                        m15085getPortfolioAssetsInstrumentChartBuyJxLJQgU = MfSSmithersKey.INSTANCE.m15086getPortfolioAssetsInstrumentChartBuyMoreJxLJQgU();
                    } else {
                        m15085getPortfolioAssetsInstrumentChartBuyJxLJQgU = MfSSmithersKey.INSTANCE.m15085getPortfolioAssetsInstrumentChartBuyJxLJQgU();
                    }
                    createSetBuilder.add(new SectionInstrumentDetail.Performance.Button.Buy(companion.m12700smithersCeaDx_A(m15085getPortfolioAssetsInstrumentChartBuyJxLJQgU, new MfSParam[0]), portfolioDefinition2.getAccount().getProduct().getId(), portfolioDefinition2.getId(), portfolioDefinition2.getName(), i5, detailsInstrumentUIModel2.getPortfolioBasedStock(), !z3, null, 128, null));
                    return SetsKt.build(createSetBuilder);
                }
                boolean z8 = instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.Z$0;
                currency4 = (Currency) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$4;
                currency2 = (Currency) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$3;
                portfolioDefinition2 = (PortfolioDefinition) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$2;
                InstrumentDetailsPageArgs.WithPortfolio withPortfolio5 = (InstrumentDetailsPageArgs.WithPortfolio) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$1;
                DetailsInstrumentUIModel detailsInstrumentUIModel5 = (DetailsInstrumentUIModel) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$0;
                ResultKt.throwOnFailure(obj);
                withPortfolio2 = withPortfolio5;
                detailsInstrumentUIModel2 = detailsInstrumentUIModel5;
                z2 = z8;
                d = (Double) ((Either) obj).getOrNull();
                CanTradeFxInstrumentUseCase canTradeFxInstrumentUseCase2 = this.canTradeFxInstrumentUseCase;
                instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$0 = detailsInstrumentUIModel2;
                instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$1 = withPortfolio2;
                instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$2 = portfolioDefinition2;
                instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$3 = SpillingKt.nullOutSpilledVariable(currency2);
                instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$4 = SpillingKt.nullOutSpilledVariable(currency4);
                instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$5 = SpillingKt.nullOutSpilledVariable(d);
                instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.Z$0 = z2;
                instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.label = 2;
                execute2 = canTradeFxInstrumentUseCase2.execute2(d, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1);
                if (execute2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        }
        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1 = new InstrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1(this, continuation);
        Object obj2 = instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.label;
        if (i != 0) {
        }
        d = (Double) ((Either) obj2).getOrNull();
        CanTradeFxInstrumentUseCase canTradeFxInstrumentUseCase22 = this.canTradeFxInstrumentUseCase;
        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$0 = detailsInstrumentUIModel2;
        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$1 = withPortfolio2;
        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$2 = portfolioDefinition2;
        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$3 = SpillingKt.nullOutSpilledVariable(currency2);
        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$4 = SpillingKt.nullOutSpilledVariable(currency4);
        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.L$5 = SpillingKt.nullOutSpilledVariable(d);
        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.Z$0 = z2;
        instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1.label = 2;
        execute2 = canTradeFxInstrumentUseCase22.execute2(d, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) instrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1);
        if (execute2 != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean addInstrumentBoxWith$default(InstrumentDetailsViewModel instrumentDetailsViewModel, List list, String str, String str2, Pair pair, int i, Object obj) {
        if ((i & 4) != 0) {
            pair = null;
        }
        return instrumentDetailsViewModel.addInstrumentBoxWith(list, str, str2, pair);
    }

    private final boolean addInstrumentBoxWith(List<InfoBoxItemModel> list, String str, String str2, Pair<MfSSmithersKey, MfSSmithersKey> pair) {
        Function0 function0;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        if (pair != null) {
            final String m12710unboximpl = pair.component1().m12710unboximpl();
            final String m12710unboximpl2 = pair.component2().m12710unboximpl();
            function0 = new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit addInstrumentBoxWith$lambda$156$lambda$155;
                    addInstrumentBoxWith$lambda$156$lambda$155 = InstrumentDetailsViewModel.addInstrumentBoxWith$lambda$156$lambda$155(InstrumentDetailsViewModel.this, m12710unboximpl, m12710unboximpl2);
                    return addInstrumentBoxWith$lambda$156$lambda$155;
                }
            };
        } else {
            function0 = null;
        }
        return list.add(new InfoBoxItemModel(str, str3, null, null, false, function0, 28, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addInstrumentBoxWith$lambda$156$lambda$155(InstrumentDetailsViewModel instrumentDetailsViewModel, String str, String str2) {
        instrumentDetailsViewModel._bottomSheetEffect.tryEmit(new BottomSheetEffect.GenericKeyMessage(str, str2, MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), null));
        return Unit.INSTANCE;
    }

    private final InfoBoxItemModel buildInstrumentBox(GetComplexProductMetaDataUseCase.OutcomeType outcomeType) {
        String m12700smithersCeaDx_A;
        String m12700smithersCeaDx_A2;
        Pair pair;
        if (outcomeType instanceof GetComplexProductMetaDataUseCase.OutcomeType.InterestRate) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15011getPortfolioAssetsInstrumentCertificateInterestRateLabelJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15014getPortfolioAssetsInstrumentCertificateInterestRateValueJxLJQgU(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.InterestRate) outcomeType).getFormattedPercentage()));
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15013xd2836f6()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15012x2d589a17()));
        } else if (outcomeType instanceof GetComplexProductMetaDataUseCase.OutcomeType.InterestRateFrom) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15007x4a748acb(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15010xa339d048(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.InterestRateFrom) outcomeType).getFormattedPercentage()));
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15009x426419c0()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15008x326f261()));
        } else if (outcomeType instanceof GetComplexProductMetaDataUseCase.OutcomeType.PotentialCoupon) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15044x12527fb1(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15047x6b17c52e(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.PotentialCoupon) outcomeType).getFormattedPercentage()));
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15046xc399449a()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15045xbbccebb()));
        } else if (outcomeType instanceof GetComplexProductMetaDataUseCase.OutcomeType.PotentialReturnCapped) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15048xc75982a(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15051x653adda7(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.PotentialReturnCapped) outcomeType).getFormattedPercentage()));
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15050x6a1f8fc1()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15049x29dcec22()));
        } else {
            if (!Intrinsics.areEqual(outcomeType, GetComplexProductMetaDataUseCase.OutcomeType.PotentialReturnUncapped.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15052x12f5d9b1(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15055x6bbb1f2e(), new MfSParam[0]);
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15054x44fe2a9a()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15053xc78034bb()));
        }
        String str = m12700smithersCeaDx_A2;
        String str2 = m12700smithersCeaDx_A;
        final String m12710unboximpl = ((MfSSmithersKey) pair.component1()).m12710unboximpl();
        final String m12710unboximpl2 = ((MfSSmithersKey) pair.component2()).m12710unboximpl();
        return new InfoBoxItemModel(str2, str, null, null, false, new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit buildInstrumentBox$lambda$159$lambda$158;
                buildInstrumentBox$lambda$159$lambda$158 = InstrumentDetailsViewModel.buildInstrumentBox$lambda$159$lambda$158(InstrumentDetailsViewModel.this, m12710unboximpl, m12710unboximpl2);
                return buildInstrumentBox$lambda$159$lambda$158;
            }
        }, 28, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildInstrumentBox$lambda$159$lambda$158(InstrumentDetailsViewModel instrumentDetailsViewModel, String str, String str2) {
        instrumentDetailsViewModel._bottomSheetEffect.tryEmit(new BottomSheetEffect.GenericKeyMessage(str, str2, MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), null));
        return Unit.INSTANCE;
    }

    private final SectionInstrumentDetail.Overview getOverview(DetailsInstrumentUIModel detailsInstrumentUIModel) {
        DetailedInstrumentEntity detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity();
        DetailedInstrumentEntity.Detail details = detailedInstrumentEntity != null ? detailedInstrumentEntity.getDetails() : null;
        if (details instanceof DetailedInstrumentEntity.Detail.Stock) {
            return new SectionInstrumentDetail.Overview(getStockOverviewDetails(detailsInstrumentUIModel.getDetailedInstrumentEntity()));
        }
        if (details instanceof DetailedInstrumentEntity.Detail.Etp) {
            return new SectionInstrumentDetail.Overview(getEtpOverviewDetails(detailsInstrumentUIModel.getDetailedInstrumentEntity()));
        }
        if ((details instanceof DetailedInstrumentEntity.Detail.MutualFunds) || (details instanceof DetailedInstrumentEntity.Detail.Certificate) || (details instanceof DetailedInstrumentEntity.Detail.Bond) || (details instanceof DetailedInstrumentEntity.Detail.Unknown) || details == null) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getCorporateActions(String str, Continuation<? super SectionInstrumentDetail.CorporateActionsCalendar> continuation) {
        InstrumentDetailsViewModel$getCorporateActions$1 instrumentDetailsViewModel$getCorporateActions$1;
        int i;
        PaginateEntity paginateEntity;
        List items;
        DetailsInstrumentUIModel detailsInstrumentUIModel;
        if (continuation instanceof InstrumentDetailsViewModel$getCorporateActions$1) {
            instrumentDetailsViewModel$getCorporateActions$1 = (InstrumentDetailsViewModel$getCorporateActions$1) continuation;
            if ((instrumentDetailsViewModel$getCorporateActions$1.label & Integer.MIN_VALUE) != 0) {
                instrumentDetailsViewModel$getCorporateActions$1.label -= Integer.MIN_VALUE;
                Object obj = instrumentDetailsViewModel$getCorporateActions$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentDetailsViewModel$getCorporateActions$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    InstrumentRepository instrumentRepository = this.instrumentRepository;
                    instrumentDetailsViewModel$getCorporateActions$1.L$0 = str;
                    instrumentDetailsViewModel$getCorporateActions$1.label = 1;
                    obj = getInstrumentCorporateActions(instrumentRepository, instrumentDetailsViewModel$getCorporateActions$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) instrumentDetailsViewModel$getCorporateActions$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                paginateEntity = (PaginateEntity) ((Either) obj).getOrNull();
                if (paginateEntity != null && (items = paginateEntity.getItems()) != null && (!items.isEmpty())) {
                    detailsInstrumentUIModel = this.uiInstrumentDetail;
                    if ((detailsInstrumentUIModel == null ? detailsInstrumentUIModel.getPortfolioBasedStock() : null) != null) {
                        DetailsInstrumentUIModel detailsInstrumentUIModel2 = this.uiInstrumentDetail;
                        StockDetailUIModel portfolioBasedStock = detailsInstrumentUIModel2 != null ? detailsInstrumentUIModel2.getPortfolioBasedStock() : null;
                        Intrinsics.checkNotNull(portfolioBasedStock);
                        return new SectionInstrumentDetail.CorporateActionsCalendar(str, portfolioBasedStock, paginateEntity.getItems());
                    }
                }
                return null;
            }
        }
        instrumentDetailsViewModel$getCorporateActions$1 = new InstrumentDetailsViewModel$getCorporateActions$1(this, continuation);
        Object obj2 = instrumentDetailsViewModel$getCorporateActions$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentDetailsViewModel$getCorporateActions$1.label;
        if (i != 0) {
        }
        paginateEntity = (PaginateEntity) ((Either) obj2).getOrNull();
        if (paginateEntity != null) {
            detailsInstrumentUIModel = this.uiInstrumentDetail;
            if ((detailsInstrumentUIModel == null ? detailsInstrumentUIModel.getPortfolioBasedStock() : null) != null) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getInstrumentCorporateActions(InstrumentRepository instrumentRepository, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<CorporateActionEntity>>> continuation) {
        return InstrumentRepository.getCorporateActions$default(instrumentRepository, this.args.getInstrumentId(), null, null, new SortTypeEntity(CorporateActionSortFieldEntity.ExDate, SortTypeEntity.Order.Ascending), CollectionsKt.listOf((Object[]) new CorporateActionEntity.Status[]{CorporateActionEntity.Status.Active, CorporateActionEntity.Status.Upcoming}), continuation, 6, null);
    }

    private final String titleFractional(YourInvestmentInfo yourInvestmentInfo, int i) {
        String title;
        MfS.Companion companion = MfS.INSTANCE;
        if (WhenMappings.$EnumSwitchMapping$10[yourInvestmentInfo.ordinal()] == 1) {
            title = i > 0 ? MfSSmithersKey.INSTANCE.m15525getPortfolioAssetsInstrumentYourInvestmentNOfSharedUnitJxLJQgU() : yourInvestmentInfo.getTitle();
        } else {
            title = yourInvestmentInfo.getTitle();
        }
        return companion.m12700smithersCeaDx_A(title, new MfSParam[0]);
    }

    private final List<InstrumentInsight.Sector> getSectors(List<InstrumentComponentWeightEntity> instruments) {
        InstrumentCollectionEntity.GroupCriteria.Sector sector;
        List<InstrumentComponentWeightEntity> list = instruments;
        Iterator<T> it = list.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            d += ((InstrumentComponentWeightEntity) it.next()).getWeight();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (InstrumentComponentWeightEntity instrumentComponentWeightEntity : list) {
            String code = instrumentComponentWeightEntity.getCode();
            InstrumentCollectionEntity.GroupCriteria.Sector[] values = InstrumentCollectionEntity.GroupCriteria.Sector.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    sector = null;
                    break;
                }
                sector = values[i];
                InstrumentCollectionEntity.GroupCriteria.Sector sector2 = sector;
                if (code != null && StringsKt.equals(code, sector2.getKey(), true)) {
                    break;
                }
                i++;
            }
            InstrumentCollectionEntity.GroupCriteria.Sector sector3 = sector;
            if (sector3 == null) {
                sector3 = InstrumentCollectionEntity.GroupCriteria.Sector.Other;
            }
            arrayList.add(new InstrumentInsight.Sector(sector3, instrumentComponentWeightEntity.getWeight() / d));
        }
        return arrayList;
    }

    private final List<InstrumentInsight.Geography> getGeography(List<InstrumentComponentWeightEntity> instruments) {
        List<InstrumentComponentWeightEntity> list = instruments;
        Iterator<T> it = list.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            d += ((InstrumentComponentWeightEntity) it.next()).getWeight();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (InstrumentComponentWeightEntity instrumentComponentWeightEntity : list) {
            arrayList.add(new InstrumentInsight.Geography(new Country(instrumentComponentWeightEntity.getCode(), "", null), instrumentComponentWeightEntity.getWeight() / d));
        }
        return arrayList;
    }

    private final String getInstrumentFxRate(StockDetailUIModel stockModel, DetailsInstrumentUIModel detailsInstrumentUIModel) {
        Triple triple;
        StockDetailUIModel instrumentBasedStock;
        StockDetailUIModel portfolioBasedStock;
        StockDetailUIModel portfolioBasedStock2;
        StockDetailUIModel instrumentBasedStock2;
        DetailedInstrumentEntity detailedInstrumentEntity;
        Number averageFxRate = stockModel.getAverageFxRate();
        r1 = null;
        String str = null;
        if (averageFxRate == null) {
            return null;
        }
        if (Intrinsics.areEqual(stockModel.getCurrency(), (detailsInstrumentUIModel == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null) ? null : detailedInstrumentEntity.getCurrency())) {
            String currency = (detailsInstrumentUIModel == null || (instrumentBasedStock2 = detailsInstrumentUIModel.getInstrumentBasedStock()) == null) ? null : instrumentBasedStock2.getCurrency();
            if (detailsInstrumentUIModel != null && (portfolioBasedStock2 = detailsInstrumentUIModel.getPortfolioBasedStock()) != null) {
                str = portfolioBasedStock2.getCurrency();
            }
            triple = new Triple(currency, str, averageFxRate);
        } else {
            String currency2 = (detailsInstrumentUIModel == null || (portfolioBasedStock = detailsInstrumentUIModel.getPortfolioBasedStock()) == null) ? null : portfolioBasedStock.getCurrency();
            String currency3 = (detailsInstrumentUIModel == null || (instrumentBasedStock = detailsInstrumentUIModel.getInstrumentBasedStock()) == null) ? null : instrumentBasedStock.getCurrency();
            Double valueOf = Double.valueOf(averageFxRate.doubleValue());
            Double d = valueOf.doubleValue() > 0.0d ? valueOf : null;
            triple = new Triple(currency2, currency3, Double.valueOf(1.0d / (d != null ? d.doubleValue() : 1.0d)));
        }
        return MfStringUtils.INSTANCE.formatFxRate((String) triple.component1(), (String) triple.component2(), (Number) triple.component3());
    }

    public final void sendEvent(BottomSheetAction event) {
        BottomSheetEffect.GenericKeyMessage genericKeyMessage;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, BottomSheetAction.OnDataSource.INSTANCE)) {
            SectionInstrumentDetail.DataSource dataSource = getDataSource();
            String title = dataSource != null ? dataSource.getTitle() : null;
            if (title == null) {
                title = "";
            }
            String body = dataSource != null ? dataSource.getBody() : null;
            genericKeyMessage = new BottomSheetEffect.GenericMessage(title, body != null ? body : "", MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), null);
        } else if (Intrinsics.areEqual(event, BottomSheetAction.Hide.INSTANCE)) {
            genericKeyMessage = BottomSheetEffect.Hide.INSTANCE;
        } else {
            if (!(event instanceof BottomSheetAction.OnInfoAlert)) {
                throw new NoWhenBranchMatchedException();
            }
            BottomSheetAction.OnInfoAlert onInfoAlert = (BottomSheetAction.OnInfoAlert) event;
            genericKeyMessage = new BottomSheetEffect.GenericKeyMessage(onInfoAlert.getAlert().getTitleKey(), onInfoAlert.getAlert().getDescriptionKey(), onInfoAlert.getAlert().getCtaLabelKey(), null);
        }
        this._bottomSheetEffect.tryEmit(genericKeyMessage);
    }

    public final Float limitChartPrice() {
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailedInstrumentEntity.InstrumentPrice price;
        Double previousEndOfDay;
        TimeFrame timeFrame = this.timeFrameSelected;
        if (timeFrame == TimeFrame.Preset.ONE_DAY) {
            DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
            if (detailsInstrumentUIModel == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null || (price = detailedInstrumentEntity.getPrice()) == null || (previousEndOfDay = price.getPreviousEndOfDay()) == null) {
                return null;
            }
            return Float.valueOf((float) previousEndOfDay.doubleValue());
        }
        if (timeFrame == TimeFrame.Preset.ONE_WEEK || timeFrame == TimeFrame.Preset.ONE_MONTH || timeFrame == TimeFrame.Preset.THREE_MONTHS || timeFrame == TimeFrame.Preset.SIX_MONTHS || timeFrame == TimeFrame.Preset.ONE_YEAR || timeFrame == TimeFrame.Preset.ALL || timeFrame == TimeFrame.Preset.YTD || (timeFrame instanceof TimeFrame.Custom)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final boolean dataSourceIsVisible() {
        DetailsInstrumentUIModel detailsInstrumentUIModel;
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailedInstrumentEntity detailedInstrumentEntity2;
        DetailsInstrumentUIModel detailsInstrumentUIModel2 = this.uiInstrumentDetail;
        return (((detailsInstrumentUIModel2 == null || (detailedInstrumentEntity2 = detailsInstrumentUIModel2.getDetailedInstrumentEntity()) == null) ? null : detailedInstrumentEntity2.getExchange()) == DetailedInstrumentEntity.ExchangeSource.XMTU || (detailsInstrumentUIModel = this.uiInstrumentDetail) == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null || detailedInstrumentEntity.isGSachs()) ? false : true;
    }

    private final boolean isMutualFound() {
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
        return ((detailsInstrumentUIModel == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null) ? null : detailedInstrumentEntity.getAssetType()) == AssetTypeEntity.MUTUAL_FUND;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r0v19, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$getPortfolioSpecs$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPortfolioSpecs(Continuation<? super Either<? extends MfErrorEntity, ? extends Triple<? extends PortfolioDefinition, ? extends InvestmentStrategyEntity, ? extends PortfolioTypeEntity>>> continuation) {
        DefaultRaise defaultRaise;
        int i;
        DefaultRaise defaultRaise2;
        Raise raise;
        DefaultRaise defaultRaise3;
        Raise raise2;
        PortfolioDefinition portfolioDefinition;
        InvestmentStrategyEntity investmentStrategy;
        PortfolioTypeEntity portfolioType;
        try {
            if (continuation instanceof InstrumentDetailsViewModel$getPortfolioSpecs$1) {
                InstrumentDetailsViewModel$getPortfolioSpecs$1 instrumentDetailsViewModel$getPortfolioSpecs$1 = (InstrumentDetailsViewModel$getPortfolioSpecs$1) continuation;
                if ((instrumentDetailsViewModel$getPortfolioSpecs$1.label & Integer.MIN_VALUE) != 0) {
                    instrumentDetailsViewModel$getPortfolioSpecs$1.label -= Integer.MIN_VALUE;
                    defaultRaise = instrumentDetailsViewModel$getPortfolioSpecs$1;
                    Object obj = defaultRaise.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = defaultRaise.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        DefaultRaise defaultRaise4 = new DefaultRaise(false);
                        try {
                            DefaultRaise defaultRaise5 = defaultRaise4;
                            InstrumentDetailsPageArgs instrumentDetailsPageArgs = this.args;
                            if (instrumentDetailsPageArgs instanceof InstrumentDetailsPageArgs.WithPortfolio) {
                                UserDataSource userDataSource = this.userDataSource;
                                String portfolioId = ((InstrumentDetailsPageArgs.WithPortfolio) instrumentDetailsPageArgs).getPortfolioId();
                                defaultRaise.L$0 = defaultRaise4;
                                defaultRaise.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise5);
                                defaultRaise.L$2 = defaultRaise5;
                                defaultRaise.I$0 = 0;
                                defaultRaise.I$1 = 0;
                                defaultRaise.I$2 = 0;
                                defaultRaise.I$3 = 0;
                                defaultRaise.label = 1;
                                Object portfolioDetail = userDataSource.getPortfolioDetail(portfolioId, defaultRaise);
                                if (portfolioDetail != coroutine_suspended) {
                                    defaultRaise3 = defaultRaise4;
                                    obj = portfolioDetail;
                                    raise2 = defaultRaise5;
                                    portfolioDefinition = (PortfolioDefinition) raise2.bind((Either) obj);
                                    investmentStrategy = portfolioDefinition.getInvestmentStrategy();
                                    portfolioType = portfolioDefinition.getPortfolioType();
                                    defaultRaise = defaultRaise3;
                                }
                            } else {
                                if (!(instrumentDetailsPageArgs instanceof InstrumentDetailsPageArgs.WithXoProduct)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                XOProductEntity product = ((InstrumentDetailsPageArgs.WithXoProduct) instrumentDetailsPageArgs).getProduct();
                                defaultRaise.L$0 = defaultRaise4;
                                defaultRaise.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise5);
                                defaultRaise.L$2 = defaultRaise5;
                                defaultRaise.I$0 = 0;
                                defaultRaise.I$1 = 0;
                                defaultRaise.I$2 = 0;
                                defaultRaise.I$3 = 0;
                                defaultRaise.label = 2;
                                Object findXoPortfolio = findXoPortfolio(product, defaultRaise);
                                if (findXoPortfolio != coroutine_suspended) {
                                    defaultRaise2 = defaultRaise4;
                                    obj = findXoPortfolio;
                                    raise = defaultRaise5;
                                    portfolioDefinition = (PortfolioDefinition) raise.bind((Either) obj);
                                    investmentStrategy = InvestmentStrategyEntity.XO;
                                    portfolioType = ((InstrumentDetailsPageArgs.WithXoProduct) this.args).getProduct().getPortfolioType();
                                    defaultRaise = defaultRaise2;
                                }
                            }
                            return coroutine_suspended;
                        } catch (RaiseCancellationException e) {
                            defaultRaise = defaultRaise4;
                            e = e;
                            defaultRaise.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        } catch (Throwable th) {
                            defaultRaise = defaultRaise4;
                            th = th;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    if (i == 1) {
                        int i2 = defaultRaise.I$3;
                        int i3 = defaultRaise.I$2;
                        int i4 = defaultRaise.I$1;
                        int i5 = defaultRaise.I$0;
                        raise2 = (Raise) defaultRaise.L$2;
                        DefaultRaise defaultRaise6 = (DefaultRaise) defaultRaise.L$0;
                        ResultKt.throwOnFailure(obj);
                        defaultRaise3 = defaultRaise6;
                        portfolioDefinition = (PortfolioDefinition) raise2.bind((Either) obj);
                        investmentStrategy = portfolioDefinition.getInvestmentStrategy();
                        portfolioType = portfolioDefinition.getPortfolioType();
                        defaultRaise = defaultRaise3;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i6 = defaultRaise.I$3;
                        int i7 = defaultRaise.I$2;
                        int i8 = defaultRaise.I$1;
                        int i9 = defaultRaise.I$0;
                        raise = (Raise) defaultRaise.L$2;
                        DefaultRaise defaultRaise7 = (DefaultRaise) defaultRaise.L$0;
                        ResultKt.throwOnFailure(obj);
                        defaultRaise2 = defaultRaise7;
                        portfolioDefinition = (PortfolioDefinition) raise.bind((Either) obj);
                        investmentStrategy = InvestmentStrategyEntity.XO;
                        portfolioType = ((InstrumentDetailsPageArgs.WithXoProduct) this.args).getProduct().getPortfolioType();
                        defaultRaise = defaultRaise2;
                    }
                    Triple triple = new Triple(portfolioDefinition, investmentStrategy, portfolioType);
                    defaultRaise.complete();
                    return new Either.Right(triple);
                }
            }
            if (i != 0) {
            }
            Triple triple2 = new Triple(portfolioDefinition, investmentStrategy, portfolioType);
            defaultRaise.complete();
            return new Either.Right(triple2);
        } catch (RaiseCancellationException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
        }
        defaultRaise = new InstrumentDetailsViewModel$getPortfolioSpecs$1(this, continuation);
        Object obj2 = defaultRaise.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = defaultRaise.label;
    }

    public final void setTimeFrame(TimeFrame timeFrame) {
        Intrinsics.checkNotNullParameter(timeFrame, "timeFrame");
        this.timeFrameSelected = timeFrame;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InstrumentDetailsViewModel$setTimeFrame$1(this, null), 3, null);
    }

    public final void onInsightSelectionChange(InstrumentInsightType type) {
        InstrumentInsightType instrumentInsightType;
        SectionInstrumentDetail.InstrumentContent instrumentContent;
        InstrumentDetailState.InstrumentContentState copy$default;
        DetailsInstrumentUIModel detailsInstrumentUIModel;
        DetailedInstrumentEntity detailedInstrumentEntity;
        List sectors;
        Intrinsics.checkNotNullParameter(type, "type");
        MutableStateFlow<InstrumentDetailState> mutableStateFlow = this._instrumentDetailSections;
        while (true) {
            InstrumentDetailState value = mutableStateFlow.getValue();
            InstrumentDetailState.InstrumentContentState instrumentContentState = value;
            if (instrumentContentState instanceof InstrumentDetailState.InstrumentContentState) {
                this.insightSelected = type;
                InstrumentDetailState.InstrumentContentState instrumentContentState2 = (InstrumentDetailState.InstrumentContentState) instrumentContentState;
                Iterator<SectionInstrumentDetail> it = instrumentContentState2.getItems().iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    } else if (it.next() instanceof SectionInstrumentDetail.InstrumentContent) {
                        break;
                    } else {
                        i++;
                    }
                }
                List list = null;
                if (i != -1) {
                    SectionInstrumentDetail sectionInstrumentDetail = instrumentContentState2.getItems().get(RangesKt.coerceIn(i, 0, instrumentContentState2.getItems().size() - 1));
                    if (sectionInstrumentDetail instanceof SectionInstrumentDetail.InstrumentContent) {
                        instrumentContent = (SectionInstrumentDetail.InstrumentContent) sectionInstrumentDetail;
                        if (instrumentContent != null || (detailsInstrumentUIModel = this.uiInstrumentDetail) == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null) {
                            instrumentInsightType = type;
                        } else {
                            list = CollectionsKt.toMutableList((Collection) instrumentContentState2.getItems());
                            int i2 = WhenMappings.$EnumSwitchMapping$4[type.ordinal()];
                            if (i2 == 1) {
                                sectors = getSectors(detailedInstrumentEntity.getSectors());
                            } else {
                                if (i2 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                sectors = getGeography(detailedInstrumentEntity.getGeographicArea());
                            }
                            InstrumentInsightType instrumentInsightType2 = type;
                            instrumentInsightType = instrumentInsightType2;
                            list.set(i, SectionInstrumentDetail.InstrumentContent.copy$default(instrumentContent, instrumentInsightType2, null, sectors, 2, null));
                        }
                        if (list != null && (copy$default = InstrumentDetailState.InstrumentContentState.copy$default(instrumentContentState2, null, list, false, 5, null)) != null) {
                            instrumentContentState2 = copy$default;
                        }
                        instrumentContentState = instrumentContentState2;
                    }
                }
                instrumentContent = null;
                if (instrumentContent != null) {
                }
                instrumentInsightType = type;
                if (list != null) {
                    instrumentContentState2 = copy$default;
                }
                instrumentContentState = instrumentContentState2;
            } else {
                instrumentInsightType = type;
                if (!Intrinsics.areEqual(instrumentContentState, InstrumentDetailState.Loading.INSTANCE) && !Intrinsics.areEqual(instrumentContentState, InstrumentDetailState.Error.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (mutableStateFlow.compareAndSet(value, instrumentContentState)) {
                return;
            } else {
                type = instrumentInsightType;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getHistoryMarketPrice(Continuation<? super HistoriesUIModel> continuation) {
        InstrumentDetailsViewModel$getHistoryMarketPrice$1 instrumentDetailsViewModel$getHistoryMarketPrice$1;
        int i;
        InstrumentDetailsViewModel instrumentDetailsViewModel;
        UIMarketStatus marketStatus;
        UIMarketStatus marketStatus2;
        HistoriesUIModel historiesUIModel;
        if (continuation instanceof InstrumentDetailsViewModel$getHistoryMarketPrice$1) {
            instrumentDetailsViewModel$getHistoryMarketPrice$1 = (InstrumentDetailsViewModel$getHistoryMarketPrice$1) continuation;
            if ((instrumentDetailsViewModel$getHistoryMarketPrice$1.label & Integer.MIN_VALUE) != 0) {
                instrumentDetailsViewModel$getHistoryMarketPrice$1.label -= Integer.MIN_VALUE;
                InstrumentDetailsViewModel$getHistoryMarketPrice$1 instrumentDetailsViewModel$getHistoryMarketPrice$12 = instrumentDetailsViewModel$getHistoryMarketPrice$1;
                Object obj = instrumentDetailsViewModel$getHistoryMarketPrice$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentDetailsViewModel$getHistoryMarketPrice$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
                    if (detailsInstrumentUIModel != null && (marketStatus = detailsInstrumentUIModel.getMarketStatus()) != null) {
                        String instrumentId = this.args.getInstrumentId();
                        Long dateTimeFrom = TimeFrameExtKt.dateTimeFrom(this.timeFrameSelected, marketStatus);
                        Long boxLong = Boxing.boxLong(Calendar.getInstance().getTime().getTime());
                        String marketPriceFrequency = TimeFrameExtKt.toMarketPriceFrequency(this.timeFrameSelected);
                        TimeFrame timeFrame = this.timeFrameSelected;
                        MfTimeUtil mfTimeUtil = MfTimeUtil.INSTANCE;
                        DetailsInstrumentUIModel detailsInstrumentUIModel2 = this.uiInstrumentDetail;
                        Date dateWithServerTimeStamp = mfTimeUtil.getDateWithServerTimeStamp((detailsInstrumentUIModel2 == null || (marketStatus2 = detailsInstrumentUIModel2.getMarketStatus()) == null) ? null : marketStatus2.getMarketCloseTime());
                        instrumentDetailsViewModel$getHistoryMarketPrice$12.L$0 = SpillingKt.nullOutSpilledVariable(marketStatus);
                        instrumentDetailsViewModel$getHistoryMarketPrice$12.I$0 = 0;
                        instrumentDetailsViewModel$getHistoryMarketPrice$12.label = 1;
                        instrumentDetailsViewModel = this;
                        obj = instrumentDetailsViewModel.getHistoryMarketPrice(instrumentId, dateTimeFrom, boxLong, marketPriceFrequency, timeFrame, dateWithServerTimeStamp, instrumentDetailsViewModel$getHistoryMarketPrice$12);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        instrumentDetailsViewModel = this;
                        Log.e(TAG, "Instrument not found");
                        return new HistoriesUIModel.Histories(HistoriesUIModel.Histories.PriceUnit.Percentage.INSTANCE, CollectionsKt.emptyList());
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = instrumentDetailsViewModel$getHistoryMarketPrice$12.I$0;
                    ResultKt.throwOnFailure(obj);
                    instrumentDetailsViewModel = this;
                }
                historiesUIModel = (HistoriesUIModel) obj;
                if (historiesUIModel != null) {
                    return historiesUIModel;
                }
                Log.e(TAG, "Instrument not found");
                return new HistoriesUIModel.Histories(HistoriesUIModel.Histories.PriceUnit.Percentage.INSTANCE, CollectionsKt.emptyList());
            }
        }
        instrumentDetailsViewModel$getHistoryMarketPrice$1 = new InstrumentDetailsViewModel$getHistoryMarketPrice$1(this, continuation);
        InstrumentDetailsViewModel$getHistoryMarketPrice$1 instrumentDetailsViewModel$getHistoryMarketPrice$122 = instrumentDetailsViewModel$getHistoryMarketPrice$1;
        Object obj2 = instrumentDetailsViewModel$getHistoryMarketPrice$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentDetailsViewModel$getHistoryMarketPrice$122.label;
        if (i != 0) {
        }
        historiesUIModel = (HistoriesUIModel) obj2;
        if (historiesUIModel != null) {
        }
        Log.e(TAG, "Instrument not found");
        return new HistoriesUIModel.Histories(HistoriesUIModel.Histories.PriceUnit.Percentage.INSTANCE, CollectionsKt.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getHistoryMarketPrice(String str, Long l, Long l2, String str2, TimeFrame timeFrame, Date date, Continuation<? super HistoriesUIModel> continuation) {
        InstrumentDetailsViewModel$getHistoryMarketPrice$4 instrumentDetailsViewModel$getHistoryMarketPrice$4;
        int i;
        TimeFrame timeFrame2;
        Date date2;
        Either either;
        HistoriesUIModel.Histories.PriceUnit.CurrencyValue currencyValue;
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailedInstrumentEntity detailedInstrumentEntity2;
        AssetTypeEntity assetType;
        if (continuation instanceof InstrumentDetailsViewModel$getHistoryMarketPrice$4) {
            instrumentDetailsViewModel$getHistoryMarketPrice$4 = (InstrumentDetailsViewModel$getHistoryMarketPrice$4) continuation;
            if ((instrumentDetailsViewModel$getHistoryMarketPrice$4.label & Integer.MIN_VALUE) != 0) {
                instrumentDetailsViewModel$getHistoryMarketPrice$4.label -= Integer.MIN_VALUE;
                InstrumentDetailsViewModel$getHistoryMarketPrice$4 instrumentDetailsViewModel$getHistoryMarketPrice$42 = instrumentDetailsViewModel$getHistoryMarketPrice$4;
                Object obj = instrumentDetailsViewModel$getHistoryMarketPrice$42.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentDetailsViewModel$getHistoryMarketPrice$42.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    InstrumentRepository instrumentRepository = this.instrumentRepository;
                    instrumentDetailsViewModel$getHistoryMarketPrice$42.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    instrumentDetailsViewModel$getHistoryMarketPrice$42.L$1 = SpillingKt.nullOutSpilledVariable(l);
                    instrumentDetailsViewModel$getHistoryMarketPrice$42.L$2 = SpillingKt.nullOutSpilledVariable(l2);
                    instrumentDetailsViewModel$getHistoryMarketPrice$42.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                    instrumentDetailsViewModel$getHistoryMarketPrice$42.L$4 = timeFrame;
                    instrumentDetailsViewModel$getHistoryMarketPrice$42.L$5 = date;
                    instrumentDetailsViewModel$getHistoryMarketPrice$42.label = 1;
                    Object seriesOfHistoryMarketPrice$default = InstrumentRepository.getSeriesOfHistoryMarketPrice$default(instrumentRepository, str, l, l2, str2, null, instrumentDetailsViewModel$getHistoryMarketPrice$42, 16, null);
                    if (seriesOfHistoryMarketPrice$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    timeFrame2 = timeFrame;
                    obj = seriesOfHistoryMarketPrice$default;
                    date2 = date;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    date2 = (Date) instrumentDetailsViewModel$getHistoryMarketPrice$42.L$5;
                    timeFrame2 = (TimeFrame) instrumentDetailsViewModel$getHistoryMarketPrice$42.L$4;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    List<HistoryMarketPriceEntity> list = (List) ((Either.Right) either).getValue();
                    DetailsInstrumentUIModel detailsInstrumentUIModel = this.uiInstrumentDetail;
                    if (timeFrame2 == TimeFrame.Preset.ONE_DAY && date2 != null) {
                        list = dataEnricher(list, date2);
                    }
                    if (detailsInstrumentUIModel != null && (detailedInstrumentEntity2 = detailsInstrumentUIModel.getDetailedInstrumentEntity()) != null && (assetType = detailedInstrumentEntity2.getAssetType()) != null && assetType == AssetTypeEntity.BOND) {
                        currencyValue = HistoriesUIModel.Histories.PriceUnit.Percentage.INSTANCE;
                    } else {
                        currencyValue = new HistoriesUIModel.Histories.PriceUnit.CurrencyValue((detailsInstrumentUIModel == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null) ? null : detailedInstrumentEntity.getCurrency());
                    }
                    return new HistoriesUIModel.Histories(currencyValue, list);
                }
                if (either instanceof Either.Left) {
                    return new HistoriesUIModel.Failure((MfErrorEntity) ((Either.Left) either).getValue());
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        instrumentDetailsViewModel$getHistoryMarketPrice$4 = new InstrumentDetailsViewModel$getHistoryMarketPrice$4(this, continuation);
        InstrumentDetailsViewModel$getHistoryMarketPrice$4 instrumentDetailsViewModel$getHistoryMarketPrice$422 = instrumentDetailsViewModel$getHistoryMarketPrice$4;
        Object obj2 = instrumentDetailsViewModel$getHistoryMarketPrice$422.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentDetailsViewModel$getHistoryMarketPrice$422.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [java.time.ZonedDateTime] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.time.LocalDateTime] */
    private final List<HistoryMarketPriceEntity> dataEnricher(List<HistoryMarketPriceEntity> data, Date closeMarketDate) {
        if (data.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<HistoryMarketPriceEntity> mutableList = CollectionsKt.toMutableList((Collection) data);
        ZoneId systemDefault = ZoneId.systemDefault();
        Long date = ((HistoryMarketPriceEntity) CollectionsKt.last((List) data)).getDate();
        Intrinsics.checkNotNull(date);
        ?? localDateTime = Instant.ofEpochMilli(date.longValue()).atZone(systemDefault).toLocalDateTime();
        Iterator<Integer> it = new IntRange(1, ((int) ChronoUnit.MINUTES.between((Temporal) localDateTime, closeMarketDate.toInstant().atZone(systemDefault).toLocalDateTime())) / 10).iterator();
        while (it.hasNext()) {
            Long valueOf = Long.valueOf(localDateTime.plusMinutes(((IntIterator) it).nextInt() * 10).atZone(systemDefault).toInstant().toEpochMilli());
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            mutableList.add(new HistoryMarketPriceEntity(valueOf, ZERO, true));
        }
        return mutableList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0082, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object findXoPortfolio(XOProductEntity xOProductEntity, Continuation<? super Either<? extends MfErrorEntity, ? extends PortfolioDefinition>> continuation) {
        InstrumentDetailsViewModel$findXoPortfolio$1 instrumentDetailsViewModel$findXoPortfolio$1;
        int i;
        AccountEntity.PortfolioPreview portfolioPreview;
        if (continuation instanceof InstrumentDetailsViewModel$findXoPortfolio$1) {
            instrumentDetailsViewModel$findXoPortfolio$1 = (InstrumentDetailsViewModel$findXoPortfolio$1) continuation;
            if ((instrumentDetailsViewModel$findXoPortfolio$1.label & Integer.MIN_VALUE) != 0) {
                instrumentDetailsViewModel$findXoPortfolio$1.label -= Integer.MIN_VALUE;
                Object obj = instrumentDetailsViewModel$findXoPortfolio$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentDetailsViewModel$findXoPortfolio$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    FindXOProductPortfolioUseCase findXOProductPortfolioUseCase = this.findXOProductPortfolioUseCase;
                    instrumentDetailsViewModel$findXoPortfolio$1.L$0 = SpillingKt.nullOutSpilledVariable(xOProductEntity);
                    instrumentDetailsViewModel$findXoPortfolio$1.label = 1;
                    obj = findXOProductPortfolioUseCase.execute2(xOProductEntity, (Continuation<? super Either<? extends MfErrorEntity, AccountEntity.PortfolioPreview>>) instrumentDetailsViewModel$findXoPortfolio$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = instrumentDetailsViewModel$findXoPortfolio$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        Either either = (Either) obj;
                        if (either != null) {
                            return either;
                        }
                        return new Either.Right(null);
                    }
                    xOProductEntity = (XOProductEntity) instrumentDetailsViewModel$findXoPortfolio$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                portfolioPreview = (AccountEntity.PortfolioPreview) ((Either) obj).getOrNull();
                if (portfolioPreview != null) {
                    UserDataSource userDataSource = this.userDataSource;
                    String id = portfolioPreview.getId();
                    instrumentDetailsViewModel$findXoPortfolio$1.L$0 = SpillingKt.nullOutSpilledVariable(xOProductEntity);
                    instrumentDetailsViewModel$findXoPortfolio$1.L$1 = SpillingKt.nullOutSpilledVariable(portfolioPreview);
                    instrumentDetailsViewModel$findXoPortfolio$1.I$0 = 0;
                    instrumentDetailsViewModel$findXoPortfolio$1.label = 2;
                    obj = userDataSource.getPortfolioDetail(id, instrumentDetailsViewModel$findXoPortfolio$1);
                }
                return new Either.Right(null);
            }
        }
        instrumentDetailsViewModel$findXoPortfolio$1 = new InstrumentDetailsViewModel$findXoPortfolio$1(this, continuation);
        Object obj2 = instrumentDetailsViewModel$findXoPortfolio$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentDetailsViewModel$findXoPortfolio$1.label;
        if (i != 0) {
        }
        portfolioPreview = (AccountEntity.PortfolioPreview) ((Either) obj2).getOrNull();
        if (portfolioPreview != null) {
        }
        return new Either.Right(null);
    }

    private final String title(InstrumentComponentWeightEntity instrumentComponentWeightEntity, String str) {
        return MfS.INSTANCE.smithers(str + FileUtils.HIDDEN_PREFIX + instrumentComponentWeightEntity.getCode(), new MfSParam[0]);
    }

    private final String toTitle(DetailedInstrumentEntity.MutualFundIncomePreference mutualFundIncomePreference) {
        String m15221getPortfolioAssetsInstrumentIncomePreferenceAccumulationJxLJQgU;
        MfS.Companion companion = MfS.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$14[mutualFundIncomePreference.ordinal()];
        if (i == 1) {
            m15221getPortfolioAssetsInstrumentIncomePreferenceAccumulationJxLJQgU = MfSSmithersKey.INSTANCE.m15221getPortfolioAssetsInstrumentIncomePreferenceAccumulationJxLJQgU();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m15221getPortfolioAssetsInstrumentIncomePreferenceAccumulationJxLJQgU = MfSSmithersKey.INSTANCE.m15222getPortfolioAssetsInstrumentIncomePreferenceIncomeJxLJQgU();
        }
        return companion.m12700smithersCeaDx_A(m15221getPortfolioAssetsInstrumentIncomePreferenceAccumulationJxLJQgU, new MfSParam[0]);
    }

    private final String toTitle(DetailedInstrumentEntity.MutualFundType mutualFundType) {
        String m15249getPortfolioAssetsInstrumentProductTypeOeicJxLJQgU;
        MfS.Companion companion = MfS.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$15[mutualFundType.ordinal()];
        if (i == 1) {
            m15249getPortfolioAssetsInstrumentProductTypeOeicJxLJQgU = MfSSmithersKey.INSTANCE.m15249getPortfolioAssetsInstrumentProductTypeOeicJxLJQgU();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m15249getPortfolioAssetsInstrumentProductTypeOeicJxLJQgU = MfSSmithersKey.INSTANCE.m15250getPortfolioAssetsInstrumentProductTypeUnitTrustJxLJQgU();
        }
        return companion.m12700smithersCeaDx_A(m15249getPortfolioAssetsInstrumentProductTypeOeicJxLJQgU, new MfSParam[0]);
    }
}
