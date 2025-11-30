package com.moneyfarm.sections.instrument.trading.activity;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavOptionsBuilder;
import arrow.core.Either;
import arrow.core.EitherKt;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.adjust.sdk.Constants;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.fees.PromoFreeCashbackMapper;
import com.moneyfarm.core.interactors.fees.PromoFreeFeesUseCase;
import com.moneyfarm.core.interactors.trading.RequestInstrumentTaxDocumentParams;
import com.moneyfarm.core.interactors.trading.RequireW8BenSubmissionUseCase;
import com.moneyfarm.core.interactors.trading.TradingInstrumentBaseConfigUseCase;
import com.moneyfarm.domain.DoubleExtensions;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.TradingFeesEntity;
import com.moneyfarm.domain.entities.trading.EstimateFeesEntity;
import com.moneyfarm.domain.entities.trading.EstimateFeesRequestEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTaxEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTaxesRequestEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.domain.entities.trading.MarketFeeEntity;
import com.moneyfarm.domain.entities.trading.MarketFeesEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderCadenceEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderRequestEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderRequestEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import com.moneyfarm.domain.entities.trading.TradingTimeInForce;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.interactor.recurringOrder.AssetTypeRecurringPlanSupportUseCase;
import com.moneyfarm.domain.interactor.trading.CalculateEstimatedQuantityUseCase;
import com.moneyfarm.domain.interactor.trading.ComputeVolatilityReserveUseCase;
import com.moneyfarm.domain.interactor.trading.GetInstrumentFeesUseCase;
import com.moneyfarm.domain.interactor.trading.RecurringOrderFirstExecutionDateUseCase;
import com.moneyfarm.domain.interactor.trading.RequestVolatilityReserve;
import com.moneyfarm.domain.interactor.trading.ShouldShowEtnAlertUseCase;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.navigation.AbsNavigationFlowViewModel;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.instrument.composable.OrderItemUIModel;
import com.moneyfarm.sections.instrument.model.OrderItemStyle;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.order.model.OrderMapperKt;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import com.moneyfarm.sections.instrument.trading.RecurringOrderResultUIModelMapper;
import com.moneyfarm.sections.instrument.trading.TradingRouting;
import com.moneyfarm.sections.instrument.trading.TradingValidationErrorUseCase;
import com.moneyfarm.sections.instrument.trading.common.TradingBreakdownItemUIModel;
import com.moneyfarm.sections.instrument.trading.common.TradingBreakdownItemUIModelCommonMappers;
import com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel;
import com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentHeaderViewMode;
import com.moneyfarm.sections.instrument.trading.model.EtpAlert;
import com.moneyfarm.sections.instrument.trading.model.InstrumentAlertErrorTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingInputTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingResultUI;
import com.moneyfarm.sections.instrument.trading.model.MarketAlertModel;
import com.moneyfarm.sections.instrument.trading.model.MarketStatus;
import com.moneyfarm.sections.instrument.trading.model.OrderExpiryConfigModel;
import com.moneyfarm.sections.instrument.trading.model.RecurringOrderResultUIModel;
import com.moneyfarm.sections.instrument.trading.model.RejectionType;
import com.moneyfarm.sections.instrument.trading.model.StockDetailResultUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.sections.instrument.trading.model.TradingReviewUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import com.moneyfarm.sections.instrument.trading.model.VolatilityReserveUIModel;
import com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesUIModelMapper;
import com.moneyfarm.utils.InstantExtKt;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import defpackage.isNotAttached;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(d1 = {"\u0000î\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u0085\u00022\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0085\u0002B¥\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010#\u001a\u00020$\u0012\u0006\u0010%\u001a\u00020&\u0012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020(¢\u0006\u0004\b)\u0010*J\u0010\u0010¥\u0001\u001a\u00030\u0086\u00012\u0006\u0010+\u001a\u00020mJ\u0011\u0010¦\u0001\u001a\u00030\u0086\u00012\u0007\u0010§\u0001\u001a\u000208J\u0011\u0010¨\u0001\u001a\u00030\u0086\u00012\u0007\u0010©\u0001\u001a\u000208J\b\u0010ª\u0001\u001a\u00030\u0086\u0001J\u0011\u0010«\u0001\u001a\u00030\u0086\u00012\u0007\u0010¬\u0001\u001a\u000208J\u0012\u0010\u00ad\u0001\u001a\u00030\u0086\u00012\b\u0010®\u0001\u001a\u00030¯\u0001J\t\u0010°\u0001\u001a\u000208H\u0002J\t\u0010±\u0001\u001a\u000200H\u0002J\t\u0010²\u0001\u001a\u000208H\u0002J\t\u0010¶\u0001\u001a\u000208H\u0002J\u0007\u0010·\u0001\u001a\u000200J\u0007\u0010¸\u0001\u001a\u000200J\u001c\u0010¹\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0005\u0012\u00030»\u00010º\u0001j\u0003`¼\u00010XH\u0002J\u0012\u0010½\u0001\u001a\u000b ¾\u0001*\u0004\u0018\u00010808H\u0002J\u0012\u0010¿\u0001\u001a\u000b ¾\u0001*\u0004\u0018\u00010808H\u0002J\u0010\u0010b\u001a\u00030\u0086\u00012\u0007\u0010À\u0001\u001a\u00020]J\b\u0010Á\u0001\u001a\u00030Â\u0001J\u0011\u0010Ã\u0001\u001a\u00030\u0086\u0001H\u0082@¢\u0006\u0003\u0010Ä\u0001J\u0012\u0010Å\u0001\u001a\u00030Æ\u00012\b\u0010Ç\u0001\u001a\u00030È\u0001J\u000b\u0010É\u0001\u001a\u0004\u0018\u000108H\u0002J\u001b\u0010Ê\u0001\u001a\u00030Ë\u0001*\u000f\u0012\u0005\u0012\u00030»\u00010º\u0001j\u0003`¼\u0001H\u0002J\u001d\u0010Ì\u0001\u001a\u00030Í\u0001\"\u0005\b\u0000\u0010Î\u0001*\n\u0012\u0005\u0012\u0003HÎ\u00010Ï\u0001H\u0002J\u0010\u0010Ð\u0001\u001a\u00030\u0086\u00012\u0006\u0010+\u001a\u00020@J\b\u0010Ñ\u0001\u001a\u00030\u0086\u0001J\u001b\u0010Ò\u0001\u001a\u00030\u0086\u00012\b\u0010Ó\u0001\u001a\u00030Ô\u0001H\u0082@¢\u0006\u0003\u0010Õ\u0001J%\u0010Ö\u0001\u001a\u00030\u0086\u00012\b\u0010Ó\u0001\u001a\u00030Ô\u00012\b\u0010×\u0001\u001a\u00030\u009c\u0001H\u0082@¢\u0006\u0003\u0010Ø\u0001J9\u0010Ù\u0001\u001a\u000f\u0012\u0004\u0012\u00020\\\u0012\u0005\u0012\u00030Ú\u00010[2\b\u0010Ó\u0001\u001a\u00030Ô\u00012\u0006\u0010Z\u001a\u00020]2\b\u0010×\u0001\u001a\u00030\u009c\u0001H\u0082@¢\u0006\u0003\u0010Û\u0001J\u0013\u0010Ü\u0001\u001a\u00030\u0086\u00012\u0007\u0010Ý\u0001\u001a\u00020\\H\u0002J\u0016\u0010Þ\u0001\u001a\u00030\u0086\u00012\f\b\u0002\u0010ß\u0001\u001a\u0005\u0018\u00010à\u0001J \u0010á\u0001\u001a\u00030â\u00012\b\u0010ã\u0001\u001a\u00030ä\u00012\n\u0010å\u0001\u001a\u0005\u0018\u00010æ\u0001H\u0002J\u0012\u0010ç\u0001\u001a\u00030â\u00012\b\u0010ã\u0001\u001a\u00030ä\u0001J\u0015\u0010è\u0001\u001a\u0004\u0018\u0001002\b\u0010é\u0001\u001a\u00030ä\u0001H\u0002J\u0014\u0010ê\u0001\u001a\u00030â\u00012\b\u0010ã\u0001\u001a\u00030ä\u0001H\u0002J\u0014\u0010ë\u0001\u001a\u00030ì\u00012\b\u0010í\u0001\u001a\u00030Ô\u0001H\u0002J\u0014\u0010î\u0001\u001a\u00030ï\u00012\b\u0010í\u0001\u001a\u00030Ô\u0001H\u0002J\u0014\u0010ð\u0001\u001a\u00030ñ\u00012\b\u0010í\u0001\u001a\u00030Ô\u0001H\u0002J\n\u0010ò\u0001\u001a\u00030\u0086\u0001H\u0002J#\u0010ó\u0001\u001a\u00030\u0086\u00012\u0006\u0010O\u001a\u0002002\b\u0010ô\u0001\u001a\u00030\u009c\u0001H\u0082@¢\u0006\u0003\u0010õ\u0001J\n\u0010ö\u0001\u001a\u00030\u0086\u0001H\u0002J\u0010\u0010÷\u0001\u001a\u0004\u0018\u000100*\u00030ø\u0001H\u0002J\u0018\u0010ù\u0001\u001a\u000200*\u00030ø\u00012\b\u0010ã\u0001\u001a\u00030ä\u0001H\u0002J\u0014\u0010ú\u0001\u001a\u00030\u0086\u00012\b\u0010ã\u0001\u001a\u00030ä\u0001H\u0007J\t\u0010û\u0001\u001a\u00020]H\u0002J\t\u0010ü\u0001\u001a\u000200H\u0002J'\u0010ý\u0001\u001a\u0004\u0018\u0001082\n\u0010þ\u0001\u001a\u0005\u0018\u00010\u0097\u00012\u0007\u0010ÿ\u0001\u001a\u00020fH\u0082@¢\u0006\u0003\u0010\u0080\u0002J\u000e\u0010\u0081\u0002\u001a\u00030\u0086\u0001*\u00020&H\u0002J\n\u0010\u0082\u0002\u001a\u0005\u0018\u00010\u0083\u0002J\t\u0010\u0084\u0002\u001a\u0004\u0018\u000100R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010+\u001a\u00020,¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010/\u001a\u000200¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u00103\u001a\u000200¢\u0006\b\n\u0000\u001a\u0004\b4\u00102R\u0011\u00105\u001a\u000200¢\u0006\b\n\u0000\u001a\u0004\b6\u00102R\u0011\u00107\u001a\u000208¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010;\u001a\u000208¢\u0006\b\n\u0000\u001a\u0004\b<\u0010:R\u0013\u0010=\u001a\u0004\u0018\u000108¢\u0006\b\n\u0000\u001a\u0004\b>\u0010:R\u0013\u0010?\u001a\u0004\u0018\u00010@¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u000e\u0010C\u001a\u000200X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010D\u001a\b\u0012\u0004\u0012\u00020F0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020F0H8F¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0011\u0010K\u001a\u00020L8F¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0011\u0010O\u001a\u0002008F¢\u0006\u0006\u001a\u0004\bP\u00102R\u0016\u0010Q\u001a\u0004\u0018\u00010R8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0010\u0010U\u001a\u0004\u0018\u00010VX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010W\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u00010XX\u0082\u000e¢\u0006\u0002\n\u0000R4\u0010Z\u001a\u0012\u0012\u0004\u0012\u00020\\\u0012\u0006\u0012\u0004\u0018\u00010]\u0018\u00010[8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0010\u0010d\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010e\u001a\b\u0012\u0004\u0012\u00020f0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020f0H8F¢\u0006\u0006\u001a\u0004\bh\u0010JR\u0014\u0010i\u001a\b\u0012\u0004\u0012\u0002080EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010j\u001a\b\u0012\u0004\u0012\u0002080H8F¢\u0006\u0006\u001a\u0004\bk\u0010JR\u0014\u0010l\u001a\b\u0012\u0004\u0012\u00020m0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020m0H8F¢\u0006\u0006\u001a\u0004\bo\u0010JR\u0014\u0010p\u001a\b\u0012\u0004\u0012\u0002080EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010q\u001a\b\u0012\u0004\u0012\u0002080H¢\u0006\b\n\u0000\u001a\u0004\br\u0010JR\u0014\u0010s\u001a\b\u0012\u0004\u0012\u0002080EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010t\u001a\b\u0012\u0004\u0012\u0002080H¢\u0006\b\n\u0000\u001a\u0004\bu\u0010JR\u0014\u0010v\u001a\b\u0012\u0004\u0012\u00020@0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020@0H8F¢\u0006\u0006\u001a\u0004\bx\u0010JR\u0016\u0010y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010z0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010{\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020}\u0018\u00010|0HX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010~\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u007f\u0018\u00010|0H¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010JR:\u0010\u0081\u0001\u001a-\u0012(\u0012&\u0012\u0004\u0012\u00020\u0002\u0012\u001b\u0012\u0019\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0005\u0012\u00030\u0086\u0001\u0018\u00010\u0084\u0001¢\u0006\u0003\b\u0087\u00010\u0083\u00010\u0082\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R?\u0010\u0088\u0001\u001a-\u0012(\u0012&\u0012\u0004\u0012\u00020\u0002\u0012\u001b\u0012\u0019\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0005\u0012\u00030\u0086\u0001\u0018\u00010\u0084\u0001¢\u0006\u0003\b\u0087\u00010\u0083\u00010\u0089\u00018F¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0017\u0010\u008c\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u008d\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u008f\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u0090\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R%\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u0002080\u0090\u00018BX\u0082\u0004¢\u0006\u000f\u0012\u0005\b\u0094\u0001\u0010_\u001a\u0006\b\u0095\u0001\u0010\u0092\u0001R#\u0010\u0096\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00010H¢\u0006\u0010\n\u0000\u0012\u0005\b\u0098\u0001\u0010_\u001a\u0005\b\u0099\u0001\u0010JR*\u0010\u009a\u0001\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0005\u0012\u00030\u009b\u0001\u0012\u0005\u0012\u00030\u009c\u0001\u0018\u00010\u0083\u00010H¢\u0006\t\n\u0000\u001a\u0005\b\u009d\u0001\u0010JR\u001c\u0010\u009e\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009f\u00010H¢\u0006\t\n\u0000\u001a\u0005\b \u0001\u0010JR\u001c\u0010¡\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008e\u00010H¢\u0006\t\n\u0000\u001a\u0005\b¢\u0001\u0010JR\u001a\u0010£\u0001\u001a\t\u0012\u0005\u0012\u00030\u009c\u00010H¢\u0006\t\n\u0000\u001a\u0005\b¤\u0001\u0010JR\u001c\u0010³\u0001\u001a\u000208*\u00030\u0097\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001¨\u0006\u0086\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/activity/InstrumentTradingViewModel;", "Lcom/moneyfarm/navigation/AbsNavigationFlowViewModel;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "arguments", "Landroid/os/Bundle;", "tradingInstrumentBaseConfigUseCase", "Lcom/moneyfarm/core/interactors/trading/TradingInstrumentBaseConfigUseCase;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "tradingRulesUIModelMapper", "Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesUIModelMapper;", "recurringOrderResultUIModelMapper", "Lcom/moneyfarm/sections/instrument/trading/RecurringOrderResultUIModelMapper;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "tradingValidationErrorUseCase", "Lcom/moneyfarm/sections/instrument/trading/TradingValidationErrorUseCase;", "calculateEstimatedQuantityUseCase", "Lcom/moneyfarm/domain/interactor/trading/CalculateEstimatedQuantityUseCase;", "recurringOrderFirstExecutionDateUseCase", "Lcom/moneyfarm/domain/interactor/trading/RecurringOrderFirstExecutionDateUseCase;", "assetTypeRecurringPlanSupportUseCase", "Lcom/moneyfarm/domain/interactor/recurringOrder/AssetTypeRecurringPlanSupportUseCase;", "promoFreeFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;", "promoFreeCashbackMapper", "Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;", "getInstrumentFeesUseCase", "Lcom/moneyfarm/domain/interactor/trading/GetInstrumentFeesUseCase;", "computeVolatilityReserveUseCase", "Lcom/moneyfarm/domain/interactor/trading/ComputeVolatilityReserveUseCase;", "requireW8BenSubmissionUseCase", "Lcom/moneyfarm/core/interactors/trading/RequireW8BenSubmissionUseCase;", "shouldShowEtnAlertUseCase", "Lcom/moneyfarm/domain/interactor/trading/ShouldShowEtnAlertUseCase;", "tradingRulesRepository", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/core/interactors/trading/TradingInstrumentBaseConfigUseCase;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesUIModelMapper;Lcom/moneyfarm/sections/instrument/trading/RecurringOrderResultUIModelMapper;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/sections/instrument/trading/TradingValidationErrorUseCase;Lcom/moneyfarm/domain/interactor/trading/CalculateEstimatedQuantityUseCase;Lcom/moneyfarm/domain/interactor/trading/RecurringOrderFirstExecutionDateUseCase;Lcom/moneyfarm/domain/interactor/recurringOrder/AssetTypeRecurringPlanSupportUseCase;Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;Lcom/moneyfarm/domain/interactor/trading/GetInstrumentFeesUseCase;Lcom/moneyfarm/domain/interactor/trading/ComputeVolatilityReserveUseCase;Lcom/moneyfarm/core/interactors/trading/RequireW8BenSubmissionUseCase;Lcom/moneyfarm/domain/interactor/trading/ShouldShowEtnAlertUseCase;Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository;Lcom/moneyfarm/navigation/routing/NavigationFlow;)V", "type", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "getType", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", InstrumentTradingActivity.PARAM_PORTFOLIO_PRODUCT_ID, "", "getPortfolioProductId", "()Ljava/lang/String;", "portfolioId", "getPortfolioId", "portfolioName", "getPortfolioName", InstrumentTradingActivity.INITIAL_AMOUNT, "Ljava/math/BigDecimal;", "getInitialAmount", "()Ljava/math/BigDecimal;", InstrumentTradingActivity.INITIAL_QUANTITY, "getInitialQuantity", InstrumentTradingActivity.INITIAL_LIMIT_PRICE, "getInitialLimitPrice", InstrumentTradingActivity.INITIAL_TIME_IN_FORCE, "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", "getInitialTimeInForce", "()Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", "errorPrefix", "_stockDetailUIModelFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", "stockDetailUIModelFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getStockDetailUIModelFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "stockDetailUIModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getStockDetailUIModel", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "instrumentId", "getInstrumentId", "detailedInstrumentEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "getDetailedInstrumentEntity", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "marketFees", "Lcom/moneyfarm/domain/entities/trading/EstimateFeesEntity;", "instrumentTaxes", "", "Lcom/moneyfarm/domain/entities/trading/InstrumentTaxEntity;", "recurringOrderDayOfMonth", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "getRecurringOrderDayOfMonth$annotations", "()V", "getRecurringOrderDayOfMonth", "()Larrow/core/Either;", "setRecurringOrderDayOfMonth", "(Larrow/core/Either;)V", "volatilityReserve", "_orderTypeFlow", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;", "orderTypeFlow", "getOrderTypeFlow", "_limitPriceFlow", "limitPriceFlow", "getLimitPriceFlow", "_inputTypeFlow", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "inputTypeFlow", "getInputTypeFlow", "_quantityFlow", "quantityFlow", "getQuantityFlow", "_amountFlow", "amountFlow", "getAmountFlow", "_orderExpiryConfigFlow", "orderExpiryConfigFlow", "getOrderExpiryConfigFlow", "promoFreeFees", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "tradingRulesFlow", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules;", "tradingRulesUIFlow", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel;", "getTradingRulesUIFlow", "mNavigateLiveData", "Lcom/hadilq/liveevent/LiveEvent;", "Lkotlin/Pair;", "Lkotlin/Function1;", "Landroidx/navigation/NavOptionsBuilder;", "", "Lkotlin/ExtensionFunctionType;", "navigateLiveData", "Landroidx/lifecycle/LiveData;", "getNavigateLiveData", "()Landroidx/lifecycle/LiveData;", "mNavigateAlertErrorLiveData", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "navigateAlertErrorLiveData", "Lkotlinx/coroutines/flow/Flow;", "getNavigateAlertErrorLiveData", "()Lkotlinx/coroutines/flow/Flow;", "priceForOrderType", "getPriceForOrderType$annotations", "getPriceForOrderType", "tradingEstimateUIFlow", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;", "getTradingEstimateUIFlow$annotations", "getTradingEstimateUIFlow", "marketAlertFlow", "Lcom/moneyfarm/sections/instrument/trading/model/MarketAlertModel;", "", "getMarketAlertFlow", "etpAlertFlow", "Lcom/moneyfarm/sections/instrument/trading/model/EtpAlert;", "getEtpAlertFlow", "validationErrorAlertFlow", "getValidationErrorAlertFlow", "sendOrderEnabledFlow", "getSendOrderEnabledFlow", "setInputTypeOrder", "setUnitOrderValue", "unit", "setCashOrderValue", ECommerceParamNames.TOTAL, "setBuySellMax", "saveLimitOrderPrice", "price", "setOrderType", "newOrderType", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "quantityInputValue", "estimatedQuantityFormatted", "basePrice", "estimatedTotalWithCosts", "getEstimatedTotalWithCosts", "(Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;)Ljava/math/BigDecimal;", "calculateEstimatedTotalCost", "getPageTitle", "getFeeLabel", "taxation", "Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel;", "", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderReviewItemUIModel;", "instrumentTaxesTotalAmount", "kotlin.jvm.PlatformType", "marketFeesTotalAmount", "day", "checkTotal", "Lkotlinx/coroutines/Job;", "checkTotalInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getListItemReview", "Lcom/moneyfarm/sections/instrument/trading/model/TradingReviewUIModel;", "mode", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentHeaderViewMode;", "getFxRate", "mapToUiElement", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel;", "toInfoContent", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel$InfoAction;", "saveExpiryConfig", "sendOrder", "sendRegularOrder", "tradingAmount", "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "(Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendRecurringOrder", "update", "(Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendRecurringOrderRequest", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "(Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkRejectedError", "error", "navigateToResultWithError", "rejectionType", "Lcom/moneyfarm/sections/instrument/trading/model/RejectionType;", "stockDetailResultByAssetType", "Lcom/moneyfarm/sections/instrument/trading/model/StockDetailResultUIModel;", "item", "Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;", "assetTypeEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "stockDetailResult", "showInfoLabel", "order", "stockDetailResultMutualFund", "mapToInstrumentTaxesRequest", "Lcom/moneyfarm/domain/entities/trading/InstrumentTaxesRequestEntity;", "amountEntity", "mapToFeeRequest", "Lcom/moneyfarm/domain/entities/trading/EstimateFeesRequestEntity;", "mapToTradingOrderRequest", "Lcom/moneyfarm/domain/entities/trading/TradingOrderRequestEntity;", "initData", "verifyW8BenEligibility", "isFxInstrument", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstrumentDetail", "getInfo", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingResultUI;", "subTitle", "checkResultStock", "fractional", "mutualFundsInfo", "getVolatilityReserved", "tradingEstimateModel", "orderTypeConfig", "(Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bindToViewModel", "userPlatform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "keyInvestorInformationDocument", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel extends AbsNavigationFlowViewModel<TradingRouting> {
    private final MutableStateFlow<BigDecimal> _amountFlow;
    private final MutableStateFlow<InstrumentTradingInputTypeUI> _inputTypeFlow;
    private final MutableStateFlow<BigDecimal> _limitPriceFlow;
    private final MutableStateFlow<OrderExpiryConfigModel> _orderExpiryConfigFlow;
    private final MutableStateFlow<TradingOrderTypeConfigUIState> _orderTypeFlow;
    private final MutableStateFlow<BigDecimal> _quantityFlow;
    private final MutableStateFlow<TradingInstrumentBaseConfig> _stockDetailUIModelFlow;
    private final StateFlow<BigDecimal> amountFlow;
    private final AssetTypeRecurringPlanSupportUseCase assetTypeRecurringPlanSupportUseCase;
    private final CalculateEstimatedQuantityUseCase calculateEstimatedQuantityUseCase;
    private final ComputeVolatilityReserveUseCase computeVolatilityReserveUseCase;
    private final String errorPrefix;
    private final StateFlow<EtpAlert> etpAlertFlow;
    private final GetInstrumentFeesUseCase getInstrumentFeesUseCase;
    private final BigDecimal initialAmount;
    private final BigDecimal initialLimitPrice;
    private final BigDecimal initialQuantity;
    private final OrderExpiryConfigModel initialTimeInForce;
    private List<InstrumentTaxEntity> instrumentTaxes;
    private final Channel<InstrumentAlertErrorTypeUI> mNavigateAlertErrorLiveData;
    private final LiveEvent<Pair<TradingRouting, Function1<NavOptionsBuilder, Unit>>> mNavigateLiveData;
    private final StateFlow<Pair<MarketAlertModel, Boolean>> marketAlertFlow;
    private EstimateFeesEntity marketFees;
    private final Flow<InstrumentAlertErrorTypeUI> navigateAlertErrorLiveData;
    private final String portfolioId;
    private final String portfolioName;
    private final String portfolioProductId;
    private final PromoFreeCashbackMapper promoFreeCashbackMapper;
    private final MutableStateFlow<PromoFreeFeesEntity> promoFreeFees;
    private final PromoFreeFeesUseCase promoFreeFeesUseCase;
    private final StateFlow<BigDecimal> quantityFlow;
    private Either<? extends MfErrorEntity, Integer> recurringOrderDayOfMonth;
    private final RecurringOrderFirstExecutionDateUseCase recurringOrderFirstExecutionDateUseCase;
    private final RecurringOrderResultUIModelMapper recurringOrderResultUIModelMapper;
    private final RequireW8BenSubmissionUseCase requireW8BenSubmissionUseCase;
    private final StateFlow<Boolean> sendOrderEnabledFlow;
    private final ShouldShowEtnAlertUseCase shouldShowEtnAlertUseCase;
    private final Trackers trackers;
    private final StateFlow<TradingEstimateUIModel> tradingEstimateUIFlow;
    private final TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase;
    private final TradingRepository tradingRepository;
    private final StateFlow<LiveDataResult<InstrumentTradingRulesRepository.Rules>> tradingRulesFlow;
    private final StateFlow<LiveDataResult<TradingRulesUIModel>> tradingRulesUIFlow;
    private final TradingRulesUIModelMapper tradingRulesUIModelMapper;
    private final TradingValidationErrorUseCase tradingValidationErrorUseCase;
    private final InstrumentTradingFlowTypeUI type;
    private final UserDataSource userDataSource;
    private final StateFlow<InstrumentAlertErrorTypeUI> validationErrorAlertFlow;
    private BigDecimal volatilityReserve;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = "InstrumentTradingViewModel";

    /* compiled from: InstrumentTradingViewModel.kt */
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
            int[] iArr = new int[TradingTimeInForce.values().length];
            try {
                iArr[TradingTimeInForce.Day.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TradingTimeInForce.GoodTillCancel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TradingTimeInForce.GoodTillDate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InstrumentTradingInputTypeUI.values().length];
            try {
                iArr2[InstrumentTradingInputTypeUI.Unit.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[InstrumentTradingInputTypeUI.Amount.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[AssetTypeEntity.values().length];
            try {
                iArr3[AssetTypeEntity.BOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[InstrumentTradingFlowTypeUI.values().length];
            try {
                iArr4[InstrumentTradingFlowTypeUI.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[InstrumentTradingFlowTypeUI.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[InstrumentHeaderViewMode.values().length];
            try {
                iArr5[InstrumentHeaderViewMode.Trading.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr5[InstrumentHeaderViewMode.InstrumentDetails.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[InstrumentTradingResultUI.values().length];
            try {
                iArr6[InstrumentTradingResultUI.Executed.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr6[InstrumentTradingResultUI.Accepted.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr6[InstrumentTradingResultUI.Pending.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr6[InstrumentTradingResultUI.Rejected.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[TradingSideEntity.values().length];
            try {
                iArr7[TradingSideEntity.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr7[TradingSideEntity.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$6 = iArr7;
        }
    }

    private static /* synthetic */ void getPriceForOrderType$annotations() {
    }

    public static /* synthetic */ void getRecurringOrderDayOfMonth$annotations() {
    }

    public static /* synthetic */ void getTradingEstimateUIFlow$annotations() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0398  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InstrumentTradingViewModel(Bundle arguments, TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase, Trackers trackers, TradingRepository tradingRepository, TradingRulesUIModelMapper tradingRulesUIModelMapper, RecurringOrderResultUIModelMapper recurringOrderResultUIModelMapper, UserDataSource userDataSource, TradingValidationErrorUseCase tradingValidationErrorUseCase, CalculateEstimatedQuantityUseCase calculateEstimatedQuantityUseCase, RecurringOrderFirstExecutionDateUseCase recurringOrderFirstExecutionDateUseCase, AssetTypeRecurringPlanSupportUseCase assetTypeRecurringPlanSupportUseCase, PromoFreeFeesUseCase promoFreeFeesUseCase, PromoFreeCashbackMapper promoFreeCashbackMapper, GetInstrumentFeesUseCase getInstrumentFeesUseCase, ComputeVolatilityReserveUseCase computeVolatilityReserveUseCase, RequireW8BenSubmissionUseCase requireW8BenSubmissionUseCase, ShouldShowEtnAlertUseCase shouldShowEtnAlertUseCase, InstrumentTradingRulesRepository tradingRulesRepository, NavigationFlow<TradingRouting> navigationFlow) {
        super(navigationFlow);
        Bundle bundle;
        Object obj;
        OrderExpiryConfigModel.Day day;
        Object parcelable;
        TradingTimeInForce tradingTimeInForce;
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(tradingInstrumentBaseConfigUseCase, "tradingInstrumentBaseConfigUseCase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(tradingRulesUIModelMapper, "tradingRulesUIModelMapper");
        Intrinsics.checkNotNullParameter(recurringOrderResultUIModelMapper, "recurringOrderResultUIModelMapper");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(tradingValidationErrorUseCase, "tradingValidationErrorUseCase");
        Intrinsics.checkNotNullParameter(calculateEstimatedQuantityUseCase, "calculateEstimatedQuantityUseCase");
        Intrinsics.checkNotNullParameter(recurringOrderFirstExecutionDateUseCase, "recurringOrderFirstExecutionDateUseCase");
        Intrinsics.checkNotNullParameter(assetTypeRecurringPlanSupportUseCase, "assetTypeRecurringPlanSupportUseCase");
        Intrinsics.checkNotNullParameter(promoFreeFeesUseCase, "promoFreeFeesUseCase");
        Intrinsics.checkNotNullParameter(promoFreeCashbackMapper, "promoFreeCashbackMapper");
        Intrinsics.checkNotNullParameter(getInstrumentFeesUseCase, "getInstrumentFeesUseCase");
        Intrinsics.checkNotNullParameter(computeVolatilityReserveUseCase, "computeVolatilityReserveUseCase");
        Intrinsics.checkNotNullParameter(requireW8BenSubmissionUseCase, "requireW8BenSubmissionUseCase");
        Intrinsics.checkNotNullParameter(shouldShowEtnAlertUseCase, "shouldShowEtnAlertUseCase");
        Intrinsics.checkNotNullParameter(tradingRulesRepository, "tradingRulesRepository");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        this.tradingInstrumentBaseConfigUseCase = tradingInstrumentBaseConfigUseCase;
        this.trackers = trackers;
        this.tradingRepository = tradingRepository;
        this.tradingRulesUIModelMapper = tradingRulesUIModelMapper;
        this.recurringOrderResultUIModelMapper = recurringOrderResultUIModelMapper;
        this.userDataSource = userDataSource;
        this.tradingValidationErrorUseCase = tradingValidationErrorUseCase;
        this.calculateEstimatedQuantityUseCase = calculateEstimatedQuantityUseCase;
        this.recurringOrderFirstExecutionDateUseCase = recurringOrderFirstExecutionDateUseCase;
        this.assetTypeRecurringPlanSupportUseCase = assetTypeRecurringPlanSupportUseCase;
        this.promoFreeFeesUseCase = promoFreeFeesUseCase;
        this.promoFreeCashbackMapper = promoFreeCashbackMapper;
        this.getInstrumentFeesUseCase = getInstrumentFeesUseCase;
        this.computeVolatilityReserveUseCase = computeVolatilityReserveUseCase;
        this.requireW8BenSubmissionUseCase = requireW8BenSubmissionUseCase;
        this.shouldShowEtnAlertUseCase = shouldShowEtnAlertUseCase;
        if (Build.VERSION.SDK_INT >= 33) {
            bundle = arguments;
            obj = bundle.getSerializable("type", InstrumentTradingFlowTypeUI.class);
        } else {
            bundle = arguments;
            Object serializable = bundle.getSerializable("type");
            obj = (Serializable) ((InstrumentTradingFlowTypeUI) (serializable instanceof InstrumentTradingFlowTypeUI ? serializable : null));
        }
        if (obj == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.type = (InstrumentTradingFlowTypeUI) obj;
        String string = bundle.getString(InstrumentTradingActivity.PARAM_PORTFOLIO_PRODUCT_ID);
        if (string != null) {
            this.portfolioProductId = string;
            String string2 = bundle.getString("portfolioId");
            if (string2 != null) {
                this.portfolioId = string2;
                String string3 = bundle.getString("portfolioName");
                if (string3 != null) {
                    this.portfolioName = string3;
                    this.initialAmount = new BigDecimal(String.valueOf(bundle.getDouble(InstrumentTradingActivity.INITIAL_AMOUNT)));
                    this.initialQuantity = new BigDecimal(String.valueOf(bundle.getDouble(InstrumentTradingActivity.INITIAL_QUANTITY)));
                    this.initialLimitPrice = bundle.containsKey(InstrumentTradingActivity.INITIAL_LIMIT_PRICE) ? new BigDecimal(String.valueOf(bundle.getDouble(InstrumentTradingActivity.INITIAL_LIMIT_PRICE))) : null;
                    String string4 = bundle.getString(InstrumentTradingActivity.INITIAL_TIME_IN_FORCE, null);
                    if (string4 != null) {
                        TradingTimeInForce[] values = TradingTimeInForce.values();
                        int length = values.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                tradingTimeInForce = null;
                                break;
                            }
                            tradingTimeInForce = values[i];
                            TradingTimeInForce tradingTimeInForce2 = tradingTimeInForce;
                            if (string4 != null && StringsKt.equals(string4, tradingTimeInForce2.getKey(), true)) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        TradingTimeInForce tradingTimeInForce3 = tradingTimeInForce;
                        int i2 = tradingTimeInForce3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[tradingTimeInForce3.ordinal()];
                        if (i2 != -1) {
                            if (i2 == 1) {
                                day = OrderExpiryConfigModel.Day.INSTANCE;
                            } else if (i2 == 2) {
                                day = OrderExpiryConfigModel.GoodTillCancelled.INSTANCE;
                            } else if (i2 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.initialTimeInForce = day;
                            this.errorPrefix = "https://api.moneyfarm.com/errors/";
                            parcelable = BundleCompat.getParcelable(bundle, InstrumentTradingActivity.PARAM_STOCK_DETAIL, StockDetailUIModel.class);
                            if (parcelable == null) {
                                this._stockDetailUIModelFlow = StateFlowKt.MutableStateFlow(new TradingInstrumentBaseConfig(true, (StockDetailUIModel) parcelable, null, null, null, null, null, false));
                                this.marketFees = new EstimateFeesEntity(null, null, null, null, 15, null);
                                TradingOrderTypeConfigUIState.Type.InstantOrder instantOrder = (TradingOrderTypeConfigUIState.Type) ((Parcelable) BundleCompat.getParcelable(bundle, InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, TradingOrderTypeConfigUIState.Type.class));
                                instantOrder = instantOrder == null ? TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE : instantOrder;
                                MutableStateFlow<TradingOrderTypeConfigUIState> MutableStateFlow = StateFlowKt.MutableStateFlow(new TradingOrderTypeConfigUIState(CollectionsKt.listOf(instantOrder), instantOrder));
                                this._orderTypeFlow = MutableStateFlow;
                                BigDecimal bigDecimal = this.initialLimitPrice;
                                this._limitPriceFlow = StateFlowKt.MutableStateFlow(bigDecimal == null ? InstrumentTradingViewModelKt.access$getInitialLimitPrice(getStockDetailUIModel(), this.type) : bigDecimal);
                                InstrumentTradingInputTypeUI requiredInputType = MutableStateFlow.getValue().getSelectedType().getRequiredInputType();
                                this._inputTypeFlow = StateFlowKt.MutableStateFlow(requiredInputType == null ? InstrumentTradingInputTypeUI.Unit : requiredInputType);
                                MutableStateFlow<BigDecimal> MutableStateFlow2 = StateFlowKt.MutableStateFlow(this.initialQuantity);
                                this._quantityFlow = MutableStateFlow2;
                                this.quantityFlow = FlowKt.asStateFlow(MutableStateFlow2);
                                MutableStateFlow<BigDecimal> MutableStateFlow3 = StateFlowKt.MutableStateFlow(this.initialAmount);
                                this._amountFlow = MutableStateFlow3;
                                this.amountFlow = FlowKt.asStateFlow(MutableStateFlow3);
                                this._orderExpiryConfigFlow = StateFlowKt.MutableStateFlow(day == null ? INSTANCE.getDefaultLimitOrderExpiryConfig(getStockDetailUIModel()) : day);
                                this.promoFreeFees = StateFlowKt.MutableStateFlow(null);
                                InstrumentTradingViewModel instrumentTradingViewModel = this;
                                StateFlow<LiveDataResult<InstrumentTradingRulesRepository.Rules>> stateIn = FlowKt.stateIn(tradingRulesRepository.getRulesFlow(), ViewModelKt.getViewModelScope(instrumentTradingViewModel), SharingStarted.INSTANCE.getEagerly(), null);
                                this.tradingRulesFlow = stateIn;
                                final StateFlow<TradingOrderTypeConfigUIState> orderTypeFlow = getOrderTypeFlow();
                                this.tradingRulesUIFlow = FlowKt.stateIn(FlowKt.combine(stateIn, new Flow<TradingRulesUIModelMapper.Options>() { // from class: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$special$$inlined$map$1
                                    @Override // kotlinx.coroutines.flow.Flow
                                    public Object collect(FlowCollector<? super TradingRulesUIModelMapper.Options> flowCollector, Continuation continuation) {
                                        Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                                        return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                                    }

                                    /* compiled from: Emitters.kt */
                                    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                                    /* renamed from: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$special$$inlined$map$1$2, reason: invalid class name */
                                    /* loaded from: classes10.dex */
                                    public static final class AnonymousClass2<T> implements FlowCollector {
                                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                                        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                                        @DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$special$$inlined$map$1$2", f = "InstrumentTradingViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                                        /* renamed from: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                                        /* loaded from: classes10.dex */
                                        public static final class AnonymousClass1 extends ContinuationImpl {
                                            int I$0;
                                            Object L$0;
                                            Object L$1;
                                            Object L$2;
                                            Object L$3;
                                            int label;
                                            /* synthetic */ Object result;

                                            public AnonymousClass1(Continuation continuation) {
                                                super(continuation);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                this.result = obj;
                                                this.label |= Integer.MIN_VALUE;
                                                return AnonymousClass2.this.emit(null, this);
                                            }
                                        }

                                        public AnonymousClass2(FlowCollector flowCollector) {
                                            this.$this_unsafeFlow = flowCollector;
                                        }

                                        /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                                        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                                        @Override // kotlinx.coroutines.flow.FlowCollector
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final Object emit(Object obj, Continuation continuation) {
                                            AnonymousClass1 anonymousClass1;
                                            int i;
                                            if (continuation instanceof AnonymousClass1) {
                                                anonymousClass1 = (AnonymousClass1) continuation;
                                                if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                                    anonymousClass1.label -= Integer.MIN_VALUE;
                                                    Object obj2 = anonymousClass1.result;
                                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                    i = anonymousClass1.label;
                                                    if (i != 0) {
                                                        ResultKt.throwOnFailure(obj2);
                                                        FlowCollector flowCollector = this.$this_unsafeFlow;
                                                        TradingRulesUIModelMapper.Options buildTradingRulesUIModelMapperOptions = InstrumentTradingViewModelKt.buildTradingRulesUIModelMapperOptions((TradingOrderTypeConfigUIState) obj);
                                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                                        anonymousClass1.I$0 = 0;
                                                        anonymousClass1.label = 1;
                                                        if (flowCollector.emit(buildTradingRulesUIModelMapperOptions, anonymousClass1) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                    } else {
                                                        if (i != 1) {
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                        }
                                                        int i2 = anonymousClass1.I$0;
                                                        Object obj3 = anonymousClass1.L$2;
                                                        Object obj4 = anonymousClass1.L$0;
                                                        ResultKt.throwOnFailure(obj2);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                            Object obj22 = anonymousClass1.result;
                                            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            i = anonymousClass1.label;
                                            if (i != 0) {
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }, new InstrumentTradingViewModel$tradingRulesUIFlow$2(this.tradingRulesUIModelMapper)), ViewModelKt.getViewModelScope(instrumentTradingViewModel), SharingStarted.INSTANCE.getEagerly(), null);
                                this.mNavigateLiveData = new LiveEvent<>();
                                Channel<InstrumentAlertErrorTypeUI> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
                                this.mNavigateAlertErrorLiveData = Channel$default;
                                this.navigateAlertErrorLiveData = FlowKt.receiveAsFlow(Channel$default);
                                StateFlow<TradingEstimateUIModel> stateIn2 = FlowKt.stateIn(FlowKt.transformLatest(FlowKt.combine(getPriceForOrderType(), stateIn, InstrumentTradingViewModel$tradingEstimateUIFlow$3.INSTANCE), new InstrumentTradingViewModel$special$$inlined$flatMapLatest$1(null, this)), ViewModelKt.getViewModelScope(instrumentTradingViewModel), SharingStarted.INSTANCE.getEagerly(), null);
                                this.tradingEstimateUIFlow = stateIn2;
                                StateFlow<Pair<MarketAlertModel, Boolean>> stateIn3 = FlowKt.stateIn(FlowKt.combine(getStockDetailUIModelFlow(), getOrderTypeFlow(), new InstrumentTradingViewModel$marketAlertFlow$1(null)), ViewModelKt.getViewModelScope(instrumentTradingViewModel), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null), null);
                                this.marketAlertFlow = stateIn3;
                                final StateFlow<TradingInstrumentBaseConfig> stockDetailUIModelFlow = getStockDetailUIModelFlow();
                                this.etpAlertFlow = FlowKt.stateIn(new Flow<EtpAlert>() { // from class: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$special$$inlined$map$2
                                    @Override // kotlinx.coroutines.flow.Flow
                                    public Object collect(FlowCollector<? super EtpAlert> flowCollector, Continuation continuation) {
                                        Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                                        return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                                    }

                                    /* compiled from: Emitters.kt */
                                    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                                    /* renamed from: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$special$$inlined$map$2$2, reason: invalid class name */
                                    /* loaded from: classes10.dex */
                                    public static final class AnonymousClass2<T> implements FlowCollector {
                                        final /* synthetic */ FlowCollector $this_unsafeFlow;
                                        final /* synthetic */ InstrumentTradingViewModel this$0;

                                        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                                        @DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$special$$inlined$map$2$2", f = "InstrumentTradingViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "details", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-InstrumentTradingViewModel$etpAlertFlow$1", "isGbUser", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0"})
                                        /* renamed from: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
                                        /* loaded from: classes10.dex */
                                        public static final class AnonymousClass1 extends ContinuationImpl {
                                            int I$0;
                                            int I$1;
                                            int I$2;
                                            Object L$0;
                                            Object L$1;
                                            Object L$2;
                                            Object L$3;
                                            Object L$4;
                                            Object L$5;
                                            Object L$6;
                                            int label;
                                            /* synthetic */ Object result;

                                            public AnonymousClass1(Continuation continuation) {
                                                super(continuation);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                this.result = obj;
                                                this.label |= Integer.MIN_VALUE;
                                                return AnonymousClass2.this.emit(null, this);
                                            }
                                        }

                                        public AnonymousClass2(FlowCollector flowCollector, InstrumentTradingViewModel instrumentTradingViewModel) {
                                            this.$this_unsafeFlow = flowCollector;
                                            this.this$0 = instrumentTradingViewModel;
                                        }

                                        /* JADX WARN: Code restructure failed: missing block: B:21:0x0134, code lost:
                                        
                                            if (r9.emit(r1, r2) == r3) goto L37;
                                         */
                                        /* JADX WARN: Removed duplicated region for block: B:19:0x00ea  */
                                        /* JADX WARN: Removed duplicated region for block: B:23:0x0105  */
                                        /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
                                        /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
                                        @Override // kotlinx.coroutines.flow.FlowCollector
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final Object emit(Object obj, Continuation continuation) {
                                            AnonymousClass1 anonymousClass1;
                                            Object obj2;
                                            int i;
                                            FlowCollector flowCollector;
                                            UserDataSource userDataSource;
                                            Object obj3;
                                            Object obj4;
                                            AnonymousClass1 anonymousClass12;
                                            FlowCollector flowCollector2;
                                            ShouldShowEtnAlertUseCase shouldShowEtnAlertUseCase;
                                            int i2;
                                            EtpAlert etpAlert;
                                            if (continuation instanceof AnonymousClass1) {
                                                anonymousClass1 = (AnonymousClass1) continuation;
                                                if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                                    anonymousClass1.label -= Integer.MIN_VALUE;
                                                    obj2 = anonymousClass1.result;
                                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                    i = anonymousClass1.label;
                                                    int i3 = 0;
                                                    if (i != 0) {
                                                        ResultKt.throwOnFailure(obj2);
                                                        flowCollector = this.$this_unsafeFlow;
                                                        AnonymousClass1 anonymousClass13 = anonymousClass1;
                                                        TradingInstrumentBaseConfig tradingInstrumentBaseConfig = (TradingInstrumentBaseConfig) obj;
                                                        userDataSource = this.this$0.userDataSource;
                                                        UserEntity cachedUserEntity = userDataSource.getCachedUserEntity();
                                                        int i4 = (cachedUserEntity != null ? cachedUserEntity.getPlatform() : null) == PlatformEntity.GB ? 1 : 0;
                                                        if (i4 == 0) {
                                                            obj3 = obj;
                                                            obj4 = obj3;
                                                            anonymousClass12 = anonymousClass1;
                                                            flowCollector2 = flowCollector;
                                                            i2 = i3;
                                                            etpAlert = null;
                                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj4);
                                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass12);
                                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                                                            anonymousClass1.L$4 = null;
                                                            anonymousClass1.L$5 = null;
                                                            anonymousClass1.L$6 = null;
                                                            anonymousClass1.I$0 = i2;
                                                            anonymousClass1.label = 2;
                                                        } else {
                                                            shouldShowEtnAlertUseCase = this.this$0.shouldShowEtnAlertUseCase;
                                                            DetailedInstrumentEntity detailedInstrumentEntity = tradingInstrumentBaseConfig.getDetailedInstrumentEntity();
                                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                                            anonymousClass1.L$4 = flowCollector;
                                                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass13);
                                                            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(tradingInstrumentBaseConfig);
                                                            anonymousClass1.I$0 = 0;
                                                            anonymousClass1.I$1 = 0;
                                                            anonymousClass1.I$2 = i4;
                                                            anonymousClass1.label = 1;
                                                            obj2 = shouldShowEtnAlertUseCase.execute2(detailedInstrumentEntity, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) anonymousClass1);
                                                            if (obj2 != coroutine_suspended) {
                                                                obj3 = obj;
                                                                obj4 = obj3;
                                                                anonymousClass12 = anonymousClass1;
                                                                i2 = 0;
                                                                flowCollector2 = flowCollector;
                                                            }
                                                            return coroutine_suspended;
                                                        }
                                                    } else {
                                                        if (i != 1) {
                                                            if (i != 2) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            int i5 = anonymousClass1.I$0;
                                                            Object obj5 = anonymousClass1.L$2;
                                                            Object obj6 = anonymousClass1.L$0;
                                                            ResultKt.throwOnFailure(obj2);
                                                            return Unit.INSTANCE;
                                                        }
                                                        int i6 = anonymousClass1.I$2;
                                                        int i7 = anonymousClass1.I$1;
                                                        i2 = anonymousClass1.I$0;
                                                        flowCollector = (FlowCollector) anonymousClass1.L$4;
                                                        flowCollector2 = (FlowCollector) anonymousClass1.L$3;
                                                        obj3 = anonymousClass1.L$2;
                                                        anonymousClass12 = (AnonymousClass1) anonymousClass1.L$1;
                                                        obj4 = anonymousClass1.L$0;
                                                        ResultKt.throwOnFailure(obj2);
                                                    }
                                                    if (Intrinsics.areEqual(((Either) obj2).getOrNull(), Boxing.boxBoolean(true))) {
                                                        i3 = i2;
                                                        i2 = i3;
                                                        etpAlert = null;
                                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj4);
                                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass12);
                                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                                                        anonymousClass1.L$4 = null;
                                                        anonymousClass1.L$5 = null;
                                                        anonymousClass1.L$6 = null;
                                                        anonymousClass1.I$0 = i2;
                                                        anonymousClass1.label = 2;
                                                    } else {
                                                        etpAlert = new EtpAlert(new AlertStyle.Tip(null, 1, null), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14977getPortfolioAssetsInstrumentAlertEtnJxLJQgU(), new MfSParam[0]));
                                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj4);
                                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass12);
                                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                                                        anonymousClass1.L$4 = null;
                                                        anonymousClass1.L$5 = null;
                                                        anonymousClass1.L$6 = null;
                                                        anonymousClass1.I$0 = i2;
                                                        anonymousClass1.label = 2;
                                                    }
                                                }
                                            }
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                            obj2 = anonymousClass1.result;
                                            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            i = anonymousClass1.label;
                                            int i32 = 0;
                                            if (i != 0) {
                                            }
                                            if (Intrinsics.areEqual(((Either) obj2).getOrNull(), Boxing.boxBoolean(true))) {
                                            }
                                        }
                                    }
                                }, ViewModelKt.getViewModelScope(instrumentTradingViewModel), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null), null);
                                StateFlow<InstrumentAlertErrorTypeUI> stateIn4 = FlowKt.stateIn(FlowKt.combine(getStockDetailUIModelFlow(), stateIn, stateIn2, getOrderTypeFlow(), new InstrumentTradingViewModel$validationErrorAlertFlow$1(this, null)), ViewModelKt.getViewModelScope(instrumentTradingViewModel), SharingStarted.INSTANCE.getEagerly(), null);
                                this.validationErrorAlertFlow = stateIn4;
                                this.sendOrderEnabledFlow = FlowKt.stateIn(FlowKt.combine(stateIn4, stateIn3, stateIn2, new InstrumentTradingViewModel$sendOrderEnabledFlow$1(null)), ViewModelKt.getViewModelScope(instrumentTradingViewModel), SharingStarted.INSTANCE.getEagerly(), false);
                                bindToViewModel(tradingRulesRepository);
                                initData();
                                return;
                            }
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                    }
                    day = null;
                    this.initialTimeInForce = day;
                    this.errorPrefix = "https://api.moneyfarm.com/errors/";
                    parcelable = BundleCompat.getParcelable(bundle, InstrumentTradingActivity.PARAM_STOCK_DETAIL, StockDetailUIModel.class);
                    if (parcelable == null) {
                    }
                } else {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
            } else {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        } else {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
    }

    public final InstrumentTradingFlowTypeUI getType() {
        return this.type;
    }

    public final String getPortfolioProductId() {
        return this.portfolioProductId;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getPortfolioName() {
        return this.portfolioName;
    }

    public final BigDecimal getInitialAmount() {
        return this.initialAmount;
    }

    public final BigDecimal getInitialQuantity() {
        return this.initialQuantity;
    }

    public final BigDecimal getInitialLimitPrice() {
        return this.initialLimitPrice;
    }

    public final OrderExpiryConfigModel getInitialTimeInForce() {
        return this.initialTimeInForce;
    }

    public final StateFlow<TradingInstrumentBaseConfig> getStockDetailUIModelFlow() {
        return this._stockDetailUIModelFlow;
    }

    public final StockDetailUIModel getStockDetailUIModel() {
        return this._stockDetailUIModelFlow.getValue().getInstrument();
    }

    public final String getInstrumentId() {
        return getStockDetailUIModel().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DetailedInstrumentEntity getDetailedInstrumentEntity() {
        return this._stockDetailUIModelFlow.getValue().getDetailedInstrumentEntity();
    }

    public final Either<MfErrorEntity, Integer> getRecurringOrderDayOfMonth() {
        return this.recurringOrderDayOfMonth;
    }

    public final void setRecurringOrderDayOfMonth(Either<? extends MfErrorEntity, Integer> either) {
        this.recurringOrderDayOfMonth = either;
    }

    public final StateFlow<TradingOrderTypeConfigUIState> getOrderTypeFlow() {
        return this._orderTypeFlow;
    }

    public final StateFlow<BigDecimal> getLimitPriceFlow() {
        return this._limitPriceFlow;
    }

    public final StateFlow<InstrumentTradingInputTypeUI> getInputTypeFlow() {
        return this._inputTypeFlow;
    }

    public final StateFlow<BigDecimal> getQuantityFlow() {
        return this.quantityFlow;
    }

    public final StateFlow<BigDecimal> getAmountFlow() {
        return this.amountFlow;
    }

    public final StateFlow<OrderExpiryConfigModel> getOrderExpiryConfigFlow() {
        return this._orderExpiryConfigFlow;
    }

    public final StateFlow<LiveDataResult<TradingRulesUIModel>> getTradingRulesUIFlow() {
        return this.tradingRulesUIFlow;
    }

    public final LiveData<Pair<TradingRouting, Function1<NavOptionsBuilder, Unit>>> getNavigateLiveData() {
        return this.mNavigateLiveData;
    }

    public final Flow<InstrumentAlertErrorTypeUI> getNavigateAlertErrorLiveData() {
        return this.navigateAlertErrorLiveData;
    }

    private final Flow<BigDecimal> getPriceForOrderType() {
        return FlowKt.transformLatest(this._orderTypeFlow, new InstrumentTradingViewModel$priceForOrderType$1(this, null));
    }

    public final StateFlow<TradingEstimateUIModel> getTradingEstimateUIFlow() {
        return this.tradingEstimateUIFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object tradingEstimateUIFlow$lambda$3(BigDecimal bigDecimal, LiveDataResult liveDataResult, Continuation continuation) {
        return new Pair(bigDecimal, liveDataResult);
    }

    public final StateFlow<Pair<MarketAlertModel, Boolean>> getMarketAlertFlow() {
        return this.marketAlertFlow;
    }

    public final StateFlow<EtpAlert> getEtpAlertFlow() {
        return this.etpAlertFlow;
    }

    public final StateFlow<InstrumentAlertErrorTypeUI> getValidationErrorAlertFlow() {
        return this.validationErrorAlertFlow;
    }

    public final StateFlow<Boolean> getSendOrderEnabledFlow() {
        return this.sendOrderEnabledFlow;
    }

    public final void setInputTypeOrder(InstrumentTradingInputTypeUI type) {
        InstrumentTradingInputTypeUI value;
        InstrumentTradingInputTypeUI instrumentTradingInputTypeUI;
        Intrinsics.checkNotNullParameter(type, "type");
        MutableStateFlow<InstrumentTradingInputTypeUI> mutableStateFlow = this._inputTypeFlow;
        do {
            value = mutableStateFlow.getValue();
            instrumentTradingInputTypeUI = value;
        } while (!mutableStateFlow.compareAndSet(value, type));
        if (instrumentTradingInputTypeUI != type) {
            int i = WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
            if (i == 1) {
                MutableStateFlow<BigDecimal> mutableStateFlow2 = this._quantityFlow;
                BigDecimal ZERO = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                mutableStateFlow2.setValue(ZERO);
                return;
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            MutableStateFlow<BigDecimal> mutableStateFlow3 = this._amountFlow;
            BigDecimal ZERO2 = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
            mutableStateFlow3.setValue(ZERO2);
        }
    }

    public final void setUnitOrderValue(BigDecimal unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this._quantityFlow.setValue(unit);
    }

    public final void setCashOrderValue(BigDecimal total) {
        Intrinsics.checkNotNullParameter(total, "total");
        this._amountFlow.setValue(total);
    }

    public final void setBuySellMax() {
        InstrumentTradingRulesEntity.AmountRule amountRule;
        int i = WhenMappings.$EnumSwitchMapping$3[this.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            setUnitOrderValue(new BigDecimal(String.valueOf(getStockDetailUIModelFlow().getValue().getInstrument().getTradableQuantity().doubleValue())));
            return;
        }
        LiveDataResult<InstrumentTradingRulesRepository.Rules> value = this.tradingRulesFlow.getValue();
        LiveDataResult.Success success = value instanceof LiveDataResult.Success ? (LiveDataResult.Success) value : null;
        InstrumentTradingRulesRepository.Rules rules = success != null ? (InstrumentTradingRulesRepository.Rules) success.getData() : null;
        InstrumentTradingRulesEntity m11253unboximpl = rules instanceof InstrumentTradingRulesRepository.Rules.Detailed ? ((InstrumentTradingRulesRepository.Rules.Detailed) rules).m11253unboximpl() : null;
        if (m11253unboximpl == null || (amountRule = m11253unboximpl.getAmountRule()) == null) {
            return;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$1[getInputTypeFlow().getValue().ordinal()];
        if (i2 == 1) {
            setUnitOrderValue(amountRule.getMaximum());
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            BigDecimal maximumAllowedInvestment = amountRule.getMaximumAllowedInvestment();
            if (maximumAllowedInvestment != null) {
                setCashOrderValue(maximumAllowedInvestment);
            }
        }
    }

    public final void saveLimitOrderPrice(BigDecimal price) {
        Intrinsics.checkNotNullParameter(price, "price");
        this._limitPriceFlow.tryEmit(price);
    }

    public final void setOrderType(TradingOrderTypeConfigUIState.Type newOrderType) {
        TradingOrderTypeConfigUIState value;
        TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState;
        Intrinsics.checkNotNullParameter(newOrderType, "newOrderType");
        MutableStateFlow<TradingOrderTypeConfigUIState> mutableStateFlow = this._orderTypeFlow;
        do {
            value = mutableStateFlow.getValue();
            tradingOrderTypeConfigUIState = value;
            if (!Intrinsics.areEqual(tradingOrderTypeConfigUIState.getSelectedType(), newOrderType) && tradingOrderTypeConfigUIState.getSupportedTypes().contains(newOrderType)) {
                if (Intrinsics.areEqual(newOrderType, TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE)) {
                    this.mNavigateLiveData.postValue(TuplesKt.to(new TradingRouting.LimitOrder(getLimitPriceFlow().getValue(), getStockDetailUIModel(), this.type), null));
                }
                InstrumentTradingInputTypeUI requiredInputType = newOrderType.getRequiredInputType();
                if (requiredInputType != null) {
                    this._inputTypeFlow.tryEmit(requiredInputType);
                }
                tradingOrderTypeConfigUIState = TradingOrderTypeConfigUIState.copy$default(tradingOrderTypeConfigUIState, null, newOrderType, 1, null);
            }
        } while (!mutableStateFlow.compareAndSet(value, tradingOrderTypeConfigUIState));
    }

    private final BigDecimal quantityInputValue() {
        return this.quantityFlow.getValue();
    }

    private final String estimatedQuantityFormatted() {
        BigDecimal quantity;
        TradingEstimateUIModel value = this.tradingEstimateUIFlow.getValue();
        return InstrumentUtilsKt.parseWithFractional(Double.valueOf((value == null || (quantity = value.getQuantity()) == null) ? 0.0d : quantity.doubleValue()), fractional());
    }

    private final BigDecimal basePrice() {
        TradingOrderTypeConfigUIState.Type selectedType = getOrderTypeFlow().getValue().getSelectedType();
        if ((selectedType instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) || Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE)) {
            return INSTANCE.getLatestPriceRounded(getStockDetailUIModel());
        }
        if (Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE)) {
            return getLimitPriceFlow().getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (r0 == null) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final BigDecimal getEstimatedTotalWithCosts(TradingEstimateUIModel tradingEstimateUIModel) {
        BigDecimal estimatedTotal;
        BigDecimal bigDecimal;
        TradingFeesEntity tradingFeeAmount;
        BigDecimal fxRate = tradingEstimateUIModel.getFxRate();
        if (fxRate != null) {
            estimatedTotal = tradingEstimateUIModel.getEstimatedTotal().multiply(fxRate);
            Intrinsics.checkNotNullExpressionValue(estimatedTotal, "multiply(...)");
        }
        estimatedTotal = tradingEstimateUIModel.getEstimatedTotal();
        EstimateFeesEntity estimateFeesEntity = this.marketFees;
        if (estimateFeesEntity == null || (tradingFeeAmount = estimateFeesEntity.getTradingFeeAmount()) == null || (bigDecimal = tradingFeeAmount.getAmount()) == null) {
            bigDecimal = BigDecimal.ZERO;
        }
        int i = WhenMappings.$EnumSwitchMapping$3[this.type.ordinal()];
        if (i == 1) {
            BigDecimal marketFeesTotalAmount = marketFeesTotalAmount();
            Intrinsics.checkNotNullExpressionValue(marketFeesTotalAmount, "marketFeesTotalAmount(...)");
            BigDecimal add = estimatedTotal.add(marketFeesTotalAmount);
            Intrinsics.checkNotNullExpressionValue(add, "add(...)");
            Intrinsics.checkNotNull(bigDecimal);
            BigDecimal add2 = add.add(bigDecimal);
            Intrinsics.checkNotNullExpressionValue(add2, "add(...)");
            BigDecimal instrumentTaxesTotalAmount = instrumentTaxesTotalAmount();
            Intrinsics.checkNotNullExpressionValue(instrumentTaxesTotalAmount, "instrumentTaxesTotalAmount(...)");
            BigDecimal add3 = add2.add(instrumentTaxesTotalAmount);
            Intrinsics.checkNotNullExpressionValue(add3, "add(...)");
            return add3;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        BigDecimal marketFeesTotalAmount2 = marketFeesTotalAmount();
        Intrinsics.checkNotNullExpressionValue(marketFeesTotalAmount2, "marketFeesTotalAmount(...)");
        BigDecimal subtract = estimatedTotal.subtract(marketFeesTotalAmount2);
        Intrinsics.checkNotNullExpressionValue(subtract, "subtract(...)");
        Intrinsics.checkNotNull(bigDecimal);
        BigDecimal subtract2 = subtract.subtract(bigDecimal);
        Intrinsics.checkNotNullExpressionValue(subtract2, "subtract(...)");
        BigDecimal instrumentTaxesTotalAmount2 = instrumentTaxesTotalAmount();
        Intrinsics.checkNotNullExpressionValue(instrumentTaxesTotalAmount2, "instrumentTaxesTotalAmount(...)");
        BigDecimal add4 = subtract2.add(instrumentTaxesTotalAmount2);
        Intrinsics.checkNotNullExpressionValue(add4, "add(...)");
        return add4;
    }

    private final BigDecimal calculateEstimatedTotalCost() {
        BigDecimal estimatedTotalWithCosts;
        BigDecimal bigDecimal;
        TradingFeesEntity tradingFeeAmount;
        TradingEstimateUIModel value = this.tradingEstimateUIFlow.getValue();
        if (value != null) {
            if (this.type == InstrumentTradingFlowTypeUI.Buy && (getOrderTypeFlow().getValue().getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder)) {
                estimatedTotalWithCosts = null;
                TradingEstimateUIModel.ByAmount byAmount = value instanceof TradingEstimateUIModel.ByAmount ? (TradingEstimateUIModel.ByAmount) value : null;
                if (byAmount != null) {
                    BigDecimal maxAmount = byAmount.getMaxAmount();
                    BigDecimal marketFeesTotalAmount = marketFeesTotalAmount();
                    Intrinsics.checkNotNullExpressionValue(marketFeesTotalAmount, "marketFeesTotalAmount(...)");
                    BigDecimal add = maxAmount.add(marketFeesTotalAmount);
                    Intrinsics.checkNotNullExpressionValue(add, "add(...)");
                    EstimateFeesEntity estimateFeesEntity = this.marketFees;
                    if (estimateFeesEntity == null || (tradingFeeAmount = estimateFeesEntity.getTradingFeeAmount()) == null || (bigDecimal = tradingFeeAmount.getAmount()) == null) {
                        bigDecimal = BigDecimal.ZERO;
                    }
                    Intrinsics.checkNotNull(bigDecimal);
                    BigDecimal add2 = add.add(bigDecimal);
                    Intrinsics.checkNotNullExpressionValue(add2, "add(...)");
                    BigDecimal instrumentTaxesTotalAmount = instrumentTaxesTotalAmount();
                    Intrinsics.checkNotNullExpressionValue(instrumentTaxesTotalAmount, "instrumentTaxesTotalAmount(...)");
                    BigDecimal add3 = add2.add(instrumentTaxesTotalAmount);
                    Intrinsics.checkNotNullExpressionValue(add3, "add(...)");
                    BigDecimal fxRate = byAmount.getFxRate();
                    if (fxRate != null) {
                        BigDecimal multiply = fxRate.multiply(add3);
                        Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
                        if (multiply != null) {
                            estimatedTotalWithCosts = multiply;
                        }
                    }
                    estimatedTotalWithCosts = add3;
                }
            } else {
                estimatedTotalWithCosts = getEstimatedTotalWithCosts(value);
            }
            if (estimatedTotalWithCosts != null) {
                return estimatedTotalWithCosts;
            }
        }
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        return ZERO;
    }

    public final String getPageTitle() {
        return isNotAttached.m4toTextrcJrKQc(this.type.m19713getPageTitleKeyJxLJQgU(), new MfSParam[0]);
    }

    public final String getFeeLabel() {
        BigDecimal bigDecimal;
        TradingFeesEntity tradingFeeAmount;
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        EstimateFeesEntity estimateFeesEntity = this.marketFees;
        if (estimateFeesEntity == null || (tradingFeeAmount = estimateFeesEntity.getTradingFeeAmount()) == null || (bigDecimal = tradingFeeAmount.getAmount()) == null) {
            bigDecimal = BigDecimal.ZERO;
        }
        return MfStringUtils.formatAmount$default(mfStringUtils, bigDecimal.doubleValue(), false, false, (String) null, false, 30, (Object) null);
    }

    private final List<TradingBreakdownItemUIModel> taxation() {
        MarketFeesEntity marketFeeDetailEntity;
        List<TradingBreakdownItemUIModel> mapFromMarketFees;
        EstimateFeesEntity estimateFeesEntity = this.marketFees;
        return (estimateFeesEntity == null || (marketFeeDetailEntity = estimateFeesEntity.getMarketFeeDetailEntity()) == null || (mapFromMarketFees = TradingBreakdownItemUIModelCommonMappers.INSTANCE.mapFromMarketFees(marketFeeDetailEntity)) == null) ? CollectionsKt.emptyList() : mapFromMarketFees;
    }

    private final BigDecimal instrumentTaxesTotalAmount() {
        List<InstrumentTaxEntity> list = this.instrumentTaxes;
        if (list != null) {
            BigDecimal valueOf = BigDecimal.valueOf(0L);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                valueOf = valueOf.add(((InstrumentTaxEntity) it.next()).getAmount());
                Intrinsics.checkNotNullExpressionValue(valueOf, "add(...)");
            }
            if (valueOf != null) {
                return valueOf;
            }
        }
        return BigDecimal.ZERO;
    }

    private final BigDecimal marketFeesTotalAmount() {
        MarketFeesEntity marketFeeDetailEntity;
        List<MarketFeeEntity> items;
        EstimateFeesEntity estimateFeesEntity = this.marketFees;
        if (estimateFeesEntity == null || (marketFeeDetailEntity = estimateFeesEntity.getMarketFeeDetailEntity()) == null || (items = marketFeeDetailEntity.getItems()) == null) {
            return BigDecimal.ZERO;
        }
        Iterator<T> it = items.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            d += ((MarketFeeEntity) it.next()).getAmount();
        }
        return new BigDecimal(String.valueOf(d));
    }

    public final void setRecurringOrderDayOfMonth(int day) {
        this.recurringOrderDayOfMonth = EitherKt.right(Integer.valueOf(day));
    }

    public final Job checkTotal() {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InstrumentTradingViewModel$checkTotal$1(this, null), 3, null);
        return launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:3|(9:5|6|7|(1:(2:99|(1:(1:(1:(10:104|105|30|31|(6:74|(2:79|(1:85))(1:78)|(1:35)(3:36|(3:38|(2:40|(2:42|(1:44)(1:66))(2:67|(1:69)(2:70|71)))|72)(1:73)|(3:46|(1:48)(2:50|(2:52|(2:54|(1:56)(2:57|58))(1:60))(2:61|(1:63)(2:64|65)))|49))|92|(1:93)|97)|33|(0)(0)|92|(1:93)|97)(2:106|107))(7:108|109|110|111|27|(9:29|30|31|(0)|33|(0)(0)|92|(1:93)|97)|91))(6:114|115|116|22|23|(2:25|91)(4:26|27|(0)|91)))(6:117|118|119|17|18|(2:20|91)(4:21|22|23|(0)(0))))(1:10))(2:121|(2:123|124)(5:125|(1:126)|130|(1:132)|91))|11|(4:13|14|(4:16|17|18|(0)(0))|91)|92|(1:93)|97))|134|6|7|(0)(0)|11|(0)|92|(1:93)|97|(1:(0))) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0105: MOVE (r4 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:120:0x0105 */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Type inference failed for: r32v0, types: [com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Object, com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState] */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkTotalInternal(Continuation<? super Unit> continuation) {
        InstrumentTradingViewModel$checkTotalInternal$1 instrumentTradingViewModel$checkTotalInternal$1;
        ?? r4;
        MutableStateFlow<TradingInstrumentBaseConfig> mutableStateFlow;
        TradingInstrumentBaseConfig value;
        PortfolioDefinition portfolioDefinition;
        TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState;
        InstrumentAlertErrorTypeUI.NoFunds noFunds;
        TradingRouting.Review review;
        TrackableEvent.ShareInvestingSetUpLimitOrder shareInvestingSetUpLimitOrder;
        TradingInstrumentBaseConfig value2;
        TradingEstimateUIModel tradingEstimateUIModel;
        PortfolioDefinition portfolioDefinition2;
        InstrumentTradingViewModel instrumentTradingViewModel;
        Either either;
        Either either2;
        TradingAmountEntity tradingAmountEntity;
        InstrumentTradingViewModel instrumentTradingViewModel2;
        TradingEstimateUIModel tradingEstimateUIModel2;
        Either either3;
        int i;
        int i2;
        int i3;
        Either either4;
        Either either5;
        TradingAmountEntity tradingAmountEntity2;
        InstrumentTradingViewModel instrumentTradingViewModel3;
        TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState2;
        InstrumentTradingViewModel instrumentTradingViewModel4;
        TradingEstimateUIModel tradingEstimateUIModel3;
        Object obj;
        if (continuation instanceof InstrumentTradingViewModel$checkTotalInternal$1) {
            instrumentTradingViewModel$checkTotalInternal$1 = (InstrumentTradingViewModel$checkTotalInternal$1) continuation;
            if ((instrumentTradingViewModel$checkTotalInternal$1.label & Integer.MIN_VALUE) != 0) {
                instrumentTradingViewModel$checkTotalInternal$1.label -= Integer.MIN_VALUE;
                Object obj2 = instrumentTradingViewModel$checkTotalInternal$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                r4 = instrumentTradingViewModel$checkTotalInternal$1.label;
                ?? r5 = 5;
                if (r4 != 0) {
                    ResultKt.throwOnFailure(obj2);
                    TradingEstimateUIModel value3 = this.tradingEstimateUIFlow.getValue();
                    if (value3 == null) {
                        return Unit.INSTANCE;
                    }
                    MutableStateFlow<TradingInstrumentBaseConfig> mutableStateFlow2 = this._stockDetailUIModelFlow;
                    do {
                        value2 = mutableStateFlow2.getValue();
                    } while (!mutableStateFlow2.compareAndSet(value2, TradingInstrumentBaseConfig.copy$default(value2, true, null, null, null, null, null, null, false, 254, null)));
                    UserDataSource userDataSource = this.userDataSource;
                    String str = this.portfolioId;
                    instrumentTradingViewModel$checkTotalInternal$1.L$0 = value3;
                    instrumentTradingViewModel$checkTotalInternal$1.label = 1;
                    Object portfolioDetail = userDataSource.getPortfolioDetail(str, instrumentTradingViewModel$checkTotalInternal$1);
                    if (portfolioDetail != coroutine_suspended) {
                        tradingEstimateUIModel = value3;
                        obj2 = portfolioDetail;
                    }
                    return coroutine_suspended;
                }
                if (r4 != 1) {
                    try {
                    } catch (Throwable unused) {
                        r4 = obj;
                        r5 = portfolioDefinition2;
                        Log.e(TAG, "fail while checking the total");
                        tradingOrderTypeConfigUIState = r4;
                        portfolioDefinition = r5;
                        BigDecimal calculateEstimatedTotalCost = calculateEstimatedTotalCost();
                        if (!INSTANCE.getSkipCashAvailability(tradingOrderTypeConfigUIState.getSelectedType())) {
                        }
                        noFunds = null;
                        if (noFunds == null) {
                        }
                        mutableStateFlow = this._stockDetailUIModelFlow;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, TradingInstrumentBaseConfig.copy$default(value, false, null, null, null, null, null, null, false, 254, null)));
                        return Unit.INSTANCE;
                    }
                    if (r4 != 2) {
                        if (r4 == 3) {
                            int i4 = instrumentTradingViewModel$checkTotalInternal$1.I$2;
                            int i5 = instrumentTradingViewModel$checkTotalInternal$1.I$1;
                            i = instrumentTradingViewModel$checkTotalInternal$1.I$0;
                            instrumentTradingViewModel3 = (InstrumentTradingViewModel) instrumentTradingViewModel$checkTotalInternal$1.L$7;
                            TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState3 = (TradingOrderTypeConfigUIState) instrumentTradingViewModel$checkTotalInternal$1.L$6;
                            tradingAmountEntity2 = (TradingAmountEntity) instrumentTradingViewModel$checkTotalInternal$1.L$5;
                            portfolioDefinition2 = (PortfolioDefinition) instrumentTradingViewModel$checkTotalInternal$1.L$4;
                            either5 = (Either) instrumentTradingViewModel$checkTotalInternal$1.L$3;
                            either2 = (Either) instrumentTradingViewModel$checkTotalInternal$1.L$2;
                            either4 = (Either) instrumentTradingViewModel$checkTotalInternal$1.L$1;
                            TradingEstimateUIModel tradingEstimateUIModel4 = (TradingEstimateUIModel) instrumentTradingViewModel$checkTotalInternal$1.L$0;
                            ResultKt.throwOnFailure(obj2);
                            i3 = i4;
                            tradingOrderTypeConfigUIState2 = tradingOrderTypeConfigUIState3;
                            tradingEstimateUIModel2 = tradingEstimateUIModel4;
                            i2 = i5;
                            Either either6 = either5;
                            tradingAmountEntity = tradingAmountEntity2;
                            instrumentTradingViewModel3.instrumentTaxes = (List) ((Either) obj2).getOrNull();
                            TradingRepository tradingRepository = this.tradingRepository;
                            String str2 = this.portfolioId;
                            instrumentTradingViewModel$checkTotalInternal$1.L$0 = SpillingKt.nullOutSpilledVariable(tradingEstimateUIModel2);
                            instrumentTradingViewModel$checkTotalInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(either4);
                            instrumentTradingViewModel$checkTotalInternal$1.L$2 = either2;
                            instrumentTradingViewModel$checkTotalInternal$1.L$3 = SpillingKt.nullOutSpilledVariable(either6);
                            instrumentTradingViewModel$checkTotalInternal$1.L$4 = portfolioDefinition2;
                            instrumentTradingViewModel$checkTotalInternal$1.L$5 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity);
                            instrumentTradingViewModel$checkTotalInternal$1.L$6 = tradingOrderTypeConfigUIState2;
                            instrumentTradingViewModel$checkTotalInternal$1.L$7 = this;
                            instrumentTradingViewModel$checkTotalInternal$1.I$0 = i;
                            instrumentTradingViewModel$checkTotalInternal$1.I$1 = i2;
                            instrumentTradingViewModel$checkTotalInternal$1.I$2 = i3;
                            instrumentTradingViewModel$checkTotalInternal$1.label = 4;
                            obj2 = InstrumentTradingViewModelKt.access$getActiveRecurringPlanDayOfMonth(tradingRepository, str2, instrumentTradingViewModel$checkTotalInternal$1);
                            if (obj2 != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            instrumentTradingViewModel2 = this;
                            either3 = either4;
                            either = either6;
                            r4 = tradingOrderTypeConfigUIState2;
                            instrumentTradingViewModel2.recurringOrderDayOfMonth = (Either) obj2;
                            TradingEstimateUIModel value4 = this.tradingEstimateUIFlow.getValue();
                            instrumentTradingViewModel$checkTotalInternal$1.L$0 = SpillingKt.nullOutSpilledVariable(tradingEstimateUIModel2);
                            instrumentTradingViewModel$checkTotalInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(either3);
                            instrumentTradingViewModel$checkTotalInternal$1.L$2 = either2;
                            instrumentTradingViewModel$checkTotalInternal$1.L$3 = SpillingKt.nullOutSpilledVariable(either);
                            instrumentTradingViewModel$checkTotalInternal$1.L$4 = portfolioDefinition2;
                            instrumentTradingViewModel$checkTotalInternal$1.L$5 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity);
                            instrumentTradingViewModel$checkTotalInternal$1.L$6 = r4;
                            instrumentTradingViewModel$checkTotalInternal$1.L$7 = this;
                            instrumentTradingViewModel$checkTotalInternal$1.I$0 = i;
                            instrumentTradingViewModel$checkTotalInternal$1.I$1 = i2;
                            instrumentTradingViewModel$checkTotalInternal$1.I$2 = i3;
                            instrumentTradingViewModel$checkTotalInternal$1.label = 5;
                            obj2 = getVolatilityReserved(value4, r4, instrumentTradingViewModel$checkTotalInternal$1);
                            if (obj2 != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        }
                        if (r4 == 4) {
                            int i6 = instrumentTradingViewModel$checkTotalInternal$1.I$2;
                            i2 = instrumentTradingViewModel$checkTotalInternal$1.I$1;
                            i = instrumentTradingViewModel$checkTotalInternal$1.I$0;
                            instrumentTradingViewModel2 = (InstrumentTradingViewModel) instrumentTradingViewModel$checkTotalInternal$1.L$7;
                            TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState4 = (TradingOrderTypeConfigUIState) instrumentTradingViewModel$checkTotalInternal$1.L$6;
                            tradingAmountEntity = (TradingAmountEntity) instrumentTradingViewModel$checkTotalInternal$1.L$5;
                            PortfolioDefinition portfolioDefinition3 = (PortfolioDefinition) instrumentTradingViewModel$checkTotalInternal$1.L$4;
                            either = (Either) instrumentTradingViewModel$checkTotalInternal$1.L$3;
                            Either either7 = (Either) instrumentTradingViewModel$checkTotalInternal$1.L$2;
                            either3 = (Either) instrumentTradingViewModel$checkTotalInternal$1.L$1;
                            tradingEstimateUIModel2 = (TradingEstimateUIModel) instrumentTradingViewModel$checkTotalInternal$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj2);
                                i3 = i6;
                                r4 = tradingOrderTypeConfigUIState4;
                                portfolioDefinition2 = portfolioDefinition3;
                                either2 = either7;
                                instrumentTradingViewModel2.recurringOrderDayOfMonth = (Either) obj2;
                                TradingEstimateUIModel value42 = this.tradingEstimateUIFlow.getValue();
                                instrumentTradingViewModel$checkTotalInternal$1.L$0 = SpillingKt.nullOutSpilledVariable(tradingEstimateUIModel2);
                                instrumentTradingViewModel$checkTotalInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(either3);
                                instrumentTradingViewModel$checkTotalInternal$1.L$2 = either2;
                                instrumentTradingViewModel$checkTotalInternal$1.L$3 = SpillingKt.nullOutSpilledVariable(either);
                                instrumentTradingViewModel$checkTotalInternal$1.L$4 = portfolioDefinition2;
                                instrumentTradingViewModel$checkTotalInternal$1.L$5 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity);
                                instrumentTradingViewModel$checkTotalInternal$1.L$6 = r4;
                                instrumentTradingViewModel$checkTotalInternal$1.L$7 = this;
                                instrumentTradingViewModel$checkTotalInternal$1.I$0 = i;
                                instrumentTradingViewModel$checkTotalInternal$1.I$1 = i2;
                                instrumentTradingViewModel$checkTotalInternal$1.I$2 = i3;
                                instrumentTradingViewModel$checkTotalInternal$1.label = 5;
                                obj2 = getVolatilityReserved(value42, r4, instrumentTradingViewModel$checkTotalInternal$1);
                            } catch (Throwable unused2) {
                                r4 = tradingOrderTypeConfigUIState4;
                                r5 = portfolioDefinition3;
                                Log.e(TAG, "fail while checking the total");
                                tradingOrderTypeConfigUIState = r4;
                                portfolioDefinition = r5;
                                BigDecimal calculateEstimatedTotalCost2 = calculateEstimatedTotalCost();
                                if (!INSTANCE.getSkipCashAvailability(tradingOrderTypeConfigUIState.getSelectedType())) {
                                }
                                noFunds = null;
                                if (noFunds == null) {
                                }
                                mutableStateFlow = this._stockDetailUIModelFlow;
                                do {
                                    value = mutableStateFlow.getValue();
                                } while (!mutableStateFlow.compareAndSet(value, TradingInstrumentBaseConfig.copy$default(value, false, null, null, null, null, null, null, false, 254, null)));
                                return Unit.INSTANCE;
                            }
                            if (obj2 != coroutine_suspended) {
                                instrumentTradingViewModel = this;
                                r5 = portfolioDefinition2;
                                r4 = r4;
                                instrumentTradingViewModel.volatilityReserve = (BigDecimal) obj2;
                                tradingOrderTypeConfigUIState = r4;
                                portfolioDefinition = r5;
                                BigDecimal calculateEstimatedTotalCost22 = calculateEstimatedTotalCost();
                                if (!INSTANCE.getSkipCashAvailability(tradingOrderTypeConfigUIState.getSelectedType())) {
                                }
                                noFunds = null;
                                if (noFunds == null) {
                                }
                                mutableStateFlow = this._stockDetailUIModelFlow;
                                do {
                                    value = mutableStateFlow.getValue();
                                } while (!mutableStateFlow.compareAndSet(value, TradingInstrumentBaseConfig.copy$default(value, false, null, null, null, null, null, null, false, 254, null)));
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        }
                        if (r4 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i7 = instrumentTradingViewModel$checkTotalInternal$1.I$2;
                        int i8 = instrumentTradingViewModel$checkTotalInternal$1.I$1;
                        int i9 = instrumentTradingViewModel$checkTotalInternal$1.I$0;
                        instrumentTradingViewModel = (InstrumentTradingViewModel) instrumentTradingViewModel$checkTotalInternal$1.L$7;
                        TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState5 = (TradingOrderTypeConfigUIState) instrumentTradingViewModel$checkTotalInternal$1.L$6;
                        PortfolioDefinition portfolioDefinition4 = (PortfolioDefinition) instrumentTradingViewModel$checkTotalInternal$1.L$4;
                        ResultKt.throwOnFailure(obj2);
                        r4 = tradingOrderTypeConfigUIState5;
                        r5 = portfolioDefinition4;
                        instrumentTradingViewModel.volatilityReserve = (BigDecimal) obj2;
                        tradingOrderTypeConfigUIState = r4;
                        portfolioDefinition = r5;
                        BigDecimal calculateEstimatedTotalCost222 = calculateEstimatedTotalCost();
                        if (!INSTANCE.getSkipCashAvailability(tradingOrderTypeConfigUIState.getSelectedType())) {
                            if (this.type == InstrumentTradingFlowTypeUI.Buy && calculateEstimatedTotalCost222.compareTo(portfolioDefinition.getTradableCash()) > 0) {
                                noFunds = InstrumentAlertErrorTypeUI.NoFunds.INSTANCE;
                            } else if (this.type == InstrumentTradingFlowTypeUI.Sell && calculateEstimatedTotalCost222.compareTo(BigDecimal.ZERO) < 0 && calculateEstimatedTotalCost222.abs().compareTo(portfolioDefinition.getTradableCash()) > 0) {
                                noFunds = InstrumentAlertErrorTypeUI.NoFunds.INSTANCE;
                            }
                            if (noFunds == null) {
                                ChannelResult.m24457boximpl(this.mNavigateAlertErrorLiveData.mo9388trySendJP2dKIU(noFunds));
                            } else {
                                if (tradingOrderTypeConfigUIState.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) {
                                    Either<? extends MfErrorEntity, Integer> either8 = this.recurringOrderDayOfMonth;
                                    if (either8 != null) {
                                        if (either8 instanceof Either.Right) {
                                            review = ((Integer) ((Either.Right) either8).getValue()) == null ? new TradingRouting.RecurringSchedule(portfolioDefinition.getPortfolioType()) : new TradingRouting.Review(portfolioDefinition.getPortfolioType(), true);
                                        } else {
                                            if (!(either8 instanceof Either.Left)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                    }
                                    review = null;
                                } else {
                                    review = new TradingRouting.Review(portfolioDefinition.getPortfolioType(), false);
                                }
                                if (review != null) {
                                    Trackers trackers = this.trackers;
                                    TradingOrderTypeConfigUIState.Type selectedType = tradingOrderTypeConfigUIState.getSelectedType();
                                    if (selectedType instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) {
                                        shareInvestingSetUpLimitOrder = new TrackableEvent.ShareInvestingSetUpRecurringOrder();
                                    } else if (Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE)) {
                                        int i10 = WhenMappings.$EnumSwitchMapping$1[this._inputTypeFlow.getValue().ordinal()];
                                        if (i10 == 1) {
                                            shareInvestingSetUpLimitOrder = new TrackableEvent.ShareInvestingSetUpMarketOrderByQuantity();
                                        } else {
                                            if (i10 != 2) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            shareInvestingSetUpLimitOrder = new TrackableEvent.ShareInvestingSetUpMarketOrderByAmount();
                                        }
                                    } else {
                                        if (!Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        shareInvestingSetUpLimitOrder = new TrackableEvent.ShareInvestingSetUpLimitOrder();
                                    }
                                    trackers.trackEvent(shareInvestingSetUpLimitOrder);
                                    this.mNavigateLiveData.postValue(TuplesKt.to(review, null));
                                }
                            }
                            mutableStateFlow = this._stockDetailUIModelFlow;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, TradingInstrumentBaseConfig.copy$default(value, false, null, null, null, null, null, null, false, 254, null)));
                            return Unit.INSTANCE;
                        }
                        noFunds = null;
                        if (noFunds == null) {
                        }
                        mutableStateFlow = this._stockDetailUIModelFlow;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, TradingInstrumentBaseConfig.copy$default(value, false, null, null, null, null, null, null, false, 254, null)));
                        return Unit.INSTANCE;
                    }
                    int i11 = instrumentTradingViewModel$checkTotalInternal$1.I$2;
                    int i12 = instrumentTradingViewModel$checkTotalInternal$1.I$1;
                    int i13 = instrumentTradingViewModel$checkTotalInternal$1.I$0;
                    InstrumentTradingViewModel instrumentTradingViewModel5 = (InstrumentTradingViewModel) instrumentTradingViewModel$checkTotalInternal$1.L$7;
                    TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState6 = (TradingOrderTypeConfigUIState) instrumentTradingViewModel$checkTotalInternal$1.L$6;
                    tradingAmountEntity2 = (TradingAmountEntity) instrumentTradingViewModel$checkTotalInternal$1.L$5;
                    portfolioDefinition2 = (PortfolioDefinition) instrumentTradingViewModel$checkTotalInternal$1.L$4;
                    either5 = (Either) instrumentTradingViewModel$checkTotalInternal$1.L$3;
                    either2 = (Either) instrumentTradingViewModel$checkTotalInternal$1.L$2;
                    either4 = (Either) instrumentTradingViewModel$checkTotalInternal$1.L$1;
                    TradingEstimateUIModel tradingEstimateUIModel5 = (TradingEstimateUIModel) instrumentTradingViewModel$checkTotalInternal$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    i3 = i11;
                    r4 = tradingOrderTypeConfigUIState6;
                    instrumentTradingViewModel4 = instrumentTradingViewModel5;
                    tradingEstimateUIModel3 = tradingEstimateUIModel5;
                    i = i13;
                    i2 = i12;
                    try {
                        instrumentTradingViewModel4.marketFees = (EstimateFeesEntity) ((Either) obj2).getOrNull();
                        TradingRepository tradingRepository2 = this.tradingRepository;
                        InstrumentTaxesRequestEntity mapToInstrumentTaxesRequest = mapToInstrumentTaxesRequest(tradingAmountEntity2);
                        instrumentTradingViewModel$checkTotalInternal$1.L$0 = SpillingKt.nullOutSpilledVariable(tradingEstimateUIModel3);
                        instrumentTradingViewModel$checkTotalInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(either4);
                        instrumentTradingViewModel$checkTotalInternal$1.L$2 = either2;
                        instrumentTradingViewModel$checkTotalInternal$1.L$3 = SpillingKt.nullOutSpilledVariable(either5);
                        instrumentTradingViewModel$checkTotalInternal$1.L$4 = portfolioDefinition2;
                        instrumentTradingViewModel$checkTotalInternal$1.L$5 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity2);
                        instrumentTradingViewModel$checkTotalInternal$1.L$6 = r4;
                        instrumentTradingViewModel$checkTotalInternal$1.L$7 = this;
                        instrumentTradingViewModel$checkTotalInternal$1.I$0 = i;
                        instrumentTradingViewModel$checkTotalInternal$1.I$1 = i2;
                        instrumentTradingViewModel$checkTotalInternal$1.I$2 = i3;
                        instrumentTradingViewModel$checkTotalInternal$1.label = 3;
                        obj2 = tradingRepository2.calculateInstrumentTaxes(mapToInstrumentTaxesRequest, instrumentTradingViewModel$checkTotalInternal$1);
                        if (obj2 != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        tradingEstimateUIModel2 = tradingEstimateUIModel3;
                        instrumentTradingViewModel3 = this;
                        tradingOrderTypeConfigUIState2 = r4;
                        Either either62 = either5;
                        tradingAmountEntity = tradingAmountEntity2;
                        instrumentTradingViewModel3.instrumentTaxes = (List) ((Either) obj2).getOrNull();
                        TradingRepository tradingRepository3 = this.tradingRepository;
                        String str22 = this.portfolioId;
                        instrumentTradingViewModel$checkTotalInternal$1.L$0 = SpillingKt.nullOutSpilledVariable(tradingEstimateUIModel2);
                        instrumentTradingViewModel$checkTotalInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(either4);
                        instrumentTradingViewModel$checkTotalInternal$1.L$2 = either2;
                        instrumentTradingViewModel$checkTotalInternal$1.L$3 = SpillingKt.nullOutSpilledVariable(either62);
                        instrumentTradingViewModel$checkTotalInternal$1.L$4 = portfolioDefinition2;
                        instrumentTradingViewModel$checkTotalInternal$1.L$5 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity);
                        instrumentTradingViewModel$checkTotalInternal$1.L$6 = tradingOrderTypeConfigUIState2;
                        instrumentTradingViewModel$checkTotalInternal$1.L$7 = this;
                        instrumentTradingViewModel$checkTotalInternal$1.I$0 = i;
                        instrumentTradingViewModel$checkTotalInternal$1.I$1 = i2;
                        instrumentTradingViewModel$checkTotalInternal$1.I$2 = i3;
                        instrumentTradingViewModel$checkTotalInternal$1.label = 4;
                        obj2 = InstrumentTradingViewModelKt.access$getActiveRecurringPlanDayOfMonth(tradingRepository3, str22, instrumentTradingViewModel$checkTotalInternal$1);
                        if (obj2 != coroutine_suspended) {
                        }
                    } catch (Throwable unused3) {
                        r5 = portfolioDefinition2;
                        Log.e(TAG, "fail while checking the total");
                        tradingOrderTypeConfigUIState = r4;
                        portfolioDefinition = r5;
                        BigDecimal calculateEstimatedTotalCost2222 = calculateEstimatedTotalCost();
                        if (!INSTANCE.getSkipCashAvailability(tradingOrderTypeConfigUIState.getSelectedType())) {
                        }
                        noFunds = null;
                        if (noFunds == null) {
                        }
                        mutableStateFlow = this._stockDetailUIModelFlow;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, TradingInstrumentBaseConfig.copy$default(value, false, null, null, null, null, null, null, false, 254, null)));
                        return Unit.INSTANCE;
                    }
                } else {
                    TradingEstimateUIModel tradingEstimateUIModel6 = (TradingEstimateUIModel) instrumentTradingViewModel$checkTotalInternal$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    tradingEstimateUIModel = tradingEstimateUIModel6;
                }
                either5 = (Either) obj2;
                if (either5.isRight()) {
                    PortfolioDefinition portfolioDefinition5 = (PortfolioDefinition) ((Either.Right) either5).getValue();
                    tradingAmountEntity2 = TradingEstimateUIModel.INSTANCE.toTradingAmountEntity(tradingEstimateUIModel, false);
                    TradingOrderTypeConfigUIState value5 = this._orderTypeFlow.getValue();
                    GetInstrumentFeesUseCase getInstrumentFeesUseCase = this.getInstrumentFeesUseCase;
                    EstimateFeesRequestEntity mapToFeeRequest = mapToFeeRequest(tradingAmountEntity2);
                    instrumentTradingViewModel$checkTotalInternal$1.L$0 = SpillingKt.nullOutSpilledVariable(tradingEstimateUIModel);
                    instrumentTradingViewModel$checkTotalInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(either5);
                    instrumentTradingViewModel$checkTotalInternal$1.L$2 = either5;
                    instrumentTradingViewModel$checkTotalInternal$1.L$3 = SpillingKt.nullOutSpilledVariable(either5);
                    instrumentTradingViewModel$checkTotalInternal$1.L$4 = portfolioDefinition5;
                    instrumentTradingViewModel$checkTotalInternal$1.L$5 = tradingAmountEntity2;
                    instrumentTradingViewModel$checkTotalInternal$1.L$6 = value5;
                    instrumentTradingViewModel$checkTotalInternal$1.L$7 = this;
                    instrumentTradingViewModel$checkTotalInternal$1.I$0 = 0;
                    instrumentTradingViewModel$checkTotalInternal$1.I$1 = 0;
                    instrumentTradingViewModel$checkTotalInternal$1.I$2 = 0;
                    instrumentTradingViewModel$checkTotalInternal$1.label = 2;
                    obj2 = getInstrumentFeesUseCase.execute2(mapToFeeRequest, (Continuation<? super Either<? extends MfErrorEntity, EstimateFeesEntity>>) instrumentTradingViewModel$checkTotalInternal$1);
                    if (obj2 != coroutine_suspended) {
                        instrumentTradingViewModel4 = this;
                        portfolioDefinition2 = portfolioDefinition5;
                        tradingEstimateUIModel3 = tradingEstimateUIModel;
                        either2 = either5;
                        either4 = either2;
                        i3 = 0;
                        i2 = 0;
                        i = 0;
                        r4 = value5;
                        instrumentTradingViewModel4.marketFees = (EstimateFeesEntity) ((Either) obj2).getOrNull();
                        TradingRepository tradingRepository22 = this.tradingRepository;
                        InstrumentTaxesRequestEntity mapToInstrumentTaxesRequest2 = mapToInstrumentTaxesRequest(tradingAmountEntity2);
                        instrumentTradingViewModel$checkTotalInternal$1.L$0 = SpillingKt.nullOutSpilledVariable(tradingEstimateUIModel3);
                        instrumentTradingViewModel$checkTotalInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(either4);
                        instrumentTradingViewModel$checkTotalInternal$1.L$2 = either2;
                        instrumentTradingViewModel$checkTotalInternal$1.L$3 = SpillingKt.nullOutSpilledVariable(either5);
                        instrumentTradingViewModel$checkTotalInternal$1.L$4 = portfolioDefinition2;
                        instrumentTradingViewModel$checkTotalInternal$1.L$5 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity2);
                        instrumentTradingViewModel$checkTotalInternal$1.L$6 = r4;
                        instrumentTradingViewModel$checkTotalInternal$1.L$7 = this;
                        instrumentTradingViewModel$checkTotalInternal$1.I$0 = i;
                        instrumentTradingViewModel$checkTotalInternal$1.I$1 = i2;
                        instrumentTradingViewModel$checkTotalInternal$1.I$2 = i3;
                        instrumentTradingViewModel$checkTotalInternal$1.label = 3;
                        obj2 = tradingRepository22.calculateInstrumentTaxes(mapToInstrumentTaxesRequest2, instrumentTradingViewModel$checkTotalInternal$1);
                        if (obj2 != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                mutableStateFlow = this._stockDetailUIModelFlow;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, TradingInstrumentBaseConfig.copy$default(value, false, null, null, null, null, null, null, false, 254, null)));
                return Unit.INSTANCE;
            }
        }
        instrumentTradingViewModel$checkTotalInternal$1 = new InstrumentTradingViewModel$checkTotalInternal$1(this, continuation);
        Object obj22 = instrumentTradingViewModel$checkTotalInternal$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r4 = instrumentTradingViewModel$checkTotalInternal$1.label;
        ?? r52 = 5;
        if (r4 != 0) {
        }
        either5 = (Either) obj22;
        if (either5.isRight()) {
        }
        mutableStateFlow = this._stockDetailUIModelFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, TradingInstrumentBaseConfig.copy$default(value, false, null, null, null, null, null, null, false, 254, null)));
        return Unit.INSTANCE;
    }

    public final TradingReviewUIModel getListItemReview(InstrumentHeaderViewMode mode) {
        String str;
        String m15470xb303d8d8;
        String str2;
        BigDecimal bigDecimal;
        BigDecimal estimatePortfolioTotal;
        String m15480getPortfolioAssetsInstrumentTradingReviewTotalAmountJxLJQgU;
        BigDecimal bigDecimal2;
        VolatilityReserveUIModel estimatedVolatilityReserve;
        TradingFeesEntity tradingFeeAmount;
        String formatFxRate;
        String m15461getPortfolioAssetsInstrumentTradingReviewNOfSharesJxLJQgU;
        TradingInfoModalUIModel.EstimatedQuantity estimatedQuantity;
        BigDecimal quantity;
        BigDecimal quantity2;
        Either<? extends MfErrorEntity, Integer> either;
        Intrinsics.checkNotNullParameter(mode, "mode");
        TradingEstimateUIModel value = this.tradingEstimateUIFlow.getValue();
        TradingOrderTypeConfigUIState value2 = getOrderTypeFlow().getValue();
        Integer orNull = (!(value2.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) || (either = this.recurringOrderDayOfMonth) == null) ? null : either.getOrNull();
        String markdown = this.promoFreeCashbackMapper.getMarkdown(this.promoFreeFees.getValue(), getInstrumentId(), value2.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder);
        if (this.type != InstrumentTradingFlowTypeUI.Buy) {
            markdown = null;
        }
        List createListBuilder = CollectionsKt.createListBuilder();
        String nameStock = getStockDetailUIModel().getNameStock();
        String iconUrl = getStockDetailUIModel().getIconUrl();
        int iconPlaceholderRes = getStockDetailUIModel().getIconPlaceholderRes();
        int i = WhenMappings.$EnumSwitchMapping$4[mode.ordinal()];
        if (i == 1) {
            str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15315getPortfolioAssetsInstrumentTradingLatestPriceJxLJQgU(), new MfSParam[0]) + StringUtils.SPACE + getStockDetailUIModel().getLatestPriceFormatted();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            DetailedInstrumentEntity detailedInstrumentEntity = getDetailedInstrumentEntity();
            if (detailedInstrumentEntity != null) {
                str = InstrumentUtils.INSTANCE.getAssetTypeDescription(detailedInstrumentEntity) + " • " + detailedInstrumentEntity.getIsin();
            } else {
                str = null;
            }
        }
        createListBuilder.add(new OrderItemUIModel.TicketInfo(nameStock, str, iconUrl, iconPlaceholderRes));
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15376getPortfolioAssetsInstrumentTradingOrderTypeJxLJQgU(), new MfSParam[0]);
        MfS.Companion companion = MfS.INSTANCE;
        TradingOrderTypeConfigUIState.Type selectedType = value2.getSelectedType();
        if (Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE)) {
            m15470xb303d8d8 = MfSSmithersKey.INSTANCE.m15469getPortfolioAssetsInstrumentTradingReviewOrderTypeMarketJxLJQgU();
        } else if (Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE)) {
            m15470xb303d8d8 = MfSSmithersKey.INSTANCE.m15468getPortfolioAssetsInstrumentTradingReviewOrderTypeLimitJxLJQgU();
        } else {
            if (!(selectedType instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder)) {
                throw new NoWhenBranchMatchedException();
            }
            m15470xb303d8d8 = MfSSmithersKey.INSTANCE.m15470xb303d8d8();
        }
        createListBuilder.add(new OrderItemUIModel.ItemInfo(m12700smithersCeaDx_A, null, companion.m12700smithersCeaDx_A(m15470xb303d8d8, new MfSParam[0]), null, null, null, 58, null));
        if (Intrinsics.areEqual(value2.getSelectedType(), TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE)) {
            createListBuilder.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15458getPortfolioAssetsInstrumentTradingReviewLimitPriceJxLJQgU(), new MfSParam[0]), null, InstrumentUtils.formatInstrumentPrice$default(InstrumentUtils.INSTANCE, getLimitPriceFlow().getValue(), getStockDetailUIModel().getAssetType(), null, 4, null), null, null, null, 58, null));
        }
        if (orNull != null) {
            createListBuilder.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15475x25f13594(), new MfSParam[0]), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15476x6c574fe5(), new MfSParam[0]), null, null, null, 58, null));
            String formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(InstantExtKt.toDateWithDefaultTimeZone(this.recurringOrderFirstExecutionDateUseCase.invoke(orNull.intValue())));
            if (formatDateMedium != null) {
                Boolean.valueOf(createListBuilder.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15477xa3a6c368(), new MfSParam[0]), null, formatDateMedium, null, null, null, 58, null)));
            }
        }
        DetailedInstrumentEntity detailedInstrumentEntity2 = getDetailedInstrumentEntity();
        if ((detailedInstrumentEntity2 != null ? detailedInstrumentEntity2.getAssetType() : null) == AssetTypeEntity.BOND) {
            createListBuilder.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15467getPortfolioAssetsInstrumentTradingReviewNominalValueJxLJQgU(), new MfSParam[0]), null, InstrumentUtilsKt.parseWithFractional(Double.valueOf((value == null || (quantity2 = value.getQuantity()) == null) ? 0.0d : quantity2.doubleValue()), fractional()), null, null, null, 58, null));
        }
        DetailedInstrumentEntity detailedInstrumentEntity3 = getDetailedInstrumentEntity();
        if ((detailedInstrumentEntity3 != null ? detailedInstrumentEntity3.getAssetType() : null) != AssetTypeEntity.BOND) {
            int i2 = WhenMappings.$EnumSwitchMapping$1[this._inputTypeFlow.getValue().ordinal()];
            if (i2 == 1) {
                if (fractional() > 0) {
                    m15461getPortfolioAssetsInstrumentTradingReviewNOfSharesJxLJQgU = MfSSmithersKey.INSTANCE.m15465getPortfolioAssetsInstrumentTradingReviewNOfSharesUnitsJxLJQgU();
                } else {
                    m15461getPortfolioAssetsInstrumentTradingReviewNOfSharesJxLJQgU = MfSSmithersKey.INSTANCE.m15461getPortfolioAssetsInstrumentTradingReviewNOfSharesJxLJQgU();
                }
                Unit unit = Unit.INSTANCE;
                estimatedQuantity = null;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                if (fractional() > 0) {
                    m15461getPortfolioAssetsInstrumentTradingReviewNOfSharesJxLJQgU = MfSSmithersKey.INSTANCE.m15466xe6c02a4f();
                } else {
                    m15461getPortfolioAssetsInstrumentTradingReviewNOfSharesJxLJQgU = MfSSmithersKey.INSTANCE.m15462xdb799346();
                }
                TradingInfoModalUIModel.EstimatedQuantity estimatedQuantity2 = TradingInfoModalUIModel.EstimatedQuantity.INSTANCE;
                if ((value != null ? value.getEstimatedVolatilityReserve() : null) == null) {
                    estimatedQuantity2 = null;
                }
                estimatedQuantity = estimatedQuantity2;
                Unit unit2 = Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(value2.getSelectedType(), TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE)) {
                createListBuilder.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15455getPortfolioAssetsInstrumentTradingReviewExpiryJxLJQgU(), new MfSParam[0]), null, getOrderExpiryConfigFlow().getValue().getLabel(), null, null, null, 58, null));
            }
            TradingInfoModalUIModel.EstimatedQuantity estimatedQuantity3 = estimatedQuantity;
            createListBuilder.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(m15461getPortfolioAssetsInstrumentTradingReviewNOfSharesJxLJQgU, new MfSParam[0]), estimatedQuantity3 != null ? new OrderItemUIModel.InfoContent.Action(estimatedQuantity3.getTitle(), estimatedQuantity3.getDescription(), estimatedQuantity3.getButtonTitle()) : null, InstrumentUtilsKt.parseWithFractional(Double.valueOf((value == null || (quantity = value.getQuantity()) == null) ? 0.0d : quantity.doubleValue()), fractional()), null, null, null, 56, null));
        }
        if (value instanceof TradingEstimateUIModel.Bond) {
            TradingEstimateUIModel.Bond bond = (TradingEstimateUIModel.Bond) value;
            createListBuilder.add(new OrderItemUIModel.ItemInfo(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15449getPortfolioAssetsInstrumentTradingReviewBondAmountJxLJQgU(), new MfSParam[0]), null, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bond.getBondAmount(), false, null, 6, null), null, null, null, 58, null));
            createListBuilder.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15447getPortfolioAssetsInstrumentTradingReviewAccruedInterestJxLJQgU(), new MfSParam[0]), new OrderItemUIModel.InfoContent.Action(TradingInfoModalUIModel.AccruedInterest.INSTANCE.getTitle(), TradingInfoModalUIModel.AccruedInterest.INSTANCE.getDescription(), TradingInfoModalUIModel.AccruedInterest.INSTANCE.getButtonTitle()), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bond.getAccruedInterestAmount(), false, null, 6, null), null, null, null, 56, null));
        } else if (!(value2.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder)) {
            MfS.Companion companion2 = MfS.INSTANCE;
            String m15448getPortfolioAssetsInstrumentTradingReviewAmountJxLJQgU = MfSSmithersKey.INSTANCE.m15448getPortfolioAssetsInstrumentTradingReviewAmountJxLJQgU();
            MfSParam[] mfSParamArr = new MfSParam[2];
            mfSParamArr[0] = new MfSParam(MfSParam.Key.Value.INSTANCE, estimatedQuantityFormatted());
            MfSParam.Key.Price price = MfSParam.Key.Price.INSTANCE;
            InstrumentUtils instrumentUtils = InstrumentUtils.INSTANCE;
            BigDecimal basePrice = basePrice();
            AssetTypeEntity assetType = getStockDetailUIModel().getAssetType();
            DetailedInstrumentEntity detailedInstrumentEntity4 = getDetailedInstrumentEntity();
            mfSParamArr[1] = new MfSParam(price, instrumentUtils.formatInstrumentPrice(basePrice, assetType, detailedInstrumentEntity4 != null ? detailedInstrumentEntity4.getCurrency() : null));
            String m12700smithersCeaDx_A2 = companion2.m12700smithersCeaDx_A(m15448getPortfolioAssetsInstrumentTradingReviewAmountJxLJQgU, mfSParamArr);
            if (value == null || (estimatePortfolioTotal = value.estimatePortfolioTotal()) == null) {
                str2 = null;
            } else {
                str2 = "~" + MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, estimatePortfolioTotal, false, null, 6, null);
            }
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            if (value == null || (bigDecimal = value.getEstimatedTotal()) == null) {
                bigDecimal = BigDecimal.ZERO;
            }
            BigDecimal bigDecimal3 = bigDecimal;
            DetailedInstrumentEntity detailedInstrumentEntity5 = getDetailedInstrumentEntity();
            createListBuilder.add(new OrderItemUIModel.ItemInfo(m12700smithersCeaDx_A2, null, MfStringUtils.formatAmount$default(mfStringUtils, bigDecimal3, false, detailedInstrumentEntity5 != null ? detailedInstrumentEntity5.getCurrency() : null, 2, null), str2, null, null, 50, null));
        }
        BigDecimal instrumentTaxesTotalAmount = instrumentTaxesTotalAmount();
        if (instrumentTaxesTotalAmount != null) {
            BigDecimal bigDecimal4 = instrumentTaxesTotalAmount.signum() != 0 ? instrumentTaxesTotalAmount : null;
            if (bigDecimal4 != null) {
                Boolean.valueOf(createListBuilder.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13981getInstrumentOrderBondWithholdingTaxJxLJQgU(), new MfSParam[0]), new OrderItemUIModel.InfoContent.Action(TradingInfoModalUIModel.WithholdingTax.INSTANCE.getTitle(), TradingInfoModalUIModel.WithholdingTax.INSTANCE.getDescription(), TradingInfoModalUIModel.WithholdingTax.INSTANCE.getButtonTitle()), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal4, false, null, 6, null), null, null, null, 56, null)));
            }
        }
        Double fxRate = this._stockDetailUIModelFlow.getValue().getFxRate();
        if (fxRate != null && (formatFxRate = MfStringUtils.INSTANCE.formatFxRate(this._stockDetailUIModelFlow.getValue().getInstrument().getCurrency(), I18n.INSTANCE.getCurrencyCode(I18n.INSTANCE.getPlatformData()), new BigDecimal(String.valueOf(fxRate.doubleValue())))) != null) {
            Boolean.valueOf(createListBuilder.add(new OrderItemUIModel.ItemInfo(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14000getInstrumentOrderFxRateEstJxLJQgU(), new MfSParam[0]), null, formatFxRate, null, null, null, 58, null)));
        }
        List<TradingBreakdownItemUIModel> taxation = taxation();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(taxation, 10));
        Iterator<T> it = taxation.iterator();
        while (it.hasNext()) {
            arrayList.add(mapToUiElement((TradingBreakdownItemUIModel) it.next()));
        }
        createListBuilder.addAll(arrayList);
        EstimateFeesEntity estimateFeesEntity = this.marketFees;
        if (estimateFeesEntity != null && (tradingFeeAmount = estimateFeesEntity.getTradingFeeAmount()) != null) {
            boolean z = markdown != null;
            if (tradingFeeAmount.getAmount().signum() != 0 || z) {
                TradingBreakdownItemUIModel mapFromTradingFees = TradingBreakdownItemUIModelCommonMappers.INSTANCE.mapFromTradingFees(tradingFeeAmount, z);
                String description = mapFromTradingFees.getDescription();
                TradingBreakdownItemUIModel.InfoAction infoAction = mapFromTradingFees.getInfoAction();
                createListBuilder.add(new OrderItemUIModel.ItemInfo(description, infoAction != null ? toInfoContent(infoAction) : null, mapFromTradingFees.getValue(), null, null, mapFromTradingFees.getDescriptionStyle().getBold() ? OrderItemStyle.Bold.INSTANCE : new OrderItemStyle.Normal(false, 1, null), 24, null));
            }
            Unit unit3 = Unit.INSTANCE;
            Unit unit4 = Unit.INSTANCE;
        }
        createListBuilder.add(OrderItemUIModel.Divider.INSTANCE);
        MfS.Companion companion3 = MfS.INSTANCE;
        if (this.type == InstrumentTradingFlowTypeUI.Buy) {
            m15480getPortfolioAssetsInstrumentTradingReviewTotalAmountJxLJQgU = MfSSmithersKey.INSTANCE.m15481getPortfolioAssetsInstrumentTradingReviewTotalCostJxLJQgU();
        } else {
            m15480getPortfolioAssetsInstrumentTradingReviewTotalAmountJxLJQgU = MfSSmithersKey.INSTANCE.m15480getPortfolioAssetsInstrumentTradingReviewTotalAmountJxLJQgU();
        }
        createListBuilder.add(new OrderItemUIModel.ItemInfo(companion3.m12700smithersCeaDx_A(m15480getPortfolioAssetsInstrumentTradingReviewTotalAmountJxLJQgU, new MfSParam[0]), null, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, calculateEstimatedTotalCost(), false, null, 6, null), null, null, OrderItemStyle.Bold.INSTANCE, 26, null));
        BigDecimal bigDecimal5 = this.volatilityReserve;
        if (bigDecimal5 != null) {
            if (bigDecimal5.compareTo(BigDecimal.ZERO) > 0) {
                if (value == null || (estimatedVolatilityReserve = value.getEstimatedVolatilityReserve()) == null || (bigDecimal2 = estimatedVolatilityReserve.getAdjustmentPercentage()) == null) {
                    bigDecimal2 = BigDecimal.ZERO;
                }
                Intrinsics.checkNotNull(bigDecimal2);
                TradingInfoModalUIModel.VolatilityReserve volatilityReserve = new TradingInfoModalUIModel.VolatilityReserve(bigDecimal2);
                createListBuilder.add(new OrderItemUIModel.ItemInfo(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15497xc1a67179(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, bigDecimal2, false, 2, null))), new OrderItemUIModel.InfoContent.Action(volatilityReserve.getTitle(), volatilityReserve.getDescription(), volatilityReserve.getButtonTitle()), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal5, false, null, 6, null), null, null, null, 56, null));
            }
            Unit unit5 = Unit.INSTANCE;
            Unit unit6 = Unit.INSTANCE;
        }
        List build = CollectionsKt.build(createListBuilder);
        List createListBuilder2 = CollectionsKt.createListBuilder();
        if (markdown != null) {
            createListBuilder2.add(markdown);
        }
        if (getStockDetailUIModel().getAssetType() == AssetTypeEntity.MUTUAL_FUND) {
            createListBuilder2.add(mutualFundsInfo());
        }
        List build2 = CollectionsKt.build(createListBuilder2);
        if (build2.isEmpty()) {
            build2 = null;
        }
        return new TradingReviewUIModel(build, build2 != null ? CollectionsKt.joinToString$default(build2, "\n\n", null, null, 0, null, null, 62, null) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BigDecimal getFxRate() {
        Double fxRate = this._stockDetailUIModelFlow.getValue().getFxRate();
        if (fxRate != null) {
            return new BigDecimal(String.valueOf(fxRate.doubleValue()));
        }
        return null;
    }

    private final OrderItemUIModel mapToUiElement(TradingBreakdownItemUIModel tradingBreakdownItemUIModel) {
        OrderItemUIModel.InfoContent infoContent;
        DefaultConstructorMarker defaultConstructorMarker;
        String description = tradingBreakdownItemUIModel.getDescription();
        TradingBreakdownItemUIModel.InfoAction infoAction = tradingBreakdownItemUIModel.getInfoAction();
        if (infoAction != null) {
            infoContent = toInfoContent(infoAction);
            defaultConstructorMarker = null;
        } else {
            infoContent = null;
            defaultConstructorMarker = null;
        }
        return new OrderItemUIModel.ItemInfo(description, infoContent, tradingBreakdownItemUIModel.getValue(), null, null, tradingBreakdownItemUIModel.getDescriptionStyle().getBold() ? OrderItemStyle.Bold.INSTANCE : new OrderItemStyle.Normal(false, 1, defaultConstructorMarker), 24, null);
    }

    private final <T> OrderItemUIModel.InfoContent toInfoContent(TradingBreakdownItemUIModel.InfoAction<? extends T> infoAction) {
        if (infoAction instanceof TradingBreakdownItemUIModel.InfoAction.Custom) {
            return new OrderItemUIModel.InfoContent.Custom(((TradingBreakdownItemUIModel.InfoAction.Custom) infoAction).getAction());
        }
        if (!(infoAction instanceof TradingBreakdownItemUIModel.InfoAction.InfoModal)) {
            throw new NoWhenBranchMatchedException();
        }
        TradingBreakdownItemUIModel.InfoAction.InfoModal infoModal = (TradingBreakdownItemUIModel.InfoAction.InfoModal) infoAction;
        return new OrderItemUIModel.InfoContent.Action(infoModal.m19529unboximpl().getTitle(), infoModal.m19529unboximpl().getDescription(), infoModal.m19529unboximpl().getButtonTitle());
    }

    public final void saveExpiryConfig(OrderExpiryConfigModel type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this._orderExpiryConfigFlow.tryEmit(type);
    }

    public final void sendOrder() {
        TradingEstimateUIModel value = this.tradingEstimateUIFlow.getValue();
        if (!this.sendOrderEnabledFlow.getValue().booleanValue() || value == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InstrumentTradingViewModel$sendOrder$1(this, value, getOrderTypeFlow().getValue().getSelectedType(), null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendRegularOrder(TradingAmountEntity tradingAmountEntity, Continuation<? super Unit> continuation) {
        InstrumentTradingViewModel$sendRegularOrder$1 instrumentTradingViewModel$sendRegularOrder$1;
        int i;
        Either either;
        if (continuation instanceof InstrumentTradingViewModel$sendRegularOrder$1) {
            instrumentTradingViewModel$sendRegularOrder$1 = (InstrumentTradingViewModel$sendRegularOrder$1) continuation;
            if ((instrumentTradingViewModel$sendRegularOrder$1.label & Integer.MIN_VALUE) != 0) {
                instrumentTradingViewModel$sendRegularOrder$1.label -= Integer.MIN_VALUE;
                Object obj = instrumentTradingViewModel$sendRegularOrder$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentTradingViewModel$sendRegularOrder$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    TradingRepository tradingRepository = this.tradingRepository;
                    TradingOrderRequestEntity mapToTradingOrderRequest = mapToTradingOrderRequest(tradingAmountEntity);
                    instrumentTradingViewModel$sendRegularOrder$1.L$0 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity);
                    instrumentTradingViewModel$sendRegularOrder$1.label = 1;
                    obj = tradingRepository.createTradingOrder(mapToTradingOrderRequest, instrumentTradingViewModel$sendRegularOrder$1);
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
                if (either.isRight()) {
                    checkResultStock((TradingOrderEntity) ((Either.Right) either).getValue());
                }
                if (either.isLeft()) {
                    checkRejectedError((MfErrorEntity) ((Either.Left) either).getValue());
                }
                this.trackers.trackEvent(new TrackableEvent.ShareInvestingOrderConfirmed());
                return Unit.INSTANCE;
            }
        }
        instrumentTradingViewModel$sendRegularOrder$1 = new InstrumentTradingViewModel$sendRegularOrder$1(this, continuation);
        Object obj2 = instrumentTradingViewModel$sendRegularOrder$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentTradingViewModel$sendRegularOrder$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        if (either.isLeft()) {
        }
        this.trackers.trackEvent(new TrackableEvent.ShareInvestingOrderConfirmed());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendRecurringOrder(TradingAmountEntity tradingAmountEntity, boolean z, Continuation<? super Unit> continuation) {
        InstrumentTradingViewModel$sendRecurringOrder$1 instrumentTradingViewModel$sendRecurringOrder$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Integer orNull;
        int intValue;
        RecurringOrderResultUIModelMapper recurringOrderResultUIModelMapper;
        Object sendRecurringOrderRequest;
        boolean z2;
        int i2;
        String str;
        StockDetailUIModel stockDetailUIModel;
        boolean z3;
        if (continuation instanceof InstrumentTradingViewModel$sendRecurringOrder$1) {
            instrumentTradingViewModel$sendRecurringOrder$1 = (InstrumentTradingViewModel$sendRecurringOrder$1) continuation;
            if ((instrumentTradingViewModel$sendRecurringOrder$1.label & Integer.MIN_VALUE) != 0) {
                instrumentTradingViewModel$sendRecurringOrder$1.label -= Integer.MIN_VALUE;
                InstrumentTradingViewModel$sendRecurringOrder$1 instrumentTradingViewModel$sendRecurringOrder$12 = instrumentTradingViewModel$sendRecurringOrder$1;
                obj = instrumentTradingViewModel$sendRecurringOrder$12.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentTradingViewModel$sendRecurringOrder$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Either<? extends MfErrorEntity, Integer> either = this.recurringOrderDayOfMonth;
                    if (either == null || (orNull = either.getOrNull()) == null) {
                        return Unit.INSTANCE;
                    }
                    intValue = orNull.intValue();
                    recurringOrderResultUIModelMapper = this.recurringOrderResultUIModelMapper;
                    String str2 = this.portfolioId;
                    StockDetailUIModel stockDetailUIModel2 = getStockDetailUIModel();
                    instrumentTradingViewModel$sendRecurringOrder$12.L$0 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity);
                    instrumentTradingViewModel$sendRecurringOrder$12.L$1 = recurringOrderResultUIModelMapper;
                    instrumentTradingViewModel$sendRecurringOrder$12.L$2 = str2;
                    instrumentTradingViewModel$sendRecurringOrder$12.L$3 = stockDetailUIModel2;
                    instrumentTradingViewModel$sendRecurringOrder$12.Z$0 = z;
                    instrumentTradingViewModel$sendRecurringOrder$12.I$0 = intValue;
                    instrumentTradingViewModel$sendRecurringOrder$12.label = 1;
                    sendRecurringOrderRequest = sendRecurringOrderRequest(tradingAmountEntity, intValue, z, instrumentTradingViewModel$sendRecurringOrder$12);
                    if (sendRecurringOrderRequest != coroutine_suspended) {
                        z2 = z;
                        i2 = 2;
                        str = str2;
                        stockDetailUIModel = stockDetailUIModel2;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i3 = instrumentTradingViewModel$sendRecurringOrder$12.I$0;
                    z3 = instrumentTradingViewModel$sendRecurringOrder$12.Z$0;
                    ResultKt.throwOnFailure(obj);
                    RecurringOrderResultUIModel recurringOrderResultUIModel = (RecurringOrderResultUIModel) obj;
                    if (!z3) {
                        this.trackers.trackEvent(new TrackableEvent.ShareInvestingRecurringOrderConfirmed());
                    } else {
                        this.trackers.trackEvent(new TrackableEvent.ShareInvestingUpdateOrderConfirmed());
                    }
                    this.mNavigateLiveData.postValue(TuplesKt.to(new TradingRouting.RecurringOrderResult(recurringOrderResultUIModel), TradingPageCommonUI.INSTANCE.getPopEntireBackStack()));
                    return Unit.INSTANCE;
                }
                int i4 = instrumentTradingViewModel$sendRecurringOrder$12.I$0;
                boolean z4 = instrumentTradingViewModel$sendRecurringOrder$12.Z$0;
                stockDetailUIModel = (StockDetailUIModel) instrumentTradingViewModel$sendRecurringOrder$12.L$3;
                String str3 = (String) instrumentTradingViewModel$sendRecurringOrder$12.L$2;
                recurringOrderResultUIModelMapper = (RecurringOrderResultUIModelMapper) instrumentTradingViewModel$sendRecurringOrder$12.L$1;
                TradingAmountEntity tradingAmountEntity2 = (TradingAmountEntity) instrumentTradingViewModel$sendRecurringOrder$12.L$0;
                ResultKt.throwOnFailure(obj);
                intValue = i4;
                tradingAmountEntity = tradingAmountEntity2;
                z2 = z4;
                i2 = 2;
                str = str3;
                sendRecurringOrderRequest = obj;
                instrumentTradingViewModel$sendRecurringOrder$12.L$0 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity);
                instrumentTradingViewModel$sendRecurringOrder$12.L$1 = null;
                instrumentTradingViewModel$sendRecurringOrder$12.L$2 = null;
                instrumentTradingViewModel$sendRecurringOrder$12.L$3 = null;
                instrumentTradingViewModel$sendRecurringOrder$12.Z$0 = z2;
                instrumentTradingViewModel$sendRecurringOrder$12.I$0 = intValue;
                instrumentTradingViewModel$sendRecurringOrder$12.label = i2;
                obj = recurringOrderResultUIModelMapper.invoke(str, stockDetailUIModel, (Either) sendRecurringOrderRequest, z2, instrumentTradingViewModel$sendRecurringOrder$12);
                if (obj != coroutine_suspended) {
                    z3 = z2;
                    RecurringOrderResultUIModel recurringOrderResultUIModel2 = (RecurringOrderResultUIModel) obj;
                    if (!z3) {
                    }
                    this.mNavigateLiveData.postValue(TuplesKt.to(new TradingRouting.RecurringOrderResult(recurringOrderResultUIModel2), TradingPageCommonUI.INSTANCE.getPopEntireBackStack()));
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
        }
        instrumentTradingViewModel$sendRecurringOrder$1 = new InstrumentTradingViewModel$sendRecurringOrder$1(this, continuation);
        InstrumentTradingViewModel$sendRecurringOrder$1 instrumentTradingViewModel$sendRecurringOrder$122 = instrumentTradingViewModel$sendRecurringOrder$1;
        obj = instrumentTradingViewModel$sendRecurringOrder$122.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentTradingViewModel$sendRecurringOrder$122.label;
        if (i != 0) {
        }
        instrumentTradingViewModel$sendRecurringOrder$122.L$0 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity);
        instrumentTradingViewModel$sendRecurringOrder$122.L$1 = null;
        instrumentTradingViewModel$sendRecurringOrder$122.L$2 = null;
        instrumentTradingViewModel$sendRecurringOrder$122.L$3 = null;
        instrumentTradingViewModel$sendRecurringOrder$122.Z$0 = z2;
        instrumentTradingViewModel$sendRecurringOrder$122.I$0 = intValue;
        instrumentTradingViewModel$sendRecurringOrder$122.label = i2;
        obj = recurringOrderResultUIModelMapper.invoke(str, stockDetailUIModel, (Either) sendRecurringOrderRequest, z2, instrumentTradingViewModel$sendRecurringOrder$122);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendRecurringOrderRequest(TradingAmountEntity tradingAmountEntity, int i, boolean z, Continuation<? super Either<? extends MfErrorEntity, TradingRecurringOrderEntity>> continuation) {
        InstrumentTradingViewModel$sendRecurringOrderRequest$1 instrumentTradingViewModel$sendRecurringOrderRequest$1;
        int i2;
        Throwable th;
        DefaultRaise defaultRaise;
        RaiseCancellationException raiseCancellationException;
        Raise raise;
        if (continuation instanceof InstrumentTradingViewModel$sendRecurringOrderRequest$1) {
            instrumentTradingViewModel$sendRecurringOrderRequest$1 = (InstrumentTradingViewModel$sendRecurringOrderRequest$1) continuation;
            if ((instrumentTradingViewModel$sendRecurringOrderRequest$1.label & Integer.MIN_VALUE) != 0) {
                instrumentTradingViewModel$sendRecurringOrderRequest$1.label -= Integer.MIN_VALUE;
                Object obj = instrumentTradingViewModel$sendRecurringOrderRequest$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = instrumentTradingViewModel$sendRecurringOrderRequest$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!z) {
                        TradingRepository tradingRepository = this.tradingRepository;
                        TradingRecurringOrderRequestEntity tradingRecurringOrderRequestEntity = new TradingRecurringOrderRequestEntity(this.portfolioId, getInstrumentId(), tradingAmountEntity, OrderMapperKt.toTradingSide(this.type), getStockDetailUIModel().getAssetType().getMarketOrderDefaultTimeInForce(), i);
                        instrumentTradingViewModel$sendRecurringOrderRequest$1.L$0 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity);
                        instrumentTradingViewModel$sendRecurringOrderRequest$1.I$0 = i;
                        instrumentTradingViewModel$sendRecurringOrderRequest$1.Z$0 = z;
                        instrumentTradingViewModel$sendRecurringOrderRequest$1.label = 2;
                        Object createRecurringTradingOrder = tradingRepository.createRecurringTradingOrder(tradingRecurringOrderRequestEntity, instrumentTradingViewModel$sendRecurringOrderRequest$1);
                        if (createRecurringTradingOrder != coroutine_suspended) {
                            return createRecurringTradingOrder;
                        }
                    } else {
                        DefaultRaise defaultRaise2 = new DefaultRaise(false);
                        try {
                            DefaultRaise defaultRaise3 = defaultRaise2;
                            TradingRecurringOrderEntity activeRecurringOrder = getStockDetailUIModelFlow().getValue().getActiveRecurringOrder();
                            String str = (String) defaultRaise3.bind(EitherKt.right(activeRecurringOrder != null ? activeRecurringOrder.getId() : null));
                            if (str == null) {
                                defaultRaise3.raise(MfErrorEntity.EmptyError.INSTANCE);
                                throw new KotlinNothingValueException();
                            }
                            TradingRepository tradingRepository2 = this.tradingRepository;
                            instrumentTradingViewModel$sendRecurringOrderRequest$1.L$0 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity);
                            instrumentTradingViewModel$sendRecurringOrderRequest$1.L$1 = defaultRaise2;
                            instrumentTradingViewModel$sendRecurringOrderRequest$1.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                            instrumentTradingViewModel$sendRecurringOrderRequest$1.L$3 = SpillingKt.nullOutSpilledVariable(str);
                            instrumentTradingViewModel$sendRecurringOrderRequest$1.L$4 = defaultRaise3;
                            instrumentTradingViewModel$sendRecurringOrderRequest$1.I$0 = i;
                            instrumentTradingViewModel$sendRecurringOrderRequest$1.Z$0 = z;
                            instrumentTradingViewModel$sendRecurringOrderRequest$1.I$1 = 0;
                            instrumentTradingViewModel$sendRecurringOrderRequest$1.I$2 = 0;
                            instrumentTradingViewModel$sendRecurringOrderRequest$1.I$3 = 0;
                            instrumentTradingViewModel$sendRecurringOrderRequest$1.I$4 = 0;
                            instrumentTradingViewModel$sendRecurringOrderRequest$1.label = 1;
                            Object updateRecurringTradingOrder = tradingRepository2.updateRecurringTradingOrder(str, tradingAmountEntity, instrumentTradingViewModel$sendRecurringOrderRequest$1);
                            if (updateRecurringTradingOrder != coroutine_suspended) {
                                defaultRaise = defaultRaise2;
                                obj = updateRecurringTradingOrder;
                                raise = defaultRaise3;
                            }
                        } catch (RaiseCancellationException e) {
                            raiseCancellationException = e;
                            defaultRaise = defaultRaise2;
                            defaultRaise.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(raiseCancellationException, defaultRaise));
                        } catch (Throwable th2) {
                            th = th2;
                            defaultRaise = defaultRaise2;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z2 = instrumentTradingViewModel$sendRecurringOrderRequest$1.Z$0;
                    int i3 = instrumentTradingViewModel$sendRecurringOrderRequest$1.I$0;
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                int i4 = instrumentTradingViewModel$sendRecurringOrderRequest$1.I$4;
                int i5 = instrumentTradingViewModel$sendRecurringOrderRequest$1.I$3;
                int i6 = instrumentTradingViewModel$sendRecurringOrderRequest$1.I$2;
                int i7 = instrumentTradingViewModel$sendRecurringOrderRequest$1.I$1;
                boolean z3 = instrumentTradingViewModel$sendRecurringOrderRequest$1.Z$0;
                int i8 = instrumentTradingViewModel$sendRecurringOrderRequest$1.I$0;
                raise = (Raise) instrumentTradingViewModel$sendRecurringOrderRequest$1.L$4;
                defaultRaise = (DefaultRaise) instrumentTradingViewModel$sendRecurringOrderRequest$1.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (RaiseCancellationException e2) {
                    raiseCancellationException = e2;
                    defaultRaise.complete();
                    return new Either.Left(RaiseKt.raisedOrRethrow(raiseCancellationException, defaultRaise));
                } catch (Throwable th3) {
                    th = th3;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                TradingRecurringOrderEntity tradingRecurringOrderEntity = (TradingRecurringOrderEntity) raise.bind((Either) obj);
                defaultRaise.complete();
                return new Either.Right(tradingRecurringOrderEntity);
            }
        }
        instrumentTradingViewModel$sendRecurringOrderRequest$1 = new InstrumentTradingViewModel$sendRecurringOrderRequest$1(this, continuation);
        Object obj2 = instrumentTradingViewModel$sendRecurringOrderRequest$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = instrumentTradingViewModel$sendRecurringOrderRequest$1.label;
        if (i2 != 0) {
        }
        TradingRecurringOrderEntity tradingRecurringOrderEntity2 = (TradingRecurringOrderEntity) raise.bind((Either) obj2);
        defaultRaise.complete();
        return new Either.Right(tradingRecurringOrderEntity2);
    }

    private final void checkRejectedError(MfErrorEntity error) {
        RejectionType rejectionType = null;
        MfErrorEntity.BadRequest badRequest = error instanceof MfErrorEntity.BadRequest ? (MfErrorEntity.BadRequest) error : null;
        if (badRequest != null) {
            String errorKey = badRequest.getErrorKey();
            String replace$default = errorKey != null ? StringsKt.replace$default(errorKey, this.errorPrefix, "", false, 4, (Object) null) : null;
            RejectionType[] values = RejectionType.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                RejectionType rejectionType2 = values[i];
                RejectionType rejectionType3 = rejectionType2;
                if (replace$default != null && StringsKt.equals(replace$default, rejectionType3.getKey(), true)) {
                    rejectionType = rejectionType2;
                    break;
                }
                i++;
            }
            rejectionType = rejectionType;
        }
        navigateToResultWithError(rejectionType);
    }

    public static /* synthetic */ void navigateToResultWithError$default(InstrumentTradingViewModel instrumentTradingViewModel, RejectionType rejectionType, int i, Object obj) {
        if ((i & 1) != 0) {
            rejectionType = null;
        }
        instrumentTradingViewModel.navigateToResultWithError(rejectionType);
    }

    public final void navigateToResultWithError(RejectionType rejectionType) {
        String m12700smithersCeaDx_A;
        if (rejectionType == null || (m12700smithersCeaDx_A = rejectionType.description(estimatedQuantityFormatted())) == null) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15422x2ad12b7e(), new MfSParam[0]);
        }
        TradingRouting.Result result = new TradingRouting.Result(new StockDetailResultUIModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15446getPortfolioAssetsInstrumentTradingResultStatusJxLJQgU(), new MfSParam(MfSParam.Key.Action.INSTANCE, this.type.getLabel()), new MfSParam(MfSParam.Key.Instrument.INSTANCE, getStockDetailUIModel().getNameStock()), new MfSParam(MfSParam.Key.Status.INSTANCE, InstrumentTradingResultUI.Rejected.getLabel())), m12700smithersCeaDx_A, null, getOrderTypeFlow().getValue().getSelectedType().getLabel() + " - " + this.type.getLabel(), InstrumentTradingResultUI.Rejected, getStockDetailUIModel().getAssetType()), getStockDetailUIModel(), this.type);
        this.trackers.trackEvent(new TrackableEvent.ShareInvestingOrderRejected());
        this.mNavigateLiveData.postValue(TuplesKt.to(result, TradingPageCommonUI.INSTANCE.getPopEntireBackStack()));
    }

    private final StockDetailResultUIModel stockDetailResultByAssetType(TradingOrderEntity item, AssetTypeEntity assetTypeEntity) {
        if ((assetTypeEntity == null ? -1 : WhenMappings.$EnumSwitchMapping$2[assetTypeEntity.ordinal()]) == 2) {
            return stockDetailResultMutualFund(item);
        }
        return stockDetailResult(item);
    }

    public final StockDetailResultUIModel stockDetailResult(TradingOrderEntity item) {
        Intrinsics.checkNotNullParameter(item, "item");
        InstrumentTradingResultUI instrumentTradingResult = TradingPageCommonUI.INSTANCE.toInstrumentTradingResult(item.getOrderStatus().getStatus());
        return new StockDetailResultUIModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15446getPortfolioAssetsInstrumentTradingResultStatusJxLJQgU(), new MfSParam(MfSParam.Key.Action.INSTANCE, this.type.getLabel()), new MfSParam(MfSParam.Key.Instrument.INSTANCE, getStockDetailUIModel().getNameStock()), new MfSParam(MfSParam.Key.Status.INSTANCE, instrumentTradingResult.getLabel())), subTitle(instrumentTradingResult, item), showInfoLabel(item), getOrderTypeFlow().getValue().getSelectedType().getLabel() + " - " + this.type.getLabel(), instrumentTradingResult, getStockDetailUIModel().getAssetType());
    }

    private final String showInfoLabel(TradingOrderEntity order) {
        if (order.getType() == TradingTypeEntity.Limit && order.getOrderStatus().getStatus() == TradingStatus.Rejected && order.getFxRate() != null) {
            return getInfo(TradingPageCommonUI.INSTANCE.toInstrumentTradingResult(order.getOrderStatus().getStatus()));
        }
        return null;
    }

    private final StockDetailResultUIModel stockDetailResultMutualFund(TradingOrderEntity item) {
        InstrumentTradingResultUI instrumentTradingResultUI;
        String m15404x2ac34c94;
        int i = WhenMappings.$EnumSwitchMapping$5[TradingPageCommonUI.INSTANCE.toInstrumentTradingResult(item.getOrderStatus().getStatus()).ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            instrumentTradingResultUI = InstrumentTradingResultUI.Executed;
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            instrumentTradingResultUI = InstrumentTradingResultUI.Rejected;
        }
        InstrumentTradingResultUI instrumentTradingResultUI2 = instrumentTradingResultUI;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15407x3fdc24a6(), new MfSParam[0]);
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15406xe22d3b16(), new MfSParam[0]);
        MfS.Companion companion = MfS.INSTANCE;
        int i2 = WhenMappings.$EnumSwitchMapping$6[item.getSide().ordinal()];
        if (i2 == 1) {
            m15404x2ac34c94 = MfSSmithersKey.INSTANCE.m15404x2ac34c94();
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m15404x2ac34c94 = MfSSmithersKey.INSTANCE.m15405x88129398();
        }
        return new StockDetailResultUIModel(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, companion.m12700smithersCeaDx_A(m15404x2ac34c94, new MfSParam[0]), getOrderTypeFlow().getValue().getSelectedType().getLabel() + " - " + this.type.getLabel(), instrumentTradingResultUI2, AssetTypeEntity.MUTUAL_FUND);
    }

    private final InstrumentTaxesRequestEntity mapToInstrumentTaxesRequest(TradingAmountEntity amountEntity) {
        TradingOrderTypeConfigUIState.Type selectedType = getOrderTypeFlow().getValue().getSelectedType();
        String str = this.portfolioId;
        String instrumentId = getInstrumentId();
        TradingTypeEntity tradingType = OrderMapperKt.toTradingType(selectedType);
        TradingSideEntity tradingSide = OrderMapperKt.toTradingSide(this.type);
        BigDecimal value = this._limitPriceFlow.getValue();
        if (!Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE)) {
            value = null;
        }
        return new InstrumentTaxesRequestEntity(str, instrumentId, tradingType, tradingSide, amountEntity, value);
    }

    private final EstimateFeesRequestEntity mapToFeeRequest(TradingAmountEntity amountEntity) {
        TradingOrderTypeConfigUIState.Type selectedType = getOrderTypeFlow().getValue().getSelectedType();
        return new EstimateFeesRequestEntity(this.portfolioId, getInstrumentId(), Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE) ? Double.valueOf(this._limitPriceFlow.getValue().doubleValue()) : null, OrderMapperKt.toTradingSide(this.type), OrderMapperKt.toTradingType(selectedType), amountEntity, selectedType instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder ? TradingOrderCadenceEntity.RECURRING : TradingOrderCadenceEntity.ONE_OFF);
    }

    private final TradingOrderRequestEntity mapToTradingOrderRequest(TradingAmountEntity amountEntity) {
        TradingTimeInForce marketOrderDefaultTimeInForce;
        Date date;
        TradingOrderTypeConfigUIState.Type selectedType = getOrderTypeFlow().getValue().getSelectedType();
        String str = this.portfolioId;
        String instrumentId = getInstrumentId();
        TradingSideEntity tradingSide = OrderMapperKt.toTradingSide(this.type);
        TradingTypeEntity tradingType = OrderMapperKt.toTradingType(selectedType);
        OrderExpiryConfigModel value = getOrderExpiryConfigFlow().getValue();
        OrderExpiryConfigModel.GoodTillDate goodTillDate = value instanceof OrderExpiryConfigModel.GoodTillDate ? (OrderExpiryConfigModel.GoodTillDate) value : null;
        String formatServerDate = (goodTillDate == null || (date = goodTillDate.getDate()) == null) ? null : MfStringUtils.INSTANCE.formatServerDate(date);
        Double valueOf = Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE) ? Double.valueOf(this._limitPriceFlow.getValue().doubleValue()) : null;
        if (Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE)) {
            marketOrderDefaultTimeInForce = INSTANCE.getTimeInForce(getOrderExpiryConfigFlow().getValue());
        } else {
            if (!(selectedType instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) && !Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            marketOrderDefaultTimeInForce = getStockDetailUIModel().getAssetType().getMarketOrderDefaultTimeInForce();
        }
        return new TradingOrderRequestEntity(str, instrumentId, tradingSide, tradingType, formatServerDate, amountEntity, valueOf, marketOrderDefaultTimeInForce);
    }

    private final void initData() {
        this.trackers.trackEvent(new TrackableEvent.ShareInvestingInitiateTrade());
        getInstrumentDetail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object verifyW8BenEligibility(String str, boolean z, Continuation<? super Unit> continuation) {
        InstrumentTradingViewModel$verifyW8BenEligibility$1 instrumentTradingViewModel$verifyW8BenEligibility$1;
        int i;
        Either either;
        if (continuation instanceof InstrumentTradingViewModel$verifyW8BenEligibility$1) {
            instrumentTradingViewModel$verifyW8BenEligibility$1 = (InstrumentTradingViewModel$verifyW8BenEligibility$1) continuation;
            if ((instrumentTradingViewModel$verifyW8BenEligibility$1.label & Integer.MIN_VALUE) != 0) {
                instrumentTradingViewModel$verifyW8BenEligibility$1.label -= Integer.MIN_VALUE;
                Object obj = instrumentTradingViewModel$verifyW8BenEligibility$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentTradingViewModel$verifyW8BenEligibility$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    RequireW8BenSubmissionUseCase requireW8BenSubmissionUseCase = this.requireW8BenSubmissionUseCase;
                    RequestInstrumentTaxDocumentParams requestInstrumentTaxDocumentParams = new RequestInstrumentTaxDocumentParams(str, z);
                    instrumentTradingViewModel$verifyW8BenEligibility$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    instrumentTradingViewModel$verifyW8BenEligibility$1.Z$0 = z;
                    instrumentTradingViewModel$verifyW8BenEligibility$1.label = 1;
                    obj = requireW8BenSubmissionUseCase.execute2(requestInstrumentTaxDocumentParams, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) instrumentTradingViewModel$verifyW8BenEligibility$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z2 = instrumentTradingViewModel$verifyW8BenEligibility$1.Z$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight() && ((Boolean) ((Either.Right) either).getValue()).booleanValue()) {
                    this.mNavigateLiveData.postValue(TuplesKt.to(TradingRouting.W8Ben.INSTANCE, TradingPageCommonUI.INSTANCE.getPopEntireBackStack()));
                }
                if (either.isLeft()) {
                    this.mNavigateAlertErrorLiveData.mo9388trySendJP2dKIU(InstrumentAlertErrorTypeUI.GenericError.INSTANCE);
                }
                return Unit.INSTANCE;
            }
        }
        instrumentTradingViewModel$verifyW8BenEligibility$1 = new InstrumentTradingViewModel$verifyW8BenEligibility$1(this, continuation);
        Object obj2 = instrumentTradingViewModel$verifyW8BenEligibility$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentTradingViewModel$verifyW8BenEligibility$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
            this.mNavigateLiveData.postValue(TuplesKt.to(TradingRouting.W8Ben.INSTANCE, TradingPageCommonUI.INSTANCE.getPopEntireBackStack()));
        }
        if (either.isLeft()) {
        }
        return Unit.INSTANCE;
    }

    private final void getInstrumentDetail() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InstrumentTradingViewModel$getInstrumentDetail$1(this, null), 3, null);
    }

    private final String getInfo(InstrumentTradingResultUI instrumentTradingResultUI) {
        int i = WhenMappings.$EnumSwitchMapping$5[instrumentTradingResultUI.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15403x4655018e(), new MfSParam[0]);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x020b, code lost:
    
        if (r5 == null) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String subTitle(InstrumentTradingResultUI instrumentTradingResultUI, TradingOrderEntity tradingOrderEntity) {
        BigDecimal bigDecimal;
        RejectionType rejectionType;
        int i = WhenMappings.$EnumSwitchMapping$5[instrumentTradingResultUI.ordinal()];
        if (i == 1) {
            if (WhenMappings.$EnumSwitchMapping$2[getStockDetailUIModel().getAssetType().ordinal()] == 1) {
                String m15401xab2654f2 = MfSSmithersKey.INSTANCE.m15401xab2654f2();
                MfSParam[] mfSParamArr = new MfSParam[4];
                mfSParamArr[0] = new MfSParam(MfSParam.Key.Action.INSTANCE, OrderMapperKt.toInstrumentFlowType(tradingOrderEntity.getSide()).getResultActionlabel());
                mfSParamArr[1] = new MfSParam(MfSParam.Key.Quantity.INSTANCE, InstrumentUtilsKt.parseWithFractional(Double.valueOf(tradingOrderEntity.getOrderStatus().getDetails().getFilledQuantity()), fractional()));
                mfSParamArr[2] = new MfSParam(MfSParam.Key.Instrument.INSTANCE, getStockDetailUIModel().getNameStock());
                MfSParam.Key.Price price = MfSParam.Key.Price.INSTANCE;
                MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
                Double filledPrice = tradingOrderEntity.getOrderStatus().getDetails().getFilledPrice();
                if (filledPrice != null) {
                    double doubleValue = filledPrice.doubleValue();
                    BigDecimal bigDecimal2 = new BigDecimal(String.valueOf(tradingOrderEntity.getOrderStatus().getDetails().getFilledQuantity()));
                    Number accruedInterest = getStockDetailUIModelFlow().getValue().getInstrument().getAccruedInterest();
                    double doubleValue2 = accruedInterest != null ? accruedInterest.doubleValue() : 0.0d;
                    BigDecimal bigDecimal3 = new BigDecimal(String.valueOf(doubleValue));
                    BigDecimal bigDecimal4 = new BigDecimal(String.valueOf(doubleValue2));
                    BigDecimal fxRate = getFxRate();
                    DetailedInstrumentEntity detailedInstrumentEntity = getDetailedInstrumentEntity();
                    bigDecimal = getEstimatedTotalWithCosts(new TradingEstimateUIModel.Bond(bigDecimal2, bigDecimal3, fxRate, bigDecimal4, detailedInstrumentEntity != null ? detailedInstrumentEntity.getCurrency() : null, null));
                }
                bigDecimal = BigDecimal.ZERO;
                mfSParamArr[3] = new MfSParam(price, MfStringUtils.formatAmount$default(mfStringUtils, bigDecimal, false, null, 6, null));
                return isNotAttached.m4toTextrcJrKQc(m15401xab2654f2, mfSParamArr);
            }
            String m15402x6ffdcc8f = MfSSmithersKey.INSTANCE.m15402x6ffdcc8f();
            MfSParam[] mfSParamArr2 = new MfSParam[4];
            mfSParamArr2[0] = new MfSParam(MfSParam.Key.Action.INSTANCE, OrderMapperKt.toInstrumentFlowType(tradingOrderEntity.getSide()).getResultActionlabel());
            mfSParamArr2[1] = new MfSParam(MfSParam.Key.Quantity.INSTANCE, InstrumentUtilsKt.parseWithFractional(Double.valueOf(tradingOrderEntity.getOrderStatus().getDetails().getFilledQuantity()), fractional()));
            mfSParamArr2[2] = new MfSParam(MfSParam.Key.Instrument.INSTANCE, getStockDetailUIModel().getNameStock());
            MfSParam.Key.Price price2 = MfSParam.Key.Price.INSTANCE;
            InstrumentUtils instrumentUtils = InstrumentUtils.INSTANCE;
            Double filledPrice2 = tradingOrderEntity.getOrderStatus().getDetails().getFilledPrice();
            Double valueOf = Double.valueOf(filledPrice2 != null ? filledPrice2.doubleValue() : 0.0d);
            AssetTypeEntity assetType = getStockDetailUIModel().getAssetType();
            DetailedInstrumentEntity detailedInstrumentEntity2 = getDetailedInstrumentEntity();
            mfSParamArr2[3] = new MfSParam(price2, instrumentUtils.formatInstrumentPrice(valueOf, assetType, detailedInstrumentEntity2 != null ? detailedInstrumentEntity2.getCurrency() : null));
            return isNotAttached.m4toTextrcJrKQc(m15402x6ffdcc8f, mfSParamArr2);
        }
        if (i == 2) {
            return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15396x433d2c7(), new MfSParam[0]);
        }
        if (i == 3) {
            Double limitPrice = tradingOrderEntity.getLimitPrice();
            if (limitPrice != null) {
                double doubleValue3 = limitPrice.doubleValue();
                MfS.Companion companion = MfS.INSTANCE;
                String m15409x3349cf46 = MfSSmithersKey.INSTANCE.m15409x3349cf46();
                MfSParam[] mfSParamArr3 = new MfSParam[4];
                mfSParamArr3[0] = new MfSParam(MfSParam.Key.Action.INSTANCE, this.type.getResultActionlabel());
                mfSParamArr3[1] = new MfSParam(MfSParam.Key.Quantity.INSTANCE, InstrumentUtilsKt.parseWithFractional(Double.valueOf(tradingOrderEntity.getAmount().getType() == TradingAmountTypeEntity.Quantity ? tradingOrderEntity.getAmount().getValue() : quantityInputValue().doubleValue()), fractional()));
                mfSParamArr3[2] = new MfSParam(MfSParam.Key.Instrument.INSTANCE, getStockDetailUIModel().getNameStock());
                MfSParam.Key.Price price3 = MfSParam.Key.Price.INSTANCE;
                InstrumentUtils instrumentUtils2 = InstrumentUtils.INSTANCE;
                Double valueOf2 = Double.valueOf(doubleValue3);
                AssetTypeEntity assetType2 = getStockDetailUIModel().getAssetType();
                DetailedInstrumentEntity detailedInstrumentEntity3 = getDetailedInstrumentEntity();
                mfSParamArr3[3] = new MfSParam(price3, instrumentUtils2.formatInstrumentPrice(valueOf2, assetType2, detailedInstrumentEntity3 != null ? detailedInstrumentEntity3.getCurrency() : null));
                String m12700smithersCeaDx_A = companion.m12700smithersCeaDx_A(m15409x3349cf46, mfSParamArr3);
                if (m12700smithersCeaDx_A != null) {
                    return m12700smithersCeaDx_A;
                }
            }
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15410x7c03ecdb(), new MfSParam[0]);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String rejectionReason = tradingOrderEntity.getOrderStatus().getDetails().getRejectionReason();
        if (rejectionReason != null) {
            RejectionType[] values = RejectionType.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    rejectionType = null;
                    break;
                }
                rejectionType = values[i2];
                RejectionType rejectionType2 = rejectionType;
                if (rejectionReason != null && StringsKt.equals(rejectionReason, rejectionType2.getKey(), true)) {
                    break;
                }
                i2++;
            }
            RejectionType rejectionType3 = rejectionType;
            String description = rejectionType3 != null ? rejectionType3.description(estimatedQuantityFormatted()) : null;
            if (description != null) {
                return description;
            }
        }
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15422x2ad12b7e(), new MfSParam[0]);
    }

    public final void checkResultStock(TradingOrderEntity item) {
        TradingRouting.Result result;
        Intrinsics.checkNotNullParameter(item, "item");
        int i = WhenMappings.$EnumSwitchMapping$5[TradingPageCommonUI.INSTANCE.toInstrumentTradingResult(item.getOrderStatus().getStatus()).ordinal()];
        if (i == 1) {
            this.trackers.trackEvent(new TrackableEvent.ShareInvestingOrderSuccessful());
            result = new TradingRouting.Result(stockDetailResultByAssetType(item, getStockDetailUIModel().getAssetType()), getStockDetailUIModel(), this.type);
        } else if (i == 2 || i == 3) {
            if (WhenMappings.$EnumSwitchMapping$2[getStockDetailUIModel().getAssetType().ordinal()] == 2) {
                this.trackers.trackEvent(new TrackableEvent.ShareInvestingOrderPending());
                result = new TradingRouting.Result(stockDetailResultMutualFund(item), getStockDetailUIModel(), this.type);
            } else {
                result = new TradingRouting.Polling(this.type, item.getId());
            }
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            this.trackers.trackEvent(new TrackableEvent.ShareInvestingOrderRejected());
            result = new TradingRouting.Result(stockDetailResult(item), getStockDetailUIModel(), this.type);
        }
        this.mNavigateLiveData.postValue(TuplesKt.to(result, TradingPageCommonUI.INSTANCE.getPopEntireBackStack()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int fractional() {
        return getStockDetailUIModel().getFractionalQuantityPrecision();
    }

    private final String mutualFundsInfo() {
        String m15459xda3630b9;
        MfS.Companion companion = MfS.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$3[this.type.ordinal()];
        if (i == 1) {
            m15459xda3630b9 = MfSSmithersKey.INSTANCE.m15459xda3630b9();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m15459xda3630b9 = MfSSmithersKey.INSTANCE.m15460xc6fc3413();
        }
        return companion.m12700smithersCeaDx_A(m15459xda3630b9, new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getVolatilityReserved(TradingEstimateUIModel tradingEstimateUIModel, TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState, Continuation<? super BigDecimal> continuation) {
        InstrumentTradingViewModel$getVolatilityReserved$1 instrumentTradingViewModel$getVolatilityReserved$1;
        int i;
        VolatilityReserveUIModel estimatedVolatilityReserve;
        BigDecimal quantityInputValue;
        if (continuation instanceof InstrumentTradingViewModel$getVolatilityReserved$1) {
            instrumentTradingViewModel$getVolatilityReserved$1 = (InstrumentTradingViewModel$getVolatilityReserved$1) continuation;
            if ((instrumentTradingViewModel$getVolatilityReserved$1.label & Integer.MIN_VALUE) != 0) {
                instrumentTradingViewModel$getVolatilityReserved$1.label -= Integer.MIN_VALUE;
                Object obj = instrumentTradingViewModel$getVolatilityReserved$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentTradingViewModel$getVolatilityReserved$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!(tradingOrderTypeConfigUIState.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) && tradingEstimateUIModel != null && (estimatedVolatilityReserve = tradingEstimateUIModel.getEstimatedVolatilityReserve()) != null) {
                        if (estimatedVolatilityReserve.getEstimatedAmount().compareTo(BigDecimal.ZERO) <= 0) {
                            estimatedVolatilityReserve = null;
                        }
                        if (estimatedVolatilityReserve != null) {
                            TradingEstimateUIModel value = this.tradingEstimateUIFlow.getValue();
                            if (value instanceof TradingEstimateUIModel.ByAmount) {
                                TradingEstimateUIModel value2 = this.tradingEstimateUIFlow.getValue();
                                if (value2 == null || (quantityInputValue = value2.getQuantity()) == null) {
                                    quantityInputValue = BigDecimal.ONE;
                                }
                            } else if ((value instanceof TradingEstimateUIModel.Bond) || (value instanceof TradingEstimateUIModel.ByQuantity)) {
                                quantityInputValue = quantityInputValue();
                            } else {
                                if (value != null) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                quantityInputValue = BigDecimal.ONE;
                            }
                            BigDecimal bigDecimal = quantityInputValue;
                            ComputeVolatilityReserveUseCase computeVolatilityReserveUseCase = this.computeVolatilityReserveUseCase;
                            TradingTypeEntity tradingType = OrderMapperKt.toTradingType(tradingOrderTypeConfigUIState.getSelectedType());
                            BigDecimal basePrice = basePrice();
                            VolatilityReserveUIModel estimatedVolatilityReserve2 = tradingEstimateUIModel.getEstimatedVolatilityReserve();
                            BigDecimal adjustmentPercentage = estimatedVolatilityReserve2 != null ? estimatedVolatilityReserve2.getAdjustmentPercentage() : null;
                            BigDecimal fxRate = getFxRate();
                            Intrinsics.checkNotNull(bigDecimal);
                            RequestVolatilityReserve requestVolatilityReserve = new RequestVolatilityReserve(tradingType, basePrice, adjustmentPercentage, fxRate, bigDecimal);
                            instrumentTradingViewModel$getVolatilityReserved$1.L$0 = SpillingKt.nullOutSpilledVariable(tradingEstimateUIModel);
                            instrumentTradingViewModel$getVolatilityReserved$1.L$1 = SpillingKt.nullOutSpilledVariable(tradingOrderTypeConfigUIState);
                            instrumentTradingViewModel$getVolatilityReserved$1.L$2 = SpillingKt.nullOutSpilledVariable(estimatedVolatilityReserve);
                            instrumentTradingViewModel$getVolatilityReserved$1.L$3 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                            instrumentTradingViewModel$getVolatilityReserved$1.I$0 = 0;
                            instrumentTradingViewModel$getVolatilityReserved$1.label = 1;
                            obj = computeVolatilityReserveUseCase.execute(requestVolatilityReserve, (Continuation<? super Either<? extends MfErrorEntity, ? extends BigDecimal>>) instrumentTradingViewModel$getVolatilityReserved$1);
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
                int i2 = instrumentTradingViewModel$getVolatilityReserved$1.I$0;
                ResultKt.throwOnFailure(obj);
                return (BigDecimal) ((Either) obj).getOrNull();
            }
        }
        instrumentTradingViewModel$getVolatilityReserved$1 = new InstrumentTradingViewModel$getVolatilityReserved$1(this, continuation);
        Object obj2 = instrumentTradingViewModel$getVolatilityReserved$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentTradingViewModel$getVolatilityReserved$1.label;
        if (i != 0) {
        }
        return (BigDecimal) ((Either) obj2).getOrNull();
    }

    private final void bindToViewModel(InstrumentTradingRulesRepository instrumentTradingRulesRepository) {
        InstrumentTradingViewModel instrumentTradingViewModel = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(instrumentTradingViewModel), null, null, new InstrumentTradingViewModel$bindToViewModel$1(this, instrumentTradingRulesRepository, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(instrumentTradingViewModel), null, null, new InstrumentTradingViewModel$bindToViewModel$2(this, instrumentTradingRulesRepository, null), 3, null);
    }

    public final PlatformEntity userPlatform() {
        UserEntity cachedUserEntity = this.userDataSource.getCachedUserEntity();
        if (cachedUserEntity != null) {
            return cachedUserEntity.getPlatform();
        }
        return null;
    }

    public final String keyInvestorInformationDocument() {
        DetailedInstrumentEntity detailedInstrumentEntity = getDetailedInstrumentEntity();
        DetailedInstrumentEntity.Detail details = detailedInstrumentEntity != null ? detailedInstrumentEntity.getDetails() : null;
        if (details instanceof DetailedInstrumentEntity.Detail.Certificate) {
            return ((DetailedInstrumentEntity.Detail.Certificate) details).getKeyInvestorInformationDocumentUrl();
        }
        if (details instanceof DetailedInstrumentEntity.Detail.Bond) {
            return ((DetailedInstrumentEntity.Detail.Bond) details).getKeyInvestorInformationDocumentUrl();
        }
        if (details instanceof DetailedInstrumentEntity.Detail.Etp) {
            return ((DetailedInstrumentEntity.Detail.Etp) details).getKeyInvestorInformationDocument();
        }
        if (details instanceof DetailedInstrumentEntity.Detail.MutualFunds) {
            return ((DetailedInstrumentEntity.Detail.MutualFunds) details).getKeyInvestorInformationDocument();
        }
        if ((details instanceof DetailedInstrumentEntity.Detail.Stock) || (details instanceof DetailedInstrumentEntity.Detail.Unknown) || details == null) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* compiled from: InstrumentTradingViewModel.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0007\u001a\u00020\b*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\nR\u0015\u0010\u000b\u001a\u00020\f*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u0011*\u00020\r8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u0017*\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\b*\u00020\u001d8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/activity/InstrumentTradingViewModel$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "isClosedOrHalted", "", "Lcom/moneyfarm/sections/instrument/trading/model/MarketStatus;", "(Lcom/moneyfarm/sections/instrument/trading/model/MarketStatus;)Z", "latestPriceRounded", "Ljava/math/BigDecimal;", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getLatestPriceRounded", "(Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;)Ljava/math/BigDecimal;", "defaultLimitOrderExpiryConfig", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", "getDefaultLimitOrderExpiryConfig$annotations", "(Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;)V", "getDefaultLimitOrderExpiryConfig", "(Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;)Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", "timeInForce", "Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "getTimeInForce$annotations", "(Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;)V", "getTimeInForce", "(Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;)Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "skipCashAvailability", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "getSkipCashAvailability$annotations", "(Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;)V", "getSkipCashAvailability", "(Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;)Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getDefaultLimitOrderExpiryConfig$annotations(StockDetailUIModel stockDetailUIModel) {
        }

        public static /* synthetic */ void getSkipCashAvailability$annotations(TradingOrderTypeConfigUIState.Type type) {
        }

        public static /* synthetic */ void getTimeInForce$annotations(OrderExpiryConfigModel orderExpiryConfigModel) {
        }

        private Companion() {
        }

        public final boolean isClosedOrHalted(MarketStatus marketStatus) {
            Intrinsics.checkNotNullParameter(marketStatus, "<this>");
            return ArraysKt.contains(new MarketStatus[]{MarketStatus.Closed, MarketStatus.Halted}, marketStatus);
        }

        public final BigDecimal getLatestPriceRounded(StockDetailUIModel stockDetailUIModel) {
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "<this>");
            return new BigDecimal(String.valueOf(DoubleExtensions.INSTANCE.round(stockDetailUIModel.getLatestPrice(), 4)));
        }

        public final OrderExpiryConfigModel getDefaultLimitOrderExpiryConfig(StockDetailUIModel stockDetailUIModel) {
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "<this>");
            if (stockDetailUIModel.getAssetType() == AssetTypeEntity.BOND) {
                return OrderExpiryConfigModel.Day.INSTANCE;
            }
            return OrderExpiryConfigModel.GoodTillCancelled.INSTANCE;
        }

        public final TradingTimeInForce getTimeInForce(OrderExpiryConfigModel orderExpiryConfigModel) {
            Intrinsics.checkNotNullParameter(orderExpiryConfigModel, "<this>");
            if (Intrinsics.areEqual(orderExpiryConfigModel, OrderExpiryConfigModel.Day.INSTANCE)) {
                return TradingTimeInForce.Day;
            }
            if (Intrinsics.areEqual(orderExpiryConfigModel, OrderExpiryConfigModel.GoodTillCancelled.INSTANCE)) {
                return TradingTimeInForce.GoodTillCancel;
            }
            if (orderExpiryConfigModel instanceof OrderExpiryConfigModel.GoodTillDate) {
                return TradingTimeInForce.GoodTillDate;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final boolean getSkipCashAvailability(TradingOrderTypeConfigUIState.Type type) {
            Intrinsics.checkNotNullParameter(type, "<this>");
            return type instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder;
        }
    }
}
