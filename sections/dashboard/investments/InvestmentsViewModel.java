package com.moneyfarm.sections.dashboard.investments;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.activity.result.ActivityResultLauncher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.webkit.Profile;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfApplication;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.entities.CuratedContentEntity;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.activities.GetActivitiesUseCase;
import com.moneyfarm.core.interactors.apppreferences.GetAppPreferencesUseCase;
import com.moneyfarm.core.interactors.lifeinsurance.LifeInsuranceApplicationBreadcrumbsUseCase;
import com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase;
import com.moneyfarm.core.interactors.thematics.ThematicThresholdUseCase;
import com.moneyfarm.core.mappers.CuratedContentMapper;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.legacy.InAppCuratedContent;
import com.moneyfarm.data.legacy.PortfolioIdToGoalId;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.publicApi.Activities;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.dialogs.PortfolioApplicationOptionsDialog;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderFrequencyTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderStatusEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PerformanceTypeEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioPerformanceEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioProductType;
import com.moneyfarm.domain.entities.portfolio.PortfolioPromotionInterestsEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.portfolio.XoPortfolioEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.domain.sorters.ProductSorters;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.performance.PerformanceTraceKey;
import com.moneyfarm.performance.wrapper.PerformanceTracer;
import com.moneyfarm.performance.wrapper.Trace;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.activities.models.Entry;
import com.moneyfarm.sections.dashboard.DashboardViewModelCommon;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.dashboard.shared.models.ActivityRow;
import com.moneyfarm.sections.dashboard.shared.models.AlertRow;
import com.moneyfarm.sections.dashboard.shared.models.EmptySectionRow;
import com.moneyfarm.sections.dashboard.shared.models.HeaderRow;
import com.moneyfarm.sections.dashboard.shared.models.NotificationRow;
import com.moneyfarm.sections.dashboard.shared.models.NotificationUpdateCardRow;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioPlaceholderRow;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioRow;
import com.moneyfarm.sections.dashboard.shared.models.RequiredActionsRow;
import com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner;
import com.moneyfarm.sections.dashboard.shared.models.ScrollableBannerComponent;
import com.moneyfarm.sections.dashboard.shared.models.SectionCtaRow;
import com.moneyfarm.sections.dashboard.shared.models.SectionTitleRow;
import com.moneyfarm.sections.dashboard.shared.models.SubSectionTitleRow;
import com.moneyfarm.sections.dashboard.shared.models.UiModelLinkSimpleCta;
import com.moneyfarm.sections.dashboard.shared.models.UiModelNotification;
import com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils;
import com.moneyfarm.sections.mfa.MFAActivity;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.sections.stories.StoriesContentType;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.common.ViewHolderNotification;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.moneyfarm.utils.MfTimeUtil;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.UrlHandler;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000ä\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ê\u00012\u00020\u0001:\bê\u0001ë\u0001ì\u0001í\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0006\u0010C\u001a\u00020%J\u0006\u0010D\u001a\u00020%J\u0016\u0010E\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010,H\u0082@¢\u0006\u0002\u0010GJ\u0014\u0010H\u001a\b\u0012\u0004\u0012\u00020I0,H\u0082@¢\u0006\u0002\u0010GJ\u001c\u0010J\u001a\b\u0012\u0004\u0012\u00020>0,2\u0006\u0010K\u001a\u00020=H\u0082@¢\u0006\u0002\u0010LJ \u0010M\u001a\b\u0012\u0004\u0012\u00020@0,2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010=H\u0082@¢\u0006\u0002\u0010LJ(\u0010N\u001a\u0014\u0012\u0004\u0012\u00020P\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0Q0O2\u0006\u0010S\u001a\u00020TH\u0082@¢\u0006\u0002\u0010UJ\u001a\u0010V\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=0OH\u0082@¢\u0006\u0002\u0010GJ\u0018\u0010W\u001a\u00020%2\u0006\u0010K\u001a\u00020=2\u0006\u0010X\u001a\u00020YH\u0002J\u0018\u0010Z\u001a\u00020%2\u0006\u0010[\u001a\u00020=2\u0006\u0010\\\u001a\u00020=H\u0002J\u0018\u0010]\u001a\u00020%2\u0006\u0010K\u001a\u00020=2\u0006\u0010^\u001a\u00020_H\u0002J\"\u0010`\u001a\u00020%2\u0006\u0010a\u001a\u00020=2\u0006\u0010b\u001a\u00020=2\b\u0010c\u001a\u0004\u0018\u00010=H\u0002J\u001a\u0010d\u001a\u00020%2\u0006\u0010a\u001a\u00020=2\b\u0010e\u001a\u0004\u0018\u00010fH\u0002J\u0010\u0010g\u001a\u00020%2\u0006\u0010a\u001a\u00020=H\u0002J^\u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0$*\u00020i2\u0006\u0010a\u001a\u00020=2\u0006\u0010b\u001a\u00020=2\f\u0010j\u001a\b\u0012\u0004\u0012\u00020-0,2&\u0010k\u001a\"\u0012\u0004\u0012\u00020m\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010o\u0012\n\u0012\b\u0012\u0004\u0012\u00020p0,0n0lH\u0002JD\u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0$*\u00020i2\u0006\u0010a\u001a\u00020=2\f\u0010j\u001a\b\u0012\u0004\u0012\u00020-0,2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020s0r2\u0006\u0010t\u001a\u00020uH\u0002J\u0018\u0010v\u001a\u00020%2\u0006\u0010w\u001a\u00020=2\u0006\u0010x\u001a\u000205H\u0002JJ\u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0$*\u00020y2\f\u0010j\u001a\b\u0012\u0004\u0012\u00020-0,2\f\u0010z\u001a\b\u0012\u0004\u0012\u00020>0,2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020@0,2\u0006\u0010X\u001a\u00020YH\u0002J\u0018\u0010|\u001a\u00020%2\u0006\u0010K\u001a\u00020=2\u0006\u0010}\u001a\u00020~H\u0007J\b\u0010\u007f\u001a\u00020%H\u0002JP\u0010\u0080\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020%0\u0081\u00010,2\r\u0010j\u001a\t\u0012\u0004\u0012\u00020-0\u0082\u00012\u0006\u0010S\u001a\u00020T2\u000f\u0010\u0083\u0001\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u00010,2\u0010\u0010\u0084\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010,H\u0002J \u0010\u0086\u0001\u001a\u00020%2\r\u0010j\u001a\t\u0012\u0004\u0012\u00020-0\u0082\u00012\u0006\u0010S\u001a\u00020TH\u0002J!\u0010\u0087\u0001\u001a\u00020%2\r\u0010j\u001a\t\u0012\u0004\u0012\u00020-0\u0082\u00012\u0007\u0010\u0088\u0001\u001a\u000205H\u0002J(\u0010\u0089\u0001\u001a\u00020%2\r\u0010j\u001a\t\u0012\u0004\u0012\u00020-0\u0082\u00012\u000e\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u008b\u00010,H\u0002J \u0010\u008c\u0001\u001a\u00020%2\r\u0010j\u001a\t\u0012\u0004\u0012\u00020-0\u0082\u00012\u0006\u0010S\u001a\u00020TH\u0002J\t\u0010\u008d\u0001\u001a\u00020%H\u0002J\t\u0010\u008e\u0001\u001a\u00020%H\u0002J\u0018\u0010\u008f\u0001\u001a\u0002052\r\u0010j\u001a\t\u0012\u0004\u0012\u00020-0\u0082\u0001H\u0002J\u0018\u0010\u0090\u0001\u001a\u0002052\r\u0010j\u001a\t\u0012\u0004\u0012\u00020-0\u0082\u0001H\u0002J\u009c\u0001\u0010\u0091\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020%0\u0081\u00010,2\r\u0010j\u001a\t\u0012\u0004\u0012\u00020-0\u0082\u00012\u0006\u0010S\u001a\u00020T2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020Y0,2\r\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020I0,2\u0019\u0010\u0093\u0001\u001a\u0014\u0012\u0004\u0012\u00020P\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0Q0O2\u0013\u0010\u0094\u0001\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=0O2\u000e\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010,2\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0082@¢\u0006\u0003\u0010\u0097\u0001J\u008c\u0001\u0010\u0098\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020%0\u0081\u00010,2\r\u0010j\u001a\t\u0012\u0004\u0012\u00020-0\u0082\u00012\u0006\u0010S\u001a\u00020T2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020Y0,2\r\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020I0,2\u0019\u0010\u0093\u0001\u001a\u0014\u0012\u0004\u0012\u00020P\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0Q0O2\u0013\u0010\u0094\u0001\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=0O2\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0082@¢\u0006\u0003\u0010\u0099\u0001J\u001c\u0010\u009a\u0001\u001a\u00030\u009b\u00012\b\u0010a\u001a\u0004\u0018\u00010=2\u0006\u0010b\u001a\u00020=H\u0002J=\u0010\u009c\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020%0\u0081\u00010,2\r\u0010j\u001a\t\u0012\u0004\u0012\u00020-0\u0082\u00012\u0006\u0010S\u001a\u00020T2\u000e\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010,H\u0002J\u0016\u0010\u009d\u0001\u001a\t\u0012\u0005\u0012\u00030\u009e\u00010,H\u0082@¢\u0006\u0002\u0010GJ(\u0010\u009f\u0001\u001a\u00020%2\r\u0010j\u001a\t\u0012\u0004\u0012\u00020-0\u0082\u00012\u000e\u0010 \u0001\u001a\t\u0012\u0005\u0012\u00030\u009e\u00010,H\u0002J,\u0010¡\u0001\u001a\u0005\u0018\u00010¢\u00012\u0006\u0010S\u001a\u00020T2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020Y0,2\u0007\u0010£\u0001\u001a\u00020=H\u0007J\u0018\u0010¤\u0001\u001a\u00020%2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020Y0,H\u0007J\t\u0010¥\u0001\u001a\u00020%H\u0007J \u0010¦\u0001\u001a\u0002052\u0006\u0010S\u001a\u00020T2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020Y0,H\u0002Jg\u0010§\u0001\u001a\u00020%2\r\u0010j\u001a\t\u0012\u0004\u0012\u00020-0\u0082\u00012\u0007\u0010¨\u0001\u001a\u0002052\u0006\u0010S\u001a\u00020T2\u000e\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010,2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020Y0,2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020@0,2\u000f\u0010©\u0001\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010,H\u0002J\u0007\u0010ª\u0001\u001a\u000203J\u0007\u0010«\u0001\u001a\u00020%J\t\u0010¬\u0001\u001a\u00020%H\u0007J\t\u0010\u00ad\u0001\u001a\u00020%H\u0007J\t\u0010®\u0001\u001a\u00020%H\u0007J\u0015\u0010¯\u0001\u001a\u00020%2\n\u0010°\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0002J\t\u0010±\u0001\u001a\u00020%H\u0002J\u0013\u0010²\u0001\u001a\u00020%2\b\u0010³\u0001\u001a\u00030´\u0001H\u0002J\t\u0010µ\u0001\u001a\u00020%H\u0002J\t\u0010¶\u0001\u001a\u00020%H\u0007J\u0014\u0010·\u0001\u001a\u0005\u0018\u00010¸\u00012\u0006\u0010S\u001a\u00020TH\u0007J\t\u0010¹\u0001\u001a\u00020%H\u0007J\t\u0010º\u0001\u001a\u00020%H\u0007J\t\u0010»\u0001\u001a\u00020%H\u0007J\t\u0010¼\u0001\u001a\u00020%H\u0007J\u0013\u0010½\u0001\u001a\u00020%2\b\u0010¾\u0001\u001a\u00030¿\u0001H\u0007J\t\u0010À\u0001\u001a\u00020%H\u0007J\t\u0010Á\u0001\u001a\u00020%H\u0007J\t\u0010Â\u0001\u001a\u00020%H\u0007J\t\u0010Ã\u0001\u001a\u00020%H\u0007J\t\u0010Ä\u0001\u001a\u00020%H\u0007J\t\u0010Å\u0001\u001a\u00020%H\u0007J\t\u0010Æ\u0001\u001a\u00020%H\u0007J\u0013\u0010Ç\u0001\u001a\u00020%\"\u0007\b\u0000\u0010È\u0001\u0018\u0001H\u0082\bJ/\u0010É\u0001\u001a\u00020%2&\u0010Ê\u0001\u001a!\u0012\u0016\u0012\u001405¢\u0006\u000f\bÌ\u0001\u0012\n\bÍ\u0001\u0012\u0005\b\b(Î\u0001\u0012\u0004\u0012\u00020%0Ë\u0001J\u0011\u0010Ï\u0001\u001a\u00020%2\u0006\u0010K\u001a\u00020=H\u0002J\u0011\u0010Ð\u0001\u001a\u00020%2\u0006\u0010K\u001a\u00020=H\u0002J\u0019\u0010Ñ\u0001\u001a\u00020%2\u0006\u0010K\u001a\u00020=2\u0006\u0010}\u001a\u00020~H\u0002J)\u0010Ò\u0001\u001a\u0002052\b\u0010Ó\u0001\u001a\u00030Ô\u00012\u0006\u0010e\u001a\u00020f2\f\u0010j\u001a\b\u0012\u0004\u0012\u00020-0,H\u0007J\u001f\u0010Õ\u0001\u001a\u00020%2\b\u0010Ó\u0001\u001a\u00030Ô\u00012\n\u0010Ö\u0001\u001a\u0005\u0018\u00010×\u0001H\u0002J\u001f\u0010Ø\u0001\u001a\u00020%2\b\u0010Ó\u0001\u001a\u00030Ô\u00012\n\u0010Ö\u0001\u001a\u0005\u0018\u00010×\u0001H\u0002J'\u0010Ù\u0001\u001a\u0005\u0018\u00010Ú\u00012\u0007\u0010Û\u0001\u001a\u00020=2\u0006\u0010K\u001a\u00020=2\b\u0010Ü\u0001\u001a\u00030Ý\u0001H\u0002J\u000f\u0010Þ\u0001\u001a\u00020%H\u0087@¢\u0006\u0002\u0010GJ#\u0010ß\u0001\u001a\u00020%2\n\u0010à\u0001\u001a\u0005\u0018\u00010á\u00012\u000e\u0010â\u0001\u001a\t\u0012\u0004\u0012\u00020=0ã\u0001J#\u0010ä\u0001\u001a\u00020%2\n\u0010à\u0001\u001a\u0005\u0018\u00010á\u00012\u000e\u0010â\u0001\u001a\t\u0012\u0004\u0012\u00020=0ã\u0001J\u0011\u0010å\u0001\u001a\u00020%2\b\u0010³\u0001\u001a\u00030æ\u0001J\u0011\u0010ç\u0001\u001a\u00020%2\b\u0010è\u0001\u001a\u00030é\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R \u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0$0+X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0$0/¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00104\u001a\b\u0012\u0004\u0012\u0002050/8F¢\u0006\u0006\u001a\u0004\b6\u00101R\u0016\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080/¢\u0006\b\n\u0000\u001a\u0004\b:\u00101R \u0010;\u001a\u0014\u0012\u0004\u0012\u00020=\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0,0<X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010?\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010=\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0,0<X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006î\u0001"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "paymentRepository", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "curatedContentMapper", "Lcom/moneyfarm/core/mappers/CuratedContentMapper;", "getAppPreferencesUseCase", "Lcom/moneyfarm/core/interactors/apppreferences/GetAppPreferencesUseCase;", "getActivitiesUseCase", "Lcom/moneyfarm/core/interactors/activities/GetActivitiesUseCase;", "thematicThresholdUseCase", "Lcom/moneyfarm/core/interactors/thematics/ThematicThresholdUseCase;", "lifeInsuranceRepository", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", "lifeInsuranceApplicationBreadcrumbsUseCase", "Lcom/moneyfarm/core/interactors/lifeinsurance/LifeInsuranceApplicationBreadcrumbsUseCase;", "investmentsQuickActionsUseCase", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsQuickActionsUseCase;", "firebasePerfWrapper", "Lcom/moneyfarm/performance/wrapper/PerformanceTracer;", "requiredActionsUseCase", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/domain/repository/PaymentRepository;Lcom/moneyfarm/core/mappers/CuratedContentMapper;Lcom/moneyfarm/core/interactors/apppreferences/GetAppPreferencesUseCase;Lcom/moneyfarm/core/interactors/activities/GetActivitiesUseCase;Lcom/moneyfarm/core/interactors/thematics/ThematicThresholdUseCase;Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;Lcom/moneyfarm/core/interactors/lifeinsurance/LifeInsuranceApplicationBreadcrumbsUseCase;Lcom/moneyfarm/sections/dashboard/investments/InvestmentsQuickActionsUseCase;Lcom/moneyfarm/performance/wrapper/PerformanceTracer;Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase;)V", "uiLoadingTracer", "Lcom/moneyfarm/performance/wrapper/Trace;", "mLoadingLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "loadingLiveData", "Landroidx/lifecycle/LiveData;", "getLoadingLiveData", "()Landroidx/lifecycle/LiveData;", "mDashboardCardsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "dashboardCardsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getDashboardCardsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "mDashboardStatus", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$DashboardStatus;", "privateModeFlow", "", "getPrivateModeFlow", "_userPackageFlow", "Lcom/moneyfarm/domain/entities/user/UserEntity$CustomerPackage;", "userPackageFlow", "getUserPackageFlow", "mCachedPaymentOrders", "", "", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;", "mCachedInvestmentOrders", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity$InvestmentOrder;", "thematicInvestmentThreshold", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "clearPortfolios", "fetchDashboardCards", "fetchInAppCuratedContents", "Lcom/moneyfarm/data/legacy/InAppCuratedContent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPayments", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity;", "fetchPaymentOrders", "portfolioId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchInvestmentOrders", "fetchSuggestionRules", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioProductType;", "", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "(Lcom/moneyfarm/domain/entities/user/UserEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPortfolioIdToGoalId", "getPortfolioAdditionalInfo", "account", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "showTodoBottomSheet", "title", "markdown", "fetchPortfolioAddFundsStatus", "investmentType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "fetchLifeInsuranceStatus", "applicationId", "portfolioName", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "fetchApplicationStatus", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "updateApplicationRowToLoading", "update", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow;", "viewHoldersList", "breadcrumbsResult", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lkotlin/Pair;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Breadcrumb;", OnfidoLauncher.KEY_RESULT, "Lcom/moneyfarm/data/utils/ApiResult;", "Lcom/moneyfarm/data/legacy/Wizard;", "wizardType", "Lcom/moneyfarm/data/legacy/Wizard$Type;", "updateApplicationRowExpandedState", "applicationRowId", "isExpanded", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioRow;", "paymentOrders", "investmentOrders", "cancelDisinvestment", "disinvestmentRequest", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "showCancelDisinvestmentSuccessBottomSheet", "addHeader", "Lkotlin/Function0;", "", "accounts", "applications", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "addInvestibleCash", "addAccountsWarning", "hasAccountsFetchErrors", "addRequiredActions", "requiredActions", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "addNotifications", "reloadInvestmentsDetailsHistoricalValue", "fetchInvestmentsDetailsHistoricalValue", "addGeneralPersonalDetailsUpdate", "addSustainabilityAssessment", "addInvestments", "payments", "suggestionRules", "portfolioIdToGoalId", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/user/UserEntity;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addPortfolios", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/user/UserEntity;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeleteCta", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;", "addPortfolioApplications", "fetchActivities", "Lcom/moneyfarm/sections/activities/models/Entry;", "addActivities", "activities", "getISACountdownBanner", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$TaxCountdownBanner;", "expireDate", "tapOnISABanner", "onDismissISABanner", "showGSProductInterest", "addScrollableComponentBanner", "hasAvailableCash", "curatedContents", "getDashboardStatus", "changePrivateModeStatus", "openRecurringInvestmentStory", "dismissRecurringInvestmentBanner", "removeRecurringInvestmentCard", "openAdviceAndExecutionStory", "portfolioApplication", "dismissAdviceAndExecutionBanner", "openShareInvestingStory", UrlHandler.ACTION, "Lcom/moneyfarm/router/AppRoute$ModalRouteShareInvestingStories$Action;", "dismissShareInvestingBanner", "removeCuratedContentBanner", "getIsaCashBanner", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$IsaCashBanner;", "openIsaCashStory", "removeIsaCashBanner", "openJISAStory", "removeJISABanner", "openLiquidityPlusStory", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "removeLiquidityPlusBanner", "openESGStory", "removeESGCard", "openThematicInvestingStory", "removeThematicInvestmentBanner", "openLifeInsuranceStory", "removeLifeInsuranceBanner", "removeScrollableBannerItem", ExifInterface.GPS_DIRECTION_TRUE, "onRefresh", "onEnd", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "success", "onTopUp", "onReviewRecommendation", "onCancelDisinvestment", "shouldShowPerformanceAlert", "portfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "navigateToPortfolioDetail", "paymentStatus", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;", "onDismissPerformanceAlert", "getDiscoverProductCta", "Lcom/moneyfarm/ui/models/UiModelCta;", "productId", "investmentStrategy", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "fetchThematicInvestmentThreshold", "checkMfaDeviceEnroll", "activity", "Landroid/app/Activity;", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "onMfaDeviceEnroll", "onAction", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "onDashboardVariant", "variant", "Lcom/moneyfarm/router/AppRoute$RouteToDashboard$VariantType;", "Companion", "ScrollableBannersOrder", "DashboardStatus", "InvestmentsAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InvestmentsViewModel extends MfViewModel {
    public static final int ACTIVITIES_PREVIEW = 3;
    private static final String APPLICATION_ID_PARAM_KEY = "applicationId";
    private static final String PORTFOLIO_ID_PARAM_KEY = "portfolioId";
    public static final double RECURRING_INVESTMENT_BANNER_PRICE_LIMIT = 500.0d;
    private final MutableStateFlow<UserEntity.CustomerPackage> _userPackageFlow;
    private final CuratedContentMapper curatedContentMapper;
    private final StateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> dashboardCardsFlow;
    private final Datamanager dataManager;
    private final GetActivitiesUseCase getActivitiesUseCase;
    private final GetAppPreferencesUseCase getAppPreferencesUseCase;
    private final InvestmentsQuickActionsUseCase investmentsQuickActionsUseCase;
    private final LifeInsuranceApplicationBreadcrumbsUseCase lifeInsuranceApplicationBreadcrumbsUseCase;
    private final LifeInsuranceRepository lifeInsuranceRepository;
    private final LiveData<LiveDataResult<Unit>> loadingLiveData;
    private final Map<String, List<InvestmentOrdersEntity.InvestmentOrder>> mCachedInvestmentOrders;
    private final Map<String, List<PaymentOrderEntity>> mCachedPaymentOrders;
    private final MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mDashboardCardsFlow;
    private DashboardStatus mDashboardStatus;
    private final MutableLiveData<LiveDataResult<Unit>> mLoadingLiveData;
    private final PaymentRepository paymentRepository;
    private final PreferencesManager preferencesManager;
    private final RequiredActionsUseCase requiredActionsUseCase;
    private PortfolioConstraintAmountRange thematicInvestmentThreshold;
    private final ThematicThresholdUseCase thematicThresholdUseCase;
    private final Trackers trackers;
    private final Trace uiLoadingTracer;
    private final UserDataSource userDataSource;
    private final StateFlow<UserEntity.CustomerPackage> userPackageFlow;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<ProductEntity> performanceAlertDisabledProducts = CollectionsKt.listOf((Object[]) new ProductEntity[]{ProductEntity.IsaCash, ProductEntity.LifeInsuranceDiscretionary, ProductEntity.PipDiscretionary});

    /* compiled from: InvestmentsViewModel.kt */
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
            int[] iArr = new int[PortfolioProductType.values().length];
            try {
                iArr[PortfolioProductType.MfmGbGia.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioProductType.MfmGbIsa.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioProductType.MfmGbSipp.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PlatformEntity.values().length];
            try {
                iArr2[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ProductEntity.values().length];
            try {
                iArr3[ProductEntity.IsaCash.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[ProductEntity.GiaExecutionOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[ProductEntity.IsaExecutionOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[ProductEntity.LifeInsuranceDiscretionary.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[ProductEntity.SIPPDiscretionaryV2FAD.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[ProductEntity.GiaAdviceAndExecution.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[ProductEntity.Unknown.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[ProductEntity.GiaAdvisory.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[ProductEntity.GiaDiscretionary.ordinal()] = 10;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[ProductEntity.IsaDiscretionary.ordinal()] = 11;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[ProductEntity.JisaDiscretionary.ordinal()] = 12;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[ProductEntity.PipDiscretionary.ordinal()] = 13;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[ProductEntity.SIPPDiscretionary.ordinal()] = 14;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[PerformanceType.values().length];
            try {
                iArr4[PerformanceType.TimeWeighted.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[PerformanceType.MoneyWeighted.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[InvestmentStrategyEntity.values().length];
            try {
                iArr5[InvestmentStrategyEntity.XO.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[InvestmentStrategyEntity.Discretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[InvestmentStrategyEntity.Advisory.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[InvestmentStrategyEntity.AdviceAndExecution.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[ScrollableBannersOrder.values().length];
            try {
                iArr6[ScrollableBannersOrder.AdviceAndExecution.ordinal()] = 1;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr6[ScrollableBannersOrder.CuratedContents.ordinal()] = 2;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr6[ScrollableBannersOrder.ESG.ordinal()] = 3;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[ScrollableBannersOrder.IsaCash.ordinal()] = 4;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[ScrollableBannersOrder.JISA.ordinal()] = 5;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr6[ScrollableBannersOrder.LiquidityPlus.ordinal()] = 6;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr6[ScrollableBannersOrder.RecurringInvestment.ordinal()] = 7;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr6[ScrollableBannersOrder.ShareInvesting.ordinal()] = 8;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr6[ScrollableBannersOrder.Tax.ordinal()] = 9;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr6[ScrollableBannersOrder.ThematicInvesting.ordinal()] = 10;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr6[ScrollableBannersOrder.LifeInsurance.ordinal()] = 11;
            } catch (NoSuchFieldError unused36) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[AppRoute.RouteToDashboard.VariantType.values().length];
            try {
                iArr7[AppRoute.RouteToDashboard.VariantType.InviteAFriend.ordinal()] = 1;
            } catch (NoSuchFieldError unused37) {
            }
            $EnumSwitchMapping$6 = iArr7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cancelDisinvestment$lambda$27(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDashboardVariant$lambda$136(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCancelDisinvestmentSuccessBottomSheet$lambda$28(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTodoBottomSheet$lambda$8(View view) {
    }

    public InvestmentsViewModel(UserDataSource userDataSource, PreferencesManager preferencesManager, Datamanager dataManager, Trackers trackers, PaymentRepository paymentRepository, CuratedContentMapper curatedContentMapper, GetAppPreferencesUseCase getAppPreferencesUseCase, GetActivitiesUseCase getActivitiesUseCase, ThematicThresholdUseCase thematicThresholdUseCase, LifeInsuranceRepository lifeInsuranceRepository, LifeInsuranceApplicationBreadcrumbsUseCase lifeInsuranceApplicationBreadcrumbsUseCase, InvestmentsQuickActionsUseCase investmentsQuickActionsUseCase, PerformanceTracer firebasePerfWrapper, RequiredActionsUseCase requiredActionsUseCase) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(paymentRepository, "paymentRepository");
        Intrinsics.checkNotNullParameter(curatedContentMapper, "curatedContentMapper");
        Intrinsics.checkNotNullParameter(getAppPreferencesUseCase, "getAppPreferencesUseCase");
        Intrinsics.checkNotNullParameter(getActivitiesUseCase, "getActivitiesUseCase");
        Intrinsics.checkNotNullParameter(thematicThresholdUseCase, "thematicThresholdUseCase");
        Intrinsics.checkNotNullParameter(lifeInsuranceRepository, "lifeInsuranceRepository");
        Intrinsics.checkNotNullParameter(lifeInsuranceApplicationBreadcrumbsUseCase, "lifeInsuranceApplicationBreadcrumbsUseCase");
        Intrinsics.checkNotNullParameter(investmentsQuickActionsUseCase, "investmentsQuickActionsUseCase");
        Intrinsics.checkNotNullParameter(firebasePerfWrapper, "firebasePerfWrapper");
        Intrinsics.checkNotNullParameter(requiredActionsUseCase, "requiredActionsUseCase");
        this.userDataSource = userDataSource;
        this.preferencesManager = preferencesManager;
        this.dataManager = dataManager;
        this.trackers = trackers;
        this.paymentRepository = paymentRepository;
        this.curatedContentMapper = curatedContentMapper;
        this.getAppPreferencesUseCase = getAppPreferencesUseCase;
        this.getActivitiesUseCase = getActivitiesUseCase;
        this.thematicThresholdUseCase = thematicThresholdUseCase;
        this.lifeInsuranceRepository = lifeInsuranceRepository;
        this.lifeInsuranceApplicationBreadcrumbsUseCase = lifeInsuranceApplicationBreadcrumbsUseCase;
        this.investmentsQuickActionsUseCase = investmentsQuickActionsUseCase;
        this.requiredActionsUseCase = requiredActionsUseCase;
        this.uiLoadingTracer = firebasePerfWrapper.newTrace(PerformanceTraceKey.UiDashboardLoading.INSTANCE);
        MutableLiveData<LiveDataResult<Unit>> mutableLiveData = new MutableLiveData<>();
        this.mLoadingLiveData = mutableLiveData;
        this.loadingLiveData = mutableLiveData;
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> MutableStateFlow = StateFlowKt.MutableStateFlow(new LiveDataResult.Loading(false, null, 3, null));
        this.mDashboardCardsFlow = MutableStateFlow;
        this.dashboardCardsFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.mDashboardStatus = DashboardStatus.Default;
        MutableStateFlow<UserEntity.CustomerPackage> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._userPackageFlow = MutableStateFlow2;
        this.userPackageFlow = FlowKt.asStateFlow(MutableStateFlow2);
        this.mCachedPaymentOrders = new LinkedHashMap();
        this.mCachedInvestmentOrders = new LinkedHashMap();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    /* compiled from: InvestmentsViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$Companion;", "", "<init>", "()V", "RECURRING_INVESTMENT_BANNER_PRICE_LIMIT", "", "getRECURRING_INVESTMENT_BANNER_PRICE_LIMIT$annotations", "APPLICATION_ID_PARAM_KEY", "", "PORTFOLIO_ID_PARAM_KEY", "ACTIVITIES_PREVIEW", "", "getACTIVITIES_PREVIEW$annotations", "performanceAlertDisabledProducts", "", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getACTIVITIES_PREVIEW$annotations() {
        }

        public static /* synthetic */ void getRECURRING_INVESTMENT_BANNER_PRICE_LIMIT$annotations() {
        }

        private Companion() {
        }
    }

    public final LiveData<LiveDataResult<Unit>> getLoadingLiveData() {
        return this.loadingLiveData;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InvestmentsViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$ScrollableBannersOrder;", "", "<init>", "(Ljava/lang/String;I)V", "CuratedContents", "IsaCash", "Tax", "AdviceAndExecution", "ShareInvesting", "LiquidityPlus", "LifeInsurance", "ThematicInvesting", "RecurringInvestment", "JISA", "ESG", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ScrollableBannersOrder {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ScrollableBannersOrder[] $VALUES;
        public static final ScrollableBannersOrder CuratedContents = new ScrollableBannersOrder("CuratedContents", 0);
        public static final ScrollableBannersOrder IsaCash = new ScrollableBannersOrder("IsaCash", 1);
        public static final ScrollableBannersOrder Tax = new ScrollableBannersOrder("Tax", 2);
        public static final ScrollableBannersOrder AdviceAndExecution = new ScrollableBannersOrder("AdviceAndExecution", 3);
        public static final ScrollableBannersOrder ShareInvesting = new ScrollableBannersOrder("ShareInvesting", 4);
        public static final ScrollableBannersOrder LiquidityPlus = new ScrollableBannersOrder("LiquidityPlus", 5);
        public static final ScrollableBannersOrder LifeInsurance = new ScrollableBannersOrder("LifeInsurance", 6);
        public static final ScrollableBannersOrder ThematicInvesting = new ScrollableBannersOrder("ThematicInvesting", 7);
        public static final ScrollableBannersOrder RecurringInvestment = new ScrollableBannersOrder("RecurringInvestment", 8);
        public static final ScrollableBannersOrder JISA = new ScrollableBannersOrder("JISA", 9);
        public static final ScrollableBannersOrder ESG = new ScrollableBannersOrder("ESG", 10);

        private static final /* synthetic */ ScrollableBannersOrder[] $values() {
            return new ScrollableBannersOrder[]{CuratedContents, IsaCash, Tax, AdviceAndExecution, ShareInvesting, LiquidityPlus, LifeInsurance, ThematicInvesting, RecurringInvestment, JISA, ESG};
        }

        public static EnumEntries<ScrollableBannersOrder> getEntries() {
            return $ENTRIES;
        }

        public static ScrollableBannersOrder valueOf(String str) {
            return (ScrollableBannersOrder) Enum.valueOf(ScrollableBannersOrder.class, str);
        }

        public static ScrollableBannersOrder[] values() {
            return (ScrollableBannersOrder[]) $VALUES.clone();
        }

        private ScrollableBannersOrder(String str, int i) {
        }

        static {
            ScrollableBannersOrder[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InvestmentsViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$DashboardStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "HardLockDuePersonalDetailsUpdates", "SuitabilityAssessmentReview", Profile.DEFAULT_PROFILE_NAME, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class DashboardStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DashboardStatus[] $VALUES;
        public static final DashboardStatus Empty = new DashboardStatus("Empty", 0);
        public static final DashboardStatus HardLockDuePersonalDetailsUpdates = new DashboardStatus("HardLockDuePersonalDetailsUpdates", 1);
        public static final DashboardStatus SuitabilityAssessmentReview = new DashboardStatus("SuitabilityAssessmentReview", 2);
        public static final DashboardStatus Default = new DashboardStatus(Profile.DEFAULT_PROFILE_NAME, 3);

        private static final /* synthetic */ DashboardStatus[] $values() {
            return new DashboardStatus[]{Empty, HardLockDuePersonalDetailsUpdates, SuitabilityAssessmentReview, Default};
        }

        public static EnumEntries<DashboardStatus> getEntries() {
            return $ENTRIES;
        }

        public static DashboardStatus valueOf(String str) {
            return (DashboardStatus) Enum.valueOf(DashboardStatus.class, str);
        }

        public static DashboardStatus[] values() {
            return (DashboardStatus[]) $VALUES.clone();
        }

        private DashboardStatus(String str, int i) {
        }

        static {
            DashboardStatus[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final StateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> getDashboardCardsFlow() {
        return this.dashboardCardsFlow;
    }

    public final StateFlow<Boolean> getPrivateModeFlow() {
        return this.preferencesManager.getPrivateModeFlow();
    }

    public final StateFlow<UserEntity.CustomerPackage> getUserPackageFlow() {
        return this.userPackageFlow;
    }

    /* compiled from: InvestmentsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$1", f = "InvestmentsViewModel.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> dashboardCardsFlow = InvestmentsViewModel.this.getDashboardCardsFlow();
                final InvestmentsViewModel investmentsViewModel = InvestmentsViewModel.this;
                this.label = 1;
                if (dashboardCardsFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LiveDataResult<List<AbsDashboardViewHolderModel>>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(LiveDataResult<List<AbsDashboardViewHolderModel>> liveDataResult, Continuation<? super Unit> continuation) {
                        if (!(liveDataResult instanceof LiveDataResult.Loading) && !(liveDataResult instanceof LiveDataResult.ErrorException) && !(liveDataResult instanceof LiveDataResult.Failure)) {
                            if (!(liveDataResult instanceof LiveDataResult.Success)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Iterable iterable = (Iterable) ((LiveDataResult.Success) liveDataResult).getData();
                            ArrayList arrayList = new ArrayList();
                            for (T t : iterable) {
                                AbsDashboardViewHolderModel absDashboardViewHolderModel = (AbsDashboardViewHolderModel) t;
                                if ((absDashboardViewHolderModel instanceof PortfolioApplicationRow) || (absDashboardViewHolderModel instanceof PortfolioRow)) {
                                    arrayList.add(t);
                                }
                            }
                            ArrayList arrayList2 = arrayList;
                            InvestmentsViewModel.this.uiLoadingTracer.putAttribute("number_of_portfolios", String.valueOf(arrayList2.size()));
                            ArrayList arrayList3 = arrayList2;
                            boolean z = true;
                            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                                Iterator<T> it = arrayList3.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    if (((AbsDashboardViewHolderModel) it.next()).getState() != ViewHolderState.READY) {
                                        z = false;
                                        break;
                                    }
                                }
                            }
                            InvestmentsViewModel investmentsViewModel2 = InvestmentsViewModel.this;
                            if (z) {
                                investmentsViewModel2.uiLoadingTracer.stop();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void clearPortfolios() {
        this.userDataSource.clearPortfolios();
        this.mCachedPaymentOrders.clear();
        this.mCachedInvestmentOrders.clear();
    }

    public final void fetchDashboardCards() {
        this.uiLoadingTracer.start();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InvestmentsViewModel$fetchDashboardCards$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchInAppCuratedContents(Continuation<? super List<InAppCuratedContent>> continuation) {
        InvestmentsViewModel$fetchInAppCuratedContents$1 investmentsViewModel$fetchInAppCuratedContents$1;
        int i;
        ApiResult apiResult;
        if (continuation instanceof InvestmentsViewModel$fetchInAppCuratedContents$1) {
            investmentsViewModel$fetchInAppCuratedContents$1 = (InvestmentsViewModel$fetchInAppCuratedContents$1) continuation;
            if ((investmentsViewModel$fetchInAppCuratedContents$1.label & Integer.MIN_VALUE) != 0) {
                investmentsViewModel$fetchInAppCuratedContents$1.label -= Integer.MIN_VALUE;
                Object obj = investmentsViewModel$fetchInAppCuratedContents$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = investmentsViewModel$fetchInAppCuratedContents$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Datamanager datamanager = this.dataManager;
                    investmentsViewModel$fetchInAppCuratedContents$1.label = 1;
                    obj = datamanager.getCuratedContents(investmentsViewModel$fetchInAppCuratedContents$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                apiResult = (ApiResult) obj;
                if (!(apiResult instanceof ApiResult.Error)) {
                    return null;
                }
                if (apiResult instanceof ApiResult.Success) {
                    return (List) ((ApiResult.Success) apiResult).getValue();
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        investmentsViewModel$fetchInAppCuratedContents$1 = new InvestmentsViewModel$fetchInAppCuratedContents$1(this, continuation);
        Object obj2 = investmentsViewModel$fetchInAppCuratedContents$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = investmentsViewModel$fetchInAppCuratedContents$1.label;
        if (i != 0) {
        }
        apiResult = (ApiResult) obj2;
        if (!(apiResult instanceof ApiResult.Error)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPayments(Continuation<? super List<PaymentEntity>> continuation) {
        InvestmentsViewModel$fetchPayments$1 investmentsViewModel$fetchPayments$1;
        int i;
        Either either;
        if (continuation instanceof InvestmentsViewModel$fetchPayments$1) {
            investmentsViewModel$fetchPayments$1 = (InvestmentsViewModel$fetchPayments$1) continuation;
            if ((investmentsViewModel$fetchPayments$1.label & Integer.MIN_VALUE) != 0) {
                investmentsViewModel$fetchPayments$1.label -= Integer.MIN_VALUE;
                Object obj = investmentsViewModel$fetchPayments$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = investmentsViewModel$fetchPayments$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PaymentRepository paymentRepository = this.paymentRepository;
                    investmentsViewModel$fetchPayments$1.label = 1;
                    obj = paymentRepository.getPayments(investmentsViewModel$fetchPayments$1);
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
                if (!(either instanceof Either.Left)) {
                    return CollectionsKt.emptyList();
                }
                if (either instanceof Either.Right) {
                    return (List) ((Either.Right) either).getValue();
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        investmentsViewModel$fetchPayments$1 = new InvestmentsViewModel$fetchPayments$1(this, continuation);
        Object obj2 = investmentsViewModel$fetchPayments$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = investmentsViewModel$fetchPayments$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Left)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPaymentOrders(String str, Continuation<? super List<PaymentOrderEntity>> continuation) {
        InvestmentsViewModel$fetchPaymentOrders$1 investmentsViewModel$fetchPaymentOrders$1;
        int i;
        String str2;
        Either either;
        if (continuation instanceof InvestmentsViewModel$fetchPaymentOrders$1) {
            investmentsViewModel$fetchPaymentOrders$1 = (InvestmentsViewModel$fetchPaymentOrders$1) continuation;
            if ((investmentsViewModel$fetchPaymentOrders$1.label & Integer.MIN_VALUE) != 0) {
                investmentsViewModel$fetchPaymentOrders$1.label -= Integer.MIN_VALUE;
                InvestmentsViewModel$fetchPaymentOrders$1 investmentsViewModel$fetchPaymentOrders$12 = investmentsViewModel$fetchPaymentOrders$1;
                Object obj = investmentsViewModel$fetchPaymentOrders$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = investmentsViewModel$fetchPaymentOrders$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PaymentRepository paymentRepository = this.paymentRepository;
                    Integer boxInt = Boxing.boxInt(0);
                    Set of = SetsKt.setOf((Object[]) new PaymentOrderStatusEntity[]{PaymentOrderStatusEntity.Accepted, PaymentOrderStatusEntity.Authorised, PaymentOrderStatusEntity.Completed, PaymentOrderStatusEntity.Confirmed});
                    Set of2 = SetsKt.setOf(PaymentOrderFrequencyTypeEntity.Monthly);
                    Set emptySet = SetsKt.emptySet();
                    investmentsViewModel$fetchPaymentOrders$12.L$0 = str;
                    investmentsViewModel$fetchPaymentOrders$12.label = 1;
                    obj = PaymentRepository.getPaymentOrders$default(paymentRepository, boxInt, null, str, of, of2, emptySet, investmentsViewModel$fetchPaymentOrders$12, 2, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = str;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = (String) investmentsViewModel$fetchPaymentOrders$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Left)) {
                    return CollectionsKt.emptyList();
                }
                if (!(either instanceof Either.Right)) {
                    throw new NoWhenBranchMatchedException();
                }
                List<PaymentOrderEntity> items = ((PaginateEntity) ((Either.Right) either).getValue()).getItems();
                this.mCachedPaymentOrders.put(str2, items);
                return items;
            }
        }
        investmentsViewModel$fetchPaymentOrders$1 = new InvestmentsViewModel$fetchPaymentOrders$1(this, continuation);
        InvestmentsViewModel$fetchPaymentOrders$1 investmentsViewModel$fetchPaymentOrders$122 = investmentsViewModel$fetchPaymentOrders$1;
        Object obj2 = investmentsViewModel$fetchPaymentOrders$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = investmentsViewModel$fetchPaymentOrders$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Left)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchInvestmentOrders(String str, Continuation<? super List<InvestmentOrdersEntity.InvestmentOrder>> continuation) {
        InvestmentsViewModel$fetchInvestmentOrders$1 investmentsViewModel$fetchInvestmentOrders$1;
        int i;
        Either either;
        if (continuation instanceof InvestmentsViewModel$fetchInvestmentOrders$1) {
            investmentsViewModel$fetchInvestmentOrders$1 = (InvestmentsViewModel$fetchInvestmentOrders$1) continuation;
            if ((investmentsViewModel$fetchInvestmentOrders$1.label & Integer.MIN_VALUE) != 0) {
                investmentsViewModel$fetchInvestmentOrders$1.label -= Integer.MIN_VALUE;
                Object obj = investmentsViewModel$fetchInvestmentOrders$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = investmentsViewModel$fetchInvestmentOrders$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PaymentRepository paymentRepository = this.paymentRepository;
                    investmentsViewModel$fetchInvestmentOrders$1.L$0 = str;
                    investmentsViewModel$fetchInvestmentOrders$1.label = 1;
                    obj = paymentRepository.getInvestmentOrders(true, str, investmentsViewModel$fetchInvestmentOrders$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) investmentsViewModel$fetchInvestmentOrders$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Left)) {
                    return CollectionsKt.emptyList();
                }
                if (!(either instanceof Either.Right)) {
                    throw new NoWhenBranchMatchedException();
                }
                List<InvestmentOrdersEntity.InvestmentOrder> items = ((InvestmentOrdersEntity) ((Either.Right) either).getValue()).getItems();
                this.mCachedInvestmentOrders.put(str, items);
                return items;
            }
        }
        investmentsViewModel$fetchInvestmentOrders$1 = new InvestmentsViewModel$fetchInvestmentOrders$1(this, continuation);
        Object obj2 = investmentsViewModel$fetchInvestmentOrders$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = investmentsViewModel$fetchInvestmentOrders$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Left)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object fetchInvestmentOrders$default(InvestmentsViewModel investmentsViewModel, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return investmentsViewModel.fetchInvestmentOrders(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x014e, code lost:
    
        if (r6 == r3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0150, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x008e, code lost:
    
        if (r1 == r3) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x014e -> B:11:0x0151). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchSuggestionRules(UserEntity userEntity, Continuation<? super Map<PortfolioProductType, PortfolioConstraintCreation[]>> continuation) {
        InvestmentsViewModel$fetchSuggestionRules$1 investmentsViewModel$fetchSuggestionRules$1;
        int i;
        UserEntity userEntity2;
        List<AccountEntity> list;
        Collection arrayList;
        Iterable iterable;
        Iterable iterable2;
        Iterable iterable3;
        Iterator it;
        int i2;
        int i3;
        UserEntity userEntity3;
        int i4;
        int i5;
        Map map;
        Pair pair;
        InvestmentsViewModel investmentsViewModel = this;
        if (continuation instanceof InvestmentsViewModel$fetchSuggestionRules$1) {
            investmentsViewModel$fetchSuggestionRules$1 = (InvestmentsViewModel$fetchSuggestionRules$1) continuation;
            if ((investmentsViewModel$fetchSuggestionRules$1.label & Integer.MIN_VALUE) != 0) {
                investmentsViewModel$fetchSuggestionRules$1.label -= Integer.MIN_VALUE;
                Object obj = investmentsViewModel$fetchSuggestionRules$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = investmentsViewModel$fetchSuggestionRules$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (FeatureProviders.INSTANCE.isEnabled(new Feature.DashboardMinInvestmentNotification())) {
                        UserDataSource userDataSource = investmentsViewModel.userDataSource;
                        userEntity2 = userEntity;
                        investmentsViewModel$fetchSuggestionRules$1.L$0 = userEntity2;
                        investmentsViewModel$fetchSuggestionRules$1.label = 1;
                        obj = userDataSource.getAccounts(investmentsViewModel$fetchSuggestionRules$1);
                    } else {
                        return MapsKt.emptyMap();
                    }
                } else if (i == 1) {
                    userEntity2 = (UserEntity) investmentsViewModel$fetchSuggestionRules$1.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i6 = investmentsViewModel$fetchSuggestionRules$1.I$4;
                    int i7 = investmentsViewModel$fetchSuggestionRules$1.I$3;
                    i4 = investmentsViewModel$fetchSuggestionRules$1.I$2;
                    i2 = investmentsViewModel$fetchSuggestionRules$1.I$1;
                    i3 = investmentsViewModel$fetchSuggestionRules$1.I$0;
                    PortfolioProductType portfolioProductType = (PortfolioProductType) investmentsViewModel$fetchSuggestionRules$1.L$8;
                    Object obj2 = investmentsViewModel$fetchSuggestionRules$1.L$7;
                    Object obj3 = investmentsViewModel$fetchSuggestionRules$1.L$6;
                    it = (Iterator) investmentsViewModel$fetchSuggestionRules$1.L$5;
                    iterable = (Iterable) investmentsViewModel$fetchSuggestionRules$1.L$4;
                    arrayList = (Collection) investmentsViewModel$fetchSuggestionRules$1.L$3;
                    iterable2 = (Iterable) investmentsViewModel$fetchSuggestionRules$1.L$2;
                    iterable3 = (Iterable) investmentsViewModel$fetchSuggestionRules$1.L$1;
                    userEntity3 = (UserEntity) investmentsViewModel$fetchSuggestionRules$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    Object portfolioSuggestionRules = obj;
                    char c = 2;
                    Either either = (Either) portfolioSuggestionRules;
                    if (either instanceof Either.Right) {
                        pair = TuplesKt.to(portfolioProductType, PortfolioConstraintCreation.INSTANCE.parseConstraints((Map) ((Either.Right) either).getValue()));
                    } else {
                        if (!(either instanceof Either.Left)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                    investmentsViewModel = this;
                    if (!it.hasNext()) {
                        Object next = it.next();
                        portfolioProductType = (PortfolioProductType) next;
                        Datamanager datamanager = investmentsViewModel.dataManager;
                        String key = portfolioProductType.getKey();
                        investmentsViewModel$fetchSuggestionRules$1.L$0 = SpillingKt.nullOutSpilledVariable(userEntity3);
                        investmentsViewModel$fetchSuggestionRules$1.L$1 = SpillingKt.nullOutSpilledVariable(iterable3);
                        investmentsViewModel$fetchSuggestionRules$1.L$2 = SpillingKt.nullOutSpilledVariable(iterable2);
                        investmentsViewModel$fetchSuggestionRules$1.L$3 = arrayList;
                        investmentsViewModel$fetchSuggestionRules$1.L$4 = SpillingKt.nullOutSpilledVariable(iterable);
                        investmentsViewModel$fetchSuggestionRules$1.L$5 = it;
                        investmentsViewModel$fetchSuggestionRules$1.L$6 = SpillingKt.nullOutSpilledVariable(next);
                        investmentsViewModel$fetchSuggestionRules$1.L$7 = SpillingKt.nullOutSpilledVariable(next);
                        investmentsViewModel$fetchSuggestionRules$1.L$8 = portfolioProductType;
                        investmentsViewModel$fetchSuggestionRules$1.I$0 = i3;
                        investmentsViewModel$fetchSuggestionRules$1.I$1 = i2;
                        investmentsViewModel$fetchSuggestionRules$1.I$2 = i4;
                        investmentsViewModel$fetchSuggestionRules$1.I$3 = 0;
                        investmentsViewModel$fetchSuggestionRules$1.I$4 = 0;
                        c = 2;
                        investmentsViewModel$fetchSuggestionRules$1.label = 2;
                        portfolioSuggestionRules = datamanager.portfolioSuggestionRules(key, investmentsViewModel$fetchSuggestionRules$1);
                    } else {
                        List list2 = (List) arrayList;
                        if (list2 != null && (map = MapsKt.toMap(list2)) != null) {
                            return map;
                        }
                        return MapsKt.emptyMap();
                    }
                }
                list = (List) ((Either) obj).getOrNull();
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (AccountEntity accountEntity : list) {
                        PortfolioProductType from = PortfolioProductType.INSTANCE.from(userEntity2.getPlatform(), accountEntity.getProduct().getInvestmentType(), accountEntity.getProduct().getInvestmentStrategy());
                        if (from == null || ((i5 = WhenMappings.$EnumSwitchMapping$0[from.ordinal()]) != 1 && i5 != 2 && i5 != 3)) {
                            from = null;
                        }
                        if (from != null) {
                            arrayList2.add(from);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    arrayList = new ArrayList();
                    iterable = arrayList3;
                    iterable2 = iterable;
                    iterable3 = iterable2;
                    it = arrayList3.iterator();
                    i2 = 0;
                    i3 = 0;
                    userEntity3 = userEntity2;
                    i4 = 0;
                    if (!it.hasNext()) {
                    }
                }
                return MapsKt.emptyMap();
            }
        }
        investmentsViewModel$fetchSuggestionRules$1 = new InvestmentsViewModel$fetchSuggestionRules$1(investmentsViewModel, continuation);
        Object obj4 = investmentsViewModel$fetchSuggestionRules$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = investmentsViewModel$fetchSuggestionRules$1.label;
        if (i != 0) {
        }
        list = (List) ((Either) obj4).getOrNull();
        if (list != null) {
        }
        return MapsKt.emptyMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPortfolioIdToGoalId(Continuation<? super Map<String, String>> continuation) {
        InvestmentsViewModel$fetchPortfolioIdToGoalId$1 investmentsViewModel$fetchPortfolioIdToGoalId$1;
        int i;
        ApiResult apiResult;
        if (continuation instanceof InvestmentsViewModel$fetchPortfolioIdToGoalId$1) {
            investmentsViewModel$fetchPortfolioIdToGoalId$1 = (InvestmentsViewModel$fetchPortfolioIdToGoalId$1) continuation;
            if ((investmentsViewModel$fetchPortfolioIdToGoalId$1.label & Integer.MIN_VALUE) != 0) {
                investmentsViewModel$fetchPortfolioIdToGoalId$1.label -= Integer.MIN_VALUE;
                Object obj = investmentsViewModel$fetchPortfolioIdToGoalId$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = investmentsViewModel$fetchPortfolioIdToGoalId$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Datamanager datamanager = this.dataManager;
                    investmentsViewModel$fetchPortfolioIdToGoalId$1.label = 1;
                    obj = datamanager.portfolioIdToGoalId(investmentsViewModel$fetchPortfolioIdToGoalId$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                apiResult = (ApiResult) obj;
                if (apiResult instanceof ApiResult.Success) {
                    if (apiResult instanceof ApiResult.Error) {
                        return MapsKt.emptyMap();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Iterable<PortfolioIdToGoalId> iterable = (Iterable) ((ApiResult.Success) apiResult).getValue();
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterable, 10)), 16));
                for (PortfolioIdToGoalId portfolioIdToGoalId : iterable) {
                    Pair pair = TuplesKt.to(portfolioIdToGoalId.getExternalId(), portfolioIdToGoalId.getGoalId());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                return linkedHashMap;
            }
        }
        investmentsViewModel$fetchPortfolioIdToGoalId$1 = new InvestmentsViewModel$fetchPortfolioIdToGoalId$1(this, continuation);
        Object obj2 = investmentsViewModel$fetchPortfolioIdToGoalId$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = investmentsViewModel$fetchPortfolioIdToGoalId$1.label;
        if (i != 0) {
        }
        apiResult = (ApiResult) obj2;
        if (apiResult instanceof ApiResult.Success) {
        }
    }

    private final void getPortfolioAdditionalInfo(String portfolioId, AccountEntity account) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InvestmentsViewModel$getPortfolioAdditionalInfo$1(this, portfolioId, account, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTodoBottomSheet(String title, String markdown) {
        showBottomSheet(new MfViewModel.BottomSheetUI(title, markdown, new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda43
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.showTodoBottomSheet$lambda$8(view);
            }
        }, null, 4, null), null, 0, HugeIcons.INSTANCE.getIcon("information-circle"), BottomSheetContent.Style.Info, null, 136, null));
    }

    private final void fetchPortfolioAddFundsStatus(String portfolioId, PortfolioTypeEntity investmentType) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InvestmentsViewModel$fetchPortfolioAddFundsStatus$1(investmentType, portfolioId, this, null), 3, null);
    }

    private final void fetchLifeInsuranceStatus(String applicationId, String portfolioName, String lifeInsuranceId) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InvestmentsViewModel$fetchLifeInsuranceStatus$1(this, lifeInsuranceId, applicationId, portfolioName, null), 3, null);
    }

    private final void fetchApplicationStatus(String applicationId, ProductEntity product) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InvestmentsViewModel$fetchApplicationStatus$1(product, this, applicationId, null), 3, null);
    }

    private final void updateApplicationRowToLoading(String applicationId) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InvestmentsViewModel$updateApplicationRowToLoading$1(this, applicationId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveDataResult<List<AbsDashboardViewHolderModel>> update(final PortfolioApplicationRow portfolioApplicationRow, final String str, final String str2, List<? extends AbsDashboardViewHolderModel> list, Either<? extends MfErrorEntity, ? extends Pair<LifeInsuranceEntity, ? extends List<PortfolioApplicationRow.Breadcrumb>>> either) {
        int i;
        PortfolioApplicationRow copy$default;
        List emptyList;
        LifeInsuranceEntity.Status status;
        int indexOf = list.indexOf(portfolioApplicationRow);
        if (either instanceof Either.Right) {
            Pair pair = (Pair) ((Either.Right) either).getValue();
            final LifeInsuranceEntity lifeInsuranceEntity = (LifeInsuranceEntity) pair.component1();
            List list2 = (List) pair.component2();
            boolean isEmpty = list2.isEmpty();
            ViewHolderState viewHolderState = ViewHolderState.READY;
            UiModelCta primaryCta = isEmpty ? null : portfolioApplicationRow.getPrimaryCta();
            UiModelLinkSimpleCta deleteCta = (lifeInsuranceEntity == null || (status = lifeInsuranceEntity.getStatus()) == null || status.isCancellable()) ? getDeleteCta(str, str2) : null;
            Function1 function1 = isEmpty ? null : new Function1() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit update$lambda$12$lambda$11;
                    update$lambda$12$lambda$11 = InvestmentsViewModel.update$lambda$12$lambda$11(LifeInsuranceEntity.this, str, str2, (View) obj);
                    return update$lambda$12$lambda$11;
                }
            };
            if (isEmpty) {
                emptyList = CollectionsKt.listOf(new UiModelNotification(NotificationType.Info.INSTANCE, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13401x70bea134(), new MfSParam[0]), null, null, null, 28, null));
            } else {
                emptyList = CollectionsKt.emptyList();
            }
            i = indexOf;
            copy$default = PortfolioApplicationRow.copy$default(portfolioApplicationRow, null, null, null, null, null, null, primaryCta, null, deleteCta, null, emptyList, null, viewHolderState, function1, null, list2, false, null, false, 477887, null);
        } else {
            i = indexOf;
            if (either instanceof Either.Left) {
                copy$default = PortfolioApplicationRow.copy$default(portfolioApplicationRow, null, null, null, null, null, null, null, null, null, null, null, null, ViewHolderState.ERROR, null, new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit update$lambda$10$lambda$9;
                        update$lambda$10$lambda$9 = InvestmentsViewModel.update$lambda$10$lambda$9(InvestmentsViewModel.this, str, str2, portfolioApplicationRow);
                        return update$lambda$10$lambda$9;
                    }
                }, null, false, null, false, 503807, null);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.set(i, copy$default);
        return new LiveDataResult.Success(mutableList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit update$lambda$10$lambda$9(InvestmentsViewModel investmentsViewModel, String str, String str2, PortfolioApplicationRow portfolioApplicationRow) {
        investmentsViewModel.updateApplicationRowToLoading(str);
        investmentsViewModel.fetchLifeInsuranceStatus(str, str2, portfolioApplicationRow.getLifeInsuranceId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit update$lambda$12$lambda$11(LifeInsuranceEntity lifeInsuranceEntity, String str, String str2, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PortfolioApplicationDetailActivity.Companion companion = PortfolioApplicationDetailActivity.INSTANCE;
        Context context = it.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.launch(context, str, lifeInsuranceEntity != null ? lifeInsuranceEntity.getStatus() : null, str2, ProductEntity.LifeInsuranceDiscretionary);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveDataResult<List<AbsDashboardViewHolderModel>> update(final PortfolioApplicationRow portfolioApplicationRow, final String str, List<? extends AbsDashboardViewHolderModel> list, ApiResult<Wizard> apiResult, Wizard.Type type) {
        List list2;
        int indexOf = list.indexOf(portfolioApplicationRow);
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        if (apiResult instanceof ApiResult.Error) {
            list2 = mutableList;
        } else {
            if (!(apiResult instanceof ApiResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            list2 = mutableList;
        }
        return new LiveDataResult.Success(list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit update$lambda$17$lambda$15(InvestmentsViewModel investmentsViewModel, String str, PortfolioApplicationRow portfolioApplicationRow) {
        investmentsViewModel.updateApplicationRowToLoading(str);
        investmentsViewModel.fetchApplicationStatus(str, portfolioApplicationRow.getProduct());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit update$lambda$17$lambda$16(InvestmentsViewModel investmentsViewModel, AppRoute.RouteTo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        investmentsViewModel.getMAppRouterNavigationLiveEvent().postValue(it);
        return Unit.INSTANCE;
    }

    private final void updateApplicationRowExpandedState(String applicationRowId, boolean isExpanded) {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        Object obj;
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = null;
            LiveDataResult.Success success3 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success3 != null && (list = (List) success3.getData()) != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    AbsDashboardViewHolderModel absDashboardViewHolderModel = (AbsDashboardViewHolderModel) obj;
                    if ((absDashboardViewHolderModel instanceof PortfolioApplicationRow) && Intrinsics.areEqual(((PortfolioApplicationRow) absDashboardViewHolderModel).getPortfolioApplicationId(), applicationRowId)) {
                        break;
                    }
                }
                PortfolioApplicationRow portfolioApplicationRow = obj instanceof PortfolioApplicationRow ? (PortfolioApplicationRow) obj : null;
                if (portfolioApplicationRow != null) {
                    int indexOf = list.indexOf(portfolioApplicationRow);
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.set(indexOf, PortfolioApplicationRow.copy$default(portfolioApplicationRow, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, isExpanded, null, false, 458751, null));
                    success2 = new LiveDataResult.Success(mutableList);
                }
                if (success2 != null) {
                    success = success2;
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveDataResult<List<AbsDashboardViewHolderModel>> update(PortfolioRow portfolioRow, List<? extends AbsDashboardViewHolderModel> list, List<PaymentOrderEntity> list2, List<InvestmentOrdersEntity.InvestmentOrder> list3, AccountEntity accountEntity) {
        int indexOf = list.indexOf(portfolioRow);
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        PortfolioApplicationUtils portfolioApplicationUtils = PortfolioApplicationUtils.INSTANCE;
        PortfolioDefinition portfolio = portfolioRow.getPortfolio();
        String legacyId = portfolioRow.getLegacyId();
        PortfolioTypeEntity investmentType = accountEntity.getProduct().getInvestmentType();
        InvestmentStrategyEntity investmentStrategy = accountEntity.getProduct().getInvestmentStrategy();
        PlatformEntity platform = portfolioRow.getPlatform();
        List<PaymentEntity> payments = portfolioRow.getPayments();
        PaymentEntity.Status paymentStatus = portfolioRow.getPaymentStatus();
        Map<PortfolioProductType, PortfolioConstraintCreation[]> suggestionRules = portfolioRow.getSuggestionRules();
        List<PortfolioDisinvestmentRequestEntity> disinvestmentRequests = portfolioRow.getDisinvestmentRequests();
        InvestmentsViewModel$update$5$1 investmentsViewModel$update$5$1 = new InvestmentsViewModel$update$5$1(this);
        InvestmentsViewModel$update$5$2 investmentsViewModel$update$5$2 = new InvestmentsViewModel$update$5$2(this);
        InvestmentsViewModel$update$5$3 investmentsViewModel$update$5$3 = new InvestmentsViewModel$update$5$3(this);
        InvestmentsViewModel$update$5$4 investmentsViewModel$update$5$4 = new InvestmentsViewModel$update$5$4(this);
        if (!shouldShowPerformanceAlert(portfolioRow.getPortfolio(), DomainmodelExtensionsKt.toProductEntity(accountEntity.getProduct()), list)) {
            investmentsViewModel$update$5$4 = null;
        }
        mutableList.set(indexOf, PortfolioRow.copy$default(portfolioRow, null, null, null, null, null, null, null, null, null, null, null, null, null, null, list2, null, list3, null, null, null, null, portfolioApplicationUtils.getNotifications(portfolio, legacyId, investmentType, investmentStrategy, platform, payments, list2, paymentStatus, list3, suggestionRules, disinvestmentRequests, investmentsViewModel$update$5$1, investmentsViewModel$update$5$2, investmentsViewModel$update$5$3, investmentsViewModel$update$5$4), null, ViewHolderState.READY, 6209535, null));
        return new LiveDataResult.Success(mutableList);
    }

    public final void cancelDisinvestment(final String portfolioId, final PortfolioDisinvestmentRequestEntity disinvestmentRequest) {
        BigDecimal bigDecimal;
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(disinvestmentRequest, "disinvestmentRequest");
        if (disinvestmentRequest instanceof PortfolioDisinvestmentRequestEntity.Liquidation) {
            bigDecimal = BigDecimal.ZERO;
        } else {
            if (!(disinvestmentRequest instanceof PortfolioDisinvestmentRequestEntity.Partial)) {
                throw new NoWhenBranchMatchedException();
            }
            bigDecimal = new BigDecimal(String.valueOf(((PortfolioDisinvestmentRequestEntity.Partial) disinvestmentRequest).getAmount().doubleValue()));
        }
        BigDecimal bigDecimal2 = bigDecimal;
        showBottomSheet(new MfViewModel.BottomSheetUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13102getCancelDisinvestmentConfirmationTitleJxLJQgU(), new MfSParam[0]), "  \n" + MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13098getCancelDisinvestmentConfirmationAmountJxLJQgU(), new MfSParam[0]) + " **" + MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal2, false, null, 6, null) + "**   \n   \n " + MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13100getCancelDisinvestmentConfirmationContentJxLJQgU(), new MfSParam[0]), new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13099getCancelDisinvestmentConfirmationCancelButtonJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda46
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.cancelDisinvestment$lambda$26(InvestmentsViewModel.this, portfolioId, disinvestmentRequest, view);
            }
        }, ButtonSimple.Style.Primary.INSTANCE), new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13101getCancelDisinvestmentConfirmationReturnButtonJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda47
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.cancelDisinvestment$lambda$27(view);
            }
        }, ButtonSimple.Style.Link.INSTANCE), 0, null, BottomSheetContent.Style.Info, null, 160, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cancelDisinvestment$lambda$26(InvestmentsViewModel investmentsViewModel, String str, PortfolioDisinvestmentRequestEntity portfolioDisinvestmentRequestEntity, View view) {
        investmentsViewModel.mLoadingLiveData.postValue(new LiveDataResult.Loading(true, null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(investmentsViewModel), null, null, new InvestmentsViewModel$cancelDisinvestment$1$1(investmentsViewModel, str, portfolioDisinvestmentRequestEntity, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCancelDisinvestmentSuccessBottomSheet() {
        showBottomSheet(new MfViewModel.BottomSheetUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13105getCancelDisinvestmentSuccessTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13104getCancelDisinvestmentSuccessContentJxLJQgU(), new MfSParam[0]), new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13103getCancelDisinvestmentSuccessCloseJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.showCancelDisinvestmentSuccessBottomSheet$lambda$28(view);
            }
        }, ButtonSimple.Style.Primary.INSTANCE), null, R.drawable.ic_tick_info, null, BottomSheetContent.Style.Result, null, 168, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Function0<Unit>> addHeader(List<AbsDashboardViewHolderModel> viewHoldersList, UserEntity user, List<AccountEntity> accounts, List<PortfolioApplicationEntity> applications) {
        HeaderRow.HistoricalValueState.Hidden hidden;
        ArrayList arrayList = new ArrayList();
        boolean hasAccounts = isNotAttached.hasAccounts(user);
        BigDecimal valueOf = BigDecimal.valueOf(user.getFinancialInfo().getTotalMarketValue().doubleValue());
        List<QuickActionUIModel<InvestmentsCustomClickAction>> list = null;
        BigDecimal valueOf2 = hasAccounts ? BigDecimal.valueOf(user.getFinancialInfo().getNetContribution().doubleValue()) : null;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13337getDashboardHeadlineFiguresTotalMarketValueJxLJQgU(), new MfSParam[0]);
        Intrinsics.checkNotNull(valueOf);
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13336getDashboardHeadlineFiguresNetContributionsJxLJQgU(), new MfSParam[0]);
        BigDecimal bigDecimal = valueOf2 == null ? BigDecimal.ZERO : valueOf2;
        Intrinsics.checkNotNull(bigDecimal);
        BigDecimal subtract = valueOf.subtract(bigDecimal);
        Intrinsics.checkNotNullExpressionValue(subtract, "subtract(...)");
        if (accounts != null && applications != null) {
            list = this.investmentsQuickActionsUseCase.invoke(user, accounts, applications);
        }
        List<QuickActionUIModel<InvestmentsCustomClickAction>> list2 = list;
        List<AccountEntity> list3 = accounts;
        if (list3 == null || list3.isEmpty()) {
            hidden = HeaderRow.HistoricalValueState.Hidden.INSTANCE;
        } else {
            arrayList.add(new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit addHeader$lambda$29;
                    addHeader$lambda$29 = InvestmentsViewModel.addHeader$lambda$29(InvestmentsViewModel.this);
                    return addHeader$lambda$29;
                }
            });
            hidden = HeaderRow.HistoricalValueState.Loading.INSTANCE;
        }
        viewHoldersList.add(new HeaderRow(m12700smithersCeaDx_A, valueOf, m12700smithersCeaDx_A2, valueOf2, subtract, list2, hidden));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addHeader$lambda$29(InvestmentsViewModel investmentsViewModel) {
        investmentsViewModel.fetchInvestmentsDetailsHistoricalValue();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addInvestibleCash(List<AbsDashboardViewHolderModel> viewHoldersList, UserEntity user) {
        HugeIcons icon;
        if (isNotAttached.hasAccounts(user)) {
            ActionCardInteraction.Chevron chevron = new ActionCardInteraction.Chevron(new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit addInvestibleCash$lambda$30;
                    addInvestibleCash$lambda$30 = InvestmentsViewModel.addInvestibleCash$lambda$30(InvestmentsViewModel.this);
                    return addInvestibleCash$lambda$30;
                }
            });
            int i = WhenMappings.$EnumSwitchMapping$1[user.getPlatform().ordinal()];
            if (i == 1) {
                icon = HugeIcons.INSTANCE.getIcon("pound-square");
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                icon = HugeIcons.INSTANCE.getIcon("euro-square");
            }
            viewHoldersList.add(new ActionCardRow(chevron, new ActionCardImage.Left(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(icon)), false, 2, null), new ActionCardTitle.Medium(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, isNotAttached.bigDecimal(user.getFinancialInfo().getInvestibleCash()), false, null, 6, null), true), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13335getDashboardHeadlineFiguresInvestibleCashJxLJQgU(), new MfSParam[0]), null, null, null, b.p, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addInvestibleCash$lambda$30(InvestmentsViewModel investmentsViewModel) {
        investmentsViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToInvestibleCash());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addAccountsWarning(List<AbsDashboardViewHolderModel> viewHoldersList, boolean hasAccountsFetchErrors) {
        if (hasAccountsFetchErrors) {
            viewHoldersList.add(new AlertRow(null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13318getDashboardAccountsErrorMessageJxLJQgU(), new MfSParam[0]), AlertStyle.Warning.INSTANCE, null, false, 25, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addRequiredActions(List<AbsDashboardViewHolderModel> viewHoldersList, List<? extends RequiredActionsUseCase.Action> requiredActions) {
        int size = requiredActions.size();
        if (size != 0) {
            if (size == 1) {
                viewHoldersList.add(new RequiredActionsRow((RequiredActionsUseCase.Action) CollectionsKt.first((List) requiredActions)));
            } else {
                viewHoldersList.add(new RequiredActionsRow(new RequiredActionsUseCase.Action.MultipleActions(requiredActions.size(), new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit addRequiredActions$lambda$31;
                        addRequiredActions$lambda$31 = InvestmentsViewModel.addRequiredActions$lambda$31(InvestmentsViewModel.this);
                        return addRequiredActions$lambda$31;
                    }
                })));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addRequiredActions$lambda$31(InvestmentsViewModel investmentsViewModel) {
        investmentsViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToRequiredActions());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addNotifications(List<AbsDashboardViewHolderModel> viewHoldersList, UserEntity user) {
        if (user.getStatus() == UserEntity.Status.PendingActivation) {
            viewHoldersList.add(new NotificationRow(ViewHolderNotification.Notification.AccountWaitingActivation));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reloadInvestmentsDetailsHistoricalValue() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = null;
            LiveDataResult.Success success3 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success3 != null && (list = (List) success3.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof HeaderRow) {
                        arrayList.add(obj);
                    }
                }
                HeaderRow headerRow = (HeaderRow) CollectionsKt.firstOrNull((List) arrayList);
                if (headerRow != null) {
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.set(mutableList.indexOf(headerRow), HeaderRow.copy$default(headerRow, null, null, null, null, null, null, HeaderRow.HistoricalValueState.Loading.INSTANCE, 63, null));
                    success2 = new LiveDataResult.Success(mutableList);
                }
                if (success2 != null) {
                    success = success2;
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
        fetchInvestmentsDetailsHistoricalValue();
    }

    private final void fetchInvestmentsDetailsHistoricalValue() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InvestmentsViewModel$fetchInvestmentsDetailsHistoricalValue$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean addGeneralPersonalDetailsUpdate(List<AbsDashboardViewHolderModel> viewHoldersList) {
        return viewHoldersList.add(new NotificationUpdateCardRow(null, null, null, 0, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda51
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.addGeneralPersonalDetailsUpdate$lambda$36(InvestmentsViewModel.this, view);
            }
        }, 15, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addGeneralPersonalDetailsUpdate$lambda$36(InvestmentsViewModel investmentsViewModel, View view) {
        investmentsViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToPersonalDetailsUpdate(null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean addSustainabilityAssessment(List<AbsDashboardViewHolderModel> viewHoldersList) {
        return viewHoldersList.add(new NotificationUpdateCardRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13814getFlowsSuitabilityAssessmentReviewStepsReviewTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13813x3893d6eb(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13913getGenericCtaStartJxLJQgU(), new MfSParam[0]), R.drawable.bg_review_portfolio, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda45
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.addSustainabilityAssessment$lambda$37(InvestmentsViewModel.this, view);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSustainabilityAssessment$lambda$37(InvestmentsViewModel investmentsViewModel, View view) {
        investmentsViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToSuitabilityAssessment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel] */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addInvestments(List<AbsDashboardViewHolderModel> list, UserEntity userEntity, List<AccountEntity> list2, List<PaymentEntity> list3, Map<PortfolioProductType, PortfolioConstraintCreation[]> map, Map<String, String> map2, List<PortfolioApplicationEntity> list4, CoroutineScope coroutineScope, Continuation<? super List<? extends Function0<Unit>>> continuation) {
        InvestmentsViewModel$addInvestments$1 investmentsViewModel$addInvestments$1;
        int i;
        ArrayList arrayList;
        UserEntity userEntity2;
        Object obj;
        List<PortfolioApplicationEntity> list5;
        List<AbsDashboardViewHolderModel> list6;
        List list7;
        AbsDashboardViewHolderModel absDashboardViewHolderModel;
        if (continuation instanceof InvestmentsViewModel$addInvestments$1) {
            investmentsViewModel$addInvestments$1 = (InvestmentsViewModel$addInvestments$1) continuation;
            if ((investmentsViewModel$addInvestments$1.label & Integer.MIN_VALUE) != 0) {
                investmentsViewModel$addInvestments$1.label -= Integer.MIN_VALUE;
                InvestmentsViewModel$addInvestments$1 investmentsViewModel$addInvestments$12 = investmentsViewModel$addInvestments$1;
                Object obj2 = investmentsViewModel$addInvestments$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = investmentsViewModel$addInvestments$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    arrayList = new ArrayList();
                    investmentsViewModel$addInvestments$12.L$0 = list;
                    investmentsViewModel$addInvestments$12.L$1 = userEntity;
                    investmentsViewModel$addInvestments$12.L$2 = SpillingKt.nullOutSpilledVariable(list2);
                    investmentsViewModel$addInvestments$12.L$3 = SpillingKt.nullOutSpilledVariable(list3);
                    investmentsViewModel$addInvestments$12.L$4 = SpillingKt.nullOutSpilledVariable(map);
                    investmentsViewModel$addInvestments$12.L$5 = SpillingKt.nullOutSpilledVariable(map2);
                    investmentsViewModel$addInvestments$12.L$6 = list4;
                    investmentsViewModel$addInvestments$12.L$7 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    investmentsViewModel$addInvestments$12.L$8 = arrayList;
                    investmentsViewModel$addInvestments$12.L$9 = arrayList;
                    investmentsViewModel$addInvestments$12.label = 1;
                    Object addPortfolios = addPortfolios(list, userEntity, list2, list3, map, map2, coroutineScope, investmentsViewModel$addInvestments$12);
                    if (addPortfolios == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userEntity2 = userEntity;
                    obj = addPortfolios;
                    list5 = list4;
                    list6 = list;
                    list7 = arrayList;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list7 = (List) investmentsViewModel$addInvestments$12.L$9;
                    ?? r14 = (List) investmentsViewModel$addInvestments$12.L$8;
                    list5 = (List) investmentsViewModel$addInvestments$12.L$6;
                    userEntity2 = (UserEntity) investmentsViewModel$addInvestments$12.L$1;
                    List<AbsDashboardViewHolderModel> list8 = (List) investmentsViewModel$addInvestments$12.L$0;
                    ResultKt.throwOnFailure(obj2);
                    obj = obj2;
                    arrayList = r14;
                    list6 = list8;
                }
                list7.addAll((Collection) obj);
                arrayList.addAll(addPortfolioApplications(list6, userEntity2, list5));
                absDashboardViewHolderModel = (AbsDashboardViewHolderModel) CollectionsKt.last((List) list6);
                if (!(absDashboardViewHolderModel instanceof PortfolioRow) && !(absDashboardViewHolderModel instanceof PortfolioApplicationRow)) {
                    list6.add(new SectionTitleRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13411getDashboardPortfoliosTitleJxLJQgU(), new MfSParam[0]), null, null, null, 14, null));
                    list6.add(new PortfolioPlaceholderRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13332getDashboardEmptyStatePortfolioCardTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13331getDashboardEmptyStatePortfolioCardSubtitleJxLJQgU(), new MfSParam[0]), new UiModelCta(ButtonSimple.Style.PrimarySmall.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13330getDashboardEmptyStatePortfolioCardCtaJxLJQgU(), new MfSParam[0]), InvestmentsAction.NavigateToExplore.INSTANCE)));
                }
                return arrayList;
            }
        }
        investmentsViewModel$addInvestments$1 = new InvestmentsViewModel$addInvestments$1(this, continuation);
        InvestmentsViewModel$addInvestments$1 investmentsViewModel$addInvestments$122 = investmentsViewModel$addInvestments$1;
        Object obj22 = investmentsViewModel$addInvestments$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = investmentsViewModel$addInvestments$122.label;
        if (i != 0) {
        }
        list7.addAll((Collection) obj);
        arrayList.addAll(addPortfolioApplications(list6, userEntity2, list5));
        absDashboardViewHolderModel = (AbsDashboardViewHolderModel) CollectionsKt.last((List) list6);
        if (!(absDashboardViewHolderModel instanceof PortfolioRow)) {
            list6.add(new SectionTitleRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13411getDashboardPortfoliosTitleJxLJQgU(), new MfSParam[0]), null, null, null, 14, null));
            list6.add(new PortfolioPlaceholderRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13332getDashboardEmptyStatePortfolioCardTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13331getDashboardEmptyStatePortfolioCardSubtitleJxLJQgU(), new MfSParam[0]), new UiModelCta(ButtonSimple.Style.PrimarySmall.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13330getDashboardEmptyStatePortfolioCardCtaJxLJQgU(), new MfSParam[0]), InvestmentsAction.NavigateToExplore.INSTANCE)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x02f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addPortfolios(List<AbsDashboardViewHolderModel> list, UserEntity userEntity, List<AccountEntity> list2, List<PaymentEntity> list3, Map<PortfolioProductType, PortfolioConstraintCreation[]> map, Map<String, String> map2, CoroutineScope coroutineScope, Continuation<? super List<? extends Function0<Unit>>> continuation) {
        InvestmentsViewModel$addPortfolios$1 investmentsViewModel$addPortfolios$1;
        InvestmentsViewModel investmentsViewModel;
        InvestmentsViewModel$addPortfolios$1 investmentsViewModel$addPortfolios$12;
        Object coroutine_suspended;
        int i;
        int i2;
        boolean z;
        boolean z2;
        List<PaymentEntity> list4;
        Map<PortfolioProductType, PortfolioConstraintCreation[]> map3;
        Map<String, String> map4;
        CoroutineScope coroutineScope2;
        Collection collection;
        ArrayList arrayList;
        int i3;
        List list5;
        List list6;
        List<AbsDashboardViewHolderModel> list7;
        UserEntity userEntity2;
        List<AccountEntity> list8;
        boolean z3;
        String m13408getDashboardPortfolioCardTitleShareInvestingJxLJQgU;
        List list9;
        CoroutineScope coroutineScope3;
        List list10;
        List<AccountEntity> list11;
        List<PaymentEntity> list12;
        Map<String, String> map5;
        List list13;
        Collection collection2;
        if (continuation instanceof InvestmentsViewModel$addPortfolios$1) {
            investmentsViewModel$addPortfolios$1 = (InvestmentsViewModel$addPortfolios$1) continuation;
            if ((investmentsViewModel$addPortfolios$1.label & Integer.MIN_VALUE) != 0) {
                investmentsViewModel$addPortfolios$1.label -= Integer.MIN_VALUE;
                investmentsViewModel = this;
                investmentsViewModel$addPortfolios$12 = investmentsViewModel$addPortfolios$1;
                Object obj = investmentsViewModel$addPortfolios$12.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = investmentsViewModel$addPortfolios$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList2 = new ArrayList();
                    if (!isNotAttached.hasPortfolios(list2)) {
                        return arrayList2;
                    }
                    List<AccountEntity> list14 = list2;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : list14) {
                        if (DomainmodelExtensionsKt.getManagedProductIds().contains(((AccountEntity) obj2).getProduct().getId())) {
                            arrayList3.add(obj2);
                        }
                    }
                    ArrayList arrayList4 = arrayList3;
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj3 : list14) {
                        if (DomainmodelExtensionsKt.getShareInvestingProductIds().contains(((AccountEntity) obj3).getProduct().getId())) {
                            arrayList5.add(obj3);
                        }
                    }
                    ArrayList arrayList6 = arrayList5;
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj4 : list14) {
                        if (DomainmodelExtensionsKt.getSavingsProductIds().contains(((AccountEntity) obj4).getProduct().getId())) {
                            arrayList7.add(obj4);
                        }
                    }
                    ArrayList arrayList8 = arrayList7;
                    List listOf = CollectionsKt.listOf((Object[]) new List[]{arrayList4, arrayList6, arrayList8});
                    if ((listOf instanceof Collection) && listOf.isEmpty()) {
                        i2 = 0;
                    } else {
                        Iterator it = listOf.iterator();
                        i2 = 0;
                        while (it.hasNext()) {
                            if (isNotAttached.hasPortfolios((List<AccountEntity>) it.next()) && (i2 = i2 + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    ?? r9 = i2 > 1 ? 1 : 0;
                    list.add(new SectionTitleRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13411getDashboardPortfoliosTitleJxLJQgU(), new MfSParam[0]), null, null, null, 14, null));
                    String m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU();
                    investmentsViewModel$addPortfolios$12.L$0 = list;
                    investmentsViewModel$addPortfolios$12.L$1 = userEntity;
                    investmentsViewModel$addPortfolios$12.L$2 = SpillingKt.nullOutSpilledVariable(list2);
                    investmentsViewModel$addPortfolios$12.L$3 = list3;
                    investmentsViewModel$addPortfolios$12.L$4 = map;
                    investmentsViewModel$addPortfolios$12.L$5 = map2;
                    investmentsViewModel$addPortfolios$12.L$6 = coroutineScope;
                    investmentsViewModel$addPortfolios$12.L$7 = arrayList2;
                    investmentsViewModel$addPortfolios$12.L$8 = SpillingKt.nullOutSpilledVariable(arrayList4);
                    investmentsViewModel$addPortfolios$12.L$9 = arrayList6;
                    investmentsViewModel$addPortfolios$12.L$10 = arrayList8;
                    investmentsViewModel$addPortfolios$12.I$0 = r9;
                    investmentsViewModel$addPortfolios$12.label = 1;
                    z = true;
                    z2 = false;
                    if (addPortfolios$addSection(arrayList4, list, coroutineScope, investmentsViewModel, arrayList2, map2, userEntity, list3, map, r9, m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU, investmentsViewModel$addPortfolios$12) != coroutine_suspended) {
                        list4 = list3;
                        map3 = map;
                        map4 = map2;
                        coroutineScope2 = coroutineScope;
                        collection = arrayList4;
                        arrayList = arrayList2;
                        i3 = r9;
                        list5 = arrayList6;
                        list6 = arrayList8;
                        list7 = list;
                        userEntity2 = userEntity;
                        list8 = list2;
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i4 = investmentsViewModel$addPortfolios$12.I$0;
                        List list15 = (List) investmentsViewModel$addPortfolios$12.L$7;
                        ResultKt.throwOnFailure(obj);
                        return list15;
                    }
                    i3 = investmentsViewModel$addPortfolios$12.I$0;
                    List list16 = (List) investmentsViewModel$addPortfolios$12.L$10;
                    list10 = (List) investmentsViewModel$addPortfolios$12.L$9;
                    collection2 = (List) investmentsViewModel$addPortfolios$12.L$8;
                    list13 = (List) investmentsViewModel$addPortfolios$12.L$7;
                    CoroutineScope coroutineScope4 = (CoroutineScope) investmentsViewModel$addPortfolios$12.L$6;
                    map5 = (Map) investmentsViewModel$addPortfolios$12.L$5;
                    map3 = (Map) investmentsViewModel$addPortfolios$12.L$4;
                    list12 = (List) investmentsViewModel$addPortfolios$12.L$3;
                    list11 = (List) investmentsViewModel$addPortfolios$12.L$2;
                    UserEntity userEntity3 = (UserEntity) investmentsViewModel$addPortfolios$12.L$1;
                    list7 = (List) investmentsViewModel$addPortfolios$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    list9 = list16;
                    coroutineScope3 = coroutineScope4;
                    userEntity2 = userEntity3;
                    z2 = false;
                    z = true;
                    if (i3 != 0) {
                        z2 = z;
                    }
                    String m13406getDashboardPortfolioCardTitleIsaCashJxLJQgU = MfSSmithersKey.INSTANCE.m13406getDashboardPortfolioCardTitleIsaCashJxLJQgU();
                    investmentsViewModel$addPortfolios$12.L$0 = SpillingKt.nullOutSpilledVariable(list7);
                    investmentsViewModel$addPortfolios$12.L$1 = SpillingKt.nullOutSpilledVariable(userEntity2);
                    investmentsViewModel$addPortfolios$12.L$2 = SpillingKt.nullOutSpilledVariable(list11);
                    investmentsViewModel$addPortfolios$12.L$3 = SpillingKt.nullOutSpilledVariable(list12);
                    investmentsViewModel$addPortfolios$12.L$4 = SpillingKt.nullOutSpilledVariable(map3);
                    investmentsViewModel$addPortfolios$12.L$5 = SpillingKt.nullOutSpilledVariable(map5);
                    investmentsViewModel$addPortfolios$12.L$6 = SpillingKt.nullOutSpilledVariable(coroutineScope3);
                    investmentsViewModel$addPortfolios$12.L$7 = list13;
                    investmentsViewModel$addPortfolios$12.L$8 = SpillingKt.nullOutSpilledVariable(collection2);
                    investmentsViewModel$addPortfolios$12.L$9 = SpillingKt.nullOutSpilledVariable(list10);
                    investmentsViewModel$addPortfolios$12.L$10 = SpillingKt.nullOutSpilledVariable(list9);
                    investmentsViewModel$addPortfolios$12.I$0 = i3;
                    investmentsViewModel$addPortfolios$12.label = 3;
                    List list17 = list13;
                    return addPortfolios$addSection(list9, list7, coroutineScope3, this, list17, map5, userEntity2, list12, map3, z2, m13406getDashboardPortfolioCardTitleIsaCashJxLJQgU, investmentsViewModel$addPortfolios$12) != coroutine_suspended ? coroutine_suspended : list17;
                }
                i3 = investmentsViewModel$addPortfolios$12.I$0;
                list6 = (List) investmentsViewModel$addPortfolios$12.L$10;
                list5 = (List) investmentsViewModel$addPortfolios$12.L$9;
                Collection collection3 = (List) investmentsViewModel$addPortfolios$12.L$8;
                ?? r5 = (List) investmentsViewModel$addPortfolios$12.L$7;
                CoroutineScope coroutineScope5 = (CoroutineScope) investmentsViewModel$addPortfolios$12.L$6;
                map4 = (Map) investmentsViewModel$addPortfolios$12.L$5;
                Map<PortfolioProductType, PortfolioConstraintCreation[]> map6 = (Map) investmentsViewModel$addPortfolios$12.L$4;
                list4 = (List) investmentsViewModel$addPortfolios$12.L$3;
                List<AccountEntity> list18 = (List) investmentsViewModel$addPortfolios$12.L$2;
                UserEntity userEntity4 = (UserEntity) investmentsViewModel$addPortfolios$12.L$1;
                List<AbsDashboardViewHolderModel> list19 = (List) investmentsViewModel$addPortfolios$12.L$0;
                ResultKt.throwOnFailure(obj);
                arrayList = r5;
                coroutineScope2 = coroutineScope5;
                collection = collection3;
                list8 = list18;
                list7 = list19;
                z2 = false;
                z = true;
                map3 = map6;
                userEntity2 = userEntity4;
                z3 = i3 == 0 ? z : z2;
                m13408getDashboardPortfolioCardTitleShareInvestingJxLJQgU = MfSSmithersKey.INSTANCE.m13408getDashboardPortfolioCardTitleShareInvestingJxLJQgU();
                investmentsViewModel$addPortfolios$12.L$0 = list7;
                investmentsViewModel$addPortfolios$12.L$1 = userEntity2;
                investmentsViewModel$addPortfolios$12.L$2 = SpillingKt.nullOutSpilledVariable(list8);
                investmentsViewModel$addPortfolios$12.L$3 = list4;
                investmentsViewModel$addPortfolios$12.L$4 = map3;
                investmentsViewModel$addPortfolios$12.L$5 = map4;
                investmentsViewModel$addPortfolios$12.L$6 = coroutineScope2;
                investmentsViewModel$addPortfolios$12.L$7 = arrayList;
                investmentsViewModel$addPortfolios$12.L$8 = SpillingKt.nullOutSpilledVariable(collection);
                investmentsViewModel$addPortfolios$12.L$9 = SpillingKt.nullOutSpilledVariable(list5);
                investmentsViewModel$addPortfolios$12.L$10 = list6;
                investmentsViewModel$addPortfolios$12.I$0 = i3;
                investmentsViewModel$addPortfolios$12.label = 2;
                List<AccountEntity> list20 = list8;
                if (addPortfolios$addSection(list5, list7, coroutineScope2, this, arrayList, map4, userEntity2, list4, map3, z3, m13408getDashboardPortfolioCardTitleShareInvestingJxLJQgU, investmentsViewModel$addPortfolios$12) != coroutine_suspended) {
                    List list21 = list5;
                    list9 = list6;
                    coroutineScope3 = coroutineScope2;
                    list10 = list21;
                    list11 = list20;
                    list12 = list4;
                    map5 = map4;
                    list13 = arrayList;
                    collection2 = collection;
                    if (i3 != 0) {
                    }
                    String m13406getDashboardPortfolioCardTitleIsaCashJxLJQgU2 = MfSSmithersKey.INSTANCE.m13406getDashboardPortfolioCardTitleIsaCashJxLJQgU();
                    investmentsViewModel$addPortfolios$12.L$0 = SpillingKt.nullOutSpilledVariable(list7);
                    investmentsViewModel$addPortfolios$12.L$1 = SpillingKt.nullOutSpilledVariable(userEntity2);
                    investmentsViewModel$addPortfolios$12.L$2 = SpillingKt.nullOutSpilledVariable(list11);
                    investmentsViewModel$addPortfolios$12.L$3 = SpillingKt.nullOutSpilledVariable(list12);
                    investmentsViewModel$addPortfolios$12.L$4 = SpillingKt.nullOutSpilledVariable(map3);
                    investmentsViewModel$addPortfolios$12.L$5 = SpillingKt.nullOutSpilledVariable(map5);
                    investmentsViewModel$addPortfolios$12.L$6 = SpillingKt.nullOutSpilledVariable(coroutineScope3);
                    investmentsViewModel$addPortfolios$12.L$7 = list13;
                    investmentsViewModel$addPortfolios$12.L$8 = SpillingKt.nullOutSpilledVariable(collection2);
                    investmentsViewModel$addPortfolios$12.L$9 = SpillingKt.nullOutSpilledVariable(list10);
                    investmentsViewModel$addPortfolios$12.L$10 = SpillingKt.nullOutSpilledVariable(list9);
                    investmentsViewModel$addPortfolios$12.I$0 = i3;
                    investmentsViewModel$addPortfolios$12.label = 3;
                    List list172 = list13;
                    if (addPortfolios$addSection(list9, list7, coroutineScope3, this, list172, map5, userEntity2, list12, map3, z2, m13406getDashboardPortfolioCardTitleIsaCashJxLJQgU2, investmentsViewModel$addPortfolios$12) != coroutine_suspended) {
                    }
                }
            }
        }
        investmentsViewModel = this;
        investmentsViewModel$addPortfolios$1 = new InvestmentsViewModel$addPortfolios$1(investmentsViewModel, continuation);
        investmentsViewModel$addPortfolios$12 = investmentsViewModel$addPortfolios$1;
        Object obj5 = investmentsViewModel$addPortfolios$12.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = investmentsViewModel$addPortfolios$12.label;
        if (i != 0) {
        }
        if (i3 == 0) {
        }
        m13408getDashboardPortfolioCardTitleShareInvestingJxLJQgU = MfSSmithersKey.INSTANCE.m13408getDashboardPortfolioCardTitleShareInvestingJxLJQgU();
        investmentsViewModel$addPortfolios$12.L$0 = list7;
        investmentsViewModel$addPortfolios$12.L$1 = userEntity2;
        investmentsViewModel$addPortfolios$12.L$2 = SpillingKt.nullOutSpilledVariable(list8);
        investmentsViewModel$addPortfolios$12.L$3 = list4;
        investmentsViewModel$addPortfolios$12.L$4 = map3;
        investmentsViewModel$addPortfolios$12.L$5 = map4;
        investmentsViewModel$addPortfolios$12.L$6 = coroutineScope2;
        investmentsViewModel$addPortfolios$12.L$7 = arrayList;
        investmentsViewModel$addPortfolios$12.L$8 = SpillingKt.nullOutSpilledVariable(collection);
        investmentsViewModel$addPortfolios$12.L$9 = SpillingKt.nullOutSpilledVariable(list5);
        investmentsViewModel$addPortfolios$12.L$10 = list6;
        investmentsViewModel$addPortfolios$12.I$0 = i3;
        investmentsViewModel$addPortfolios$12.label = 2;
        List<AccountEntity> list202 = list8;
        if (addPortfolios$addSection(list5, list7, coroutineScope2, this, arrayList, map4, userEntity2, list4, map3, z3, m13408getDashboardPortfolioCardTitleShareInvestingJxLJQgU, investmentsViewModel$addPortfolios$12) != coroutine_suspended) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0c4a, code lost:
    
        r34 = r0;
        r58 = r1;
        r50 = r8;
        r53 = r11;
        r55 = r12;
        r0 = r21;
        r22 = r24;
        r11 = r30;
        r10 = r31;
        r57 = null;
        r12 = r4;
        r1 = r73;
        r8 = r4;
        r24 = r5;
        r4 = r71;
        r5 = r72;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0918  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0973  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0a33  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0a47  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0aa3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0c92  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x092d  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x091a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0ce8  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0e32  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0e4d  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0853  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x089d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:178:0x0be1 -> B:14:0x0bfc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:179:0x0c1b -> B:15:0x0c18). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:245:0x03f9 -> B:25:0x0437). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object addPortfolios$handleAccounts(CoroutineScope coroutineScope, InvestmentsViewModel investmentsViewModel, List<Function0<Unit>> list, Map<String, String> map, UserEntity userEntity, List<PaymentEntity> list2, Map<PortfolioProductType, PortfolioConstraintCreation[]> map2, List<AbsDashboardViewHolderModel> list3, List<AccountEntity> list4, Continuation<? super Unit> continuation) {
        InvestmentsViewModel$addPortfolios$handleAccounts$1 investmentsViewModel$addPortfolios$handleAccounts$1;
        int i;
        Map<String, String> map3;
        UserEntity userEntity2;
        List<PaymentEntity> list5;
        Map<PortfolioProductType, PortfolioConstraintCreation[]> map4;
        List<AbsDashboardViewHolderModel> list6;
        Object obj;
        InvestmentsViewModel$addPortfolios$handleAccounts$1 investmentsViewModel$addPortfolios$handleAccounts$12;
        Iterator it;
        int i2;
        CoroutineScope coroutineScope2;
        InvestmentsViewModel investmentsViewModel2;
        List<Function0<Unit>> list7;
        Iterator it2;
        InvestmentsViewModel$addPortfolios$handleAccounts$1 investmentsViewModel$addPortfolios$handleAccounts$13;
        List<AbsDashboardViewHolderModel> list8;
        List<PaymentEntity> list9;
        Map<PortfolioProductType, PortfolioConstraintCreation[]> map5;
        Map<String, String> map6;
        UserEntity userEntity3;
        List<Function0<Unit>> list10;
        Iterator it3;
        List<AccountEntity> list11;
        PerformanceType performanceType;
        PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity;
        List<? extends PortfolioDisinvestmentRequestEntity> list12;
        Map<PortfolioProductType, PortfolioConstraintCreation[]> map7;
        List<PaymentEntity> list13;
        Deferred deferred;
        Object obj2;
        Deferred deferred2;
        Object obj3;
        int i3;
        Object obj4;
        Object obj5;
        Either either;
        Object obj6;
        CoroutineScope coroutineScope3;
        Iterator it4;
        AccountEntity.PortfolioPreview portfolioPreview;
        int i4;
        final PortfolioDefinition portfolioDefinition;
        int i5;
        ProductEntity productEntity;
        final InvestmentsViewModel investmentsViewModel3;
        int i6;
        final AccountEntity accountEntity;
        List list14;
        int i7;
        int i8;
        Number number;
        List list15;
        Number number2;
        Number number3;
        List list16;
        Number number4;
        Number number5;
        List list17;
        Number number6;
        Number number7;
        Number number8;
        Number number9;
        Number number10;
        Number number11;
        Number number12;
        PortfolioApplicationUtils portfolioApplicationUtils;
        UiModelCta uiModelCta;
        UiModelCta uiModelCta2;
        UiModelCta uiModelCta3;
        ViewHolderState viewHolderState;
        ViewHolderState viewHolderState2;
        Function1<? super View, Unit> function1;
        AccountEntity.PortfolioPreview portfolioPreview2;
        List<PaymentOrderEntity> list18;
        List<InvestmentOrdersEntity.InvestmentOrder> list19;
        String str;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Iterator it5;
        Object obj11;
        AccountEntity.PortfolioPreview portfolioPreview3;
        ProductEntity productEntity2;
        Deferred deferred3;
        List<? extends PortfolioDisinvestmentRequestEntity> list20;
        PortfolioDefinition portfolioDefinition2;
        InvestmentsViewModel investmentsViewModel4;
        List<Function0<Unit>> list21;
        int i9;
        PerformanceType performanceType2;
        AccountEntity accountEntity2;
        int i10;
        int i11;
        int i12;
        List<AccountEntity> list22;
        Object obj12;
        Object obj13;
        AccountEntity.PortfolioPreview portfolioPreview4;
        ProductEntity productEntity3;
        List<AccountEntity> list23;
        Object obj14;
        int i13;
        int i14;
        int i15;
        Object obj15;
        List<? extends PortfolioDisinvestmentRequestEntity> list24;
        PortfolioDefinition portfolioDefinition3;
        InvestmentsViewModel investmentsViewModel5;
        PerformanceType performanceType3;
        Iterator it6;
        AccountEntity.PortfolioPreview portfolioPreview5;
        List<AccountEntity> list25;
        int i16;
        int i17;
        int i18;
        int i19;
        Object obj16;
        Object obj17;
        Iterator it7;
        ProductEntity productEntity4;
        PerformanceType performanceType4;
        InvestmentsViewModel investmentsViewModel6;
        List<? extends PortfolioDisinvestmentRequestEntity> list26;
        Object portfolioPerformances;
        Object obj18;
        Deferred deferred4;
        int i20;
        int i21;
        int i22;
        Object obj19;
        int i23;
        Object obj20;
        Object obj21;
        Object obj22;
        InvestmentsViewModel investmentsViewModel7;
        AccountEntity.PortfolioPreview portfolioPreview6;
        Object await;
        Object obj23;
        Deferred async$default;
        Deferred async$default2;
        if (continuation instanceof InvestmentsViewModel$addPortfolios$handleAccounts$1) {
            investmentsViewModel$addPortfolios$handleAccounts$1 = (InvestmentsViewModel$addPortfolios$handleAccounts$1) continuation;
            if ((investmentsViewModel$addPortfolios$handleAccounts$1.label & Integer.MIN_VALUE) != 0) {
                investmentsViewModel$addPortfolios$handleAccounts$1.label -= Integer.MIN_VALUE;
                Object obj24 = investmentsViewModel$addPortfolios$handleAccounts$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = investmentsViewModel$addPortfolios$handleAccounts$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj24);
                    List sortedWith = CollectionsKt.sortedWith(list4, ProductSorters.INSTANCE.getSorterByAccount());
                    map3 = map;
                    userEntity2 = userEntity;
                    list5 = list2;
                    map4 = map2;
                    list6 = list3;
                    obj = sortedWith;
                    investmentsViewModel$addPortfolios$handleAccounts$12 = investmentsViewModel$addPortfolios$handleAccounts$1;
                    it = sortedWith.iterator();
                    i2 = 0;
                    coroutineScope2 = coroutineScope;
                    investmentsViewModel2 = investmentsViewModel;
                    list7 = list;
                    List<AccountEntity> list27 = list4;
                    if (it.hasNext()) {
                    }
                } else if (i == 1) {
                    obj22 = obj24;
                    int i24 = investmentsViewModel$addPortfolios$handleAccounts$1.I$3;
                    int i25 = investmentsViewModel$addPortfolios$handleAccounts$1.I$2;
                    int i26 = investmentsViewModel$addPortfolios$handleAccounts$1.I$1;
                    int i27 = investmentsViewModel$addPortfolios$handleAccounts$1.I$0;
                    PerformanceType performanceType5 = (PerformanceType) investmentsViewModel$addPortfolios$handleAccounts$1.L$20;
                    Deferred deferred5 = (Deferred) investmentsViewModel$addPortfolios$handleAccounts$1.L$19;
                    Deferred deferred6 = (Deferred) investmentsViewModel$addPortfolios$handleAccounts$1.L$18;
                    ProductEntity productEntity5 = (ProductEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$17;
                    AccountEntity.PortfolioPreview portfolioPreview7 = (AccountEntity.PortfolioPreview) investmentsViewModel$addPortfolios$handleAccounts$1.L$16;
                    Object obj25 = investmentsViewModel$addPortfolios$handleAccounts$1.L$15;
                    Iterator it8 = (Iterator) investmentsViewModel$addPortfolios$handleAccounts$1.L$14;
                    Object obj26 = (Iterable) investmentsViewModel$addPortfolios$handleAccounts$1.L$13;
                    AccountEntity accountEntity3 = (AccountEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$12;
                    Object obj27 = investmentsViewModel$addPortfolios$handleAccounts$1.L$11;
                    Iterator it9 = (Iterator) investmentsViewModel$addPortfolios$handleAccounts$1.L$10;
                    Object obj28 = (Iterable) investmentsViewModel$addPortfolios$handleAccounts$1.L$9;
                    List<AccountEntity> list28 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$8;
                    List<AbsDashboardViewHolderModel> list29 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$7;
                    Map<PortfolioProductType, PortfolioConstraintCreation[]> map8 = (Map) investmentsViewModel$addPortfolios$handleAccounts$1.L$6;
                    List<PaymentEntity> list30 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$5;
                    UserEntity userEntity4 = (UserEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$4;
                    Map<String, String> map9 = (Map) investmentsViewModel$addPortfolios$handleAccounts$1.L$3;
                    List<Function0<Unit>> list31 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$2;
                    InvestmentsViewModel investmentsViewModel8 = (InvestmentsViewModel) investmentsViewModel$addPortfolios$handleAccounts$1.L$1;
                    CoroutineScope coroutineScope4 = (CoroutineScope) investmentsViewModel$addPortfolios$handleAccounts$1.L$0;
                    ResultKt.throwOnFailure(obj22);
                    obj4 = obj28;
                    i23 = i25;
                    i22 = i26;
                    i21 = i27;
                    deferred4 = deferred5;
                    deferred2 = deferred6;
                    productEntity4 = productEntity5;
                    it7 = it8;
                    obj19 = obj26;
                    i20 = i24;
                    map5 = map8;
                    list9 = list30;
                    userEntity3 = userEntity4;
                    list10 = list31;
                    investmentsViewModel$addPortfolios$handleAccounts$13 = investmentsViewModel$addPortfolios$handleAccounts$1;
                    obj21 = obj25;
                    accountEntity2 = accountEntity3;
                    investmentsViewModel7 = investmentsViewModel8;
                    it2 = it9;
                    list25 = list28;
                    obj20 = coroutine_suspended;
                    performanceType4 = performanceType5;
                    obj18 = obj27;
                    map6 = map9;
                    coroutineScope3 = coroutineScope4;
                    portfolioPreview6 = portfolioPreview7;
                    list8 = list29;
                    List<? extends PortfolioDisinvestmentRequestEntity> list32 = (List) obj22;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$0 = coroutineScope3;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$1 = investmentsViewModel7;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$2 = list10;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$3 = map6;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$4 = userEntity3;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$5 = list9;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$6 = map5;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$7 = list8;
                    InvestmentsViewModel investmentsViewModel9 = investmentsViewModel7;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$8 = SpillingKt.nullOutSpilledVariable(list25);
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$9 = SpillingKt.nullOutSpilledVariable(obj4);
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$10 = it2;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$11 = SpillingKt.nullOutSpilledVariable(obj18);
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$12 = accountEntity2;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$13 = SpillingKt.nullOutSpilledVariable(obj19);
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$14 = it7;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$15 = SpillingKt.nullOutSpilledVariable(obj21);
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$16 = portfolioPreview6;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$17 = productEntity4;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$18 = SpillingKt.nullOutSpilledVariable(deferred2);
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$19 = SpillingKt.nullOutSpilledVariable(deferred4);
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$20 = list32;
                    investmentsViewModel$addPortfolios$handleAccounts$13.L$21 = performanceType4;
                    int i28 = i21;
                    investmentsViewModel$addPortfolios$handleAccounts$13.I$0 = i28;
                    AccountEntity.PortfolioPreview portfolioPreview8 = portfolioPreview6;
                    investmentsViewModel$addPortfolios$handleAccounts$13.I$1 = i22;
                    investmentsViewModel$addPortfolios$handleAccounts$13.I$2 = i23;
                    int i29 = i20;
                    investmentsViewModel$addPortfolios$handleAccounts$13.I$3 = i29;
                    investmentsViewModel$addPortfolios$handleAccounts$13.label = 2;
                    Deferred deferred7 = deferred4;
                    i16 = i28;
                    await = deferred7.await(investmentsViewModel$addPortfolios$handleAccounts$13);
                    deferred = deferred7;
                    obj23 = obj20;
                    if (await != obj23) {
                    }
                } else {
                    if (i == 2) {
                        obj17 = obj24;
                        int i30 = investmentsViewModel$addPortfolios$handleAccounts$1.I$3;
                        int i31 = investmentsViewModel$addPortfolios$handleAccounts$1.I$2;
                        int i32 = investmentsViewModel$addPortfolios$handleAccounts$1.I$1;
                        int i33 = investmentsViewModel$addPortfolios$handleAccounts$1.I$0;
                        PerformanceType performanceType6 = (PerformanceType) investmentsViewModel$addPortfolios$handleAccounts$1.L$21;
                        List<? extends PortfolioDisinvestmentRequestEntity> list33 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$20;
                        Deferred deferred8 = (Deferred) investmentsViewModel$addPortfolios$handleAccounts$1.L$19;
                        Deferred deferred9 = (Deferred) investmentsViewModel$addPortfolios$handleAccounts$1.L$18;
                        ProductEntity productEntity6 = (ProductEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$17;
                        AccountEntity.PortfolioPreview portfolioPreview9 = (AccountEntity.PortfolioPreview) investmentsViewModel$addPortfolios$handleAccounts$1.L$16;
                        Object obj29 = investmentsViewModel$addPortfolios$handleAccounts$1.L$15;
                        Iterator it10 = (Iterator) investmentsViewModel$addPortfolios$handleAccounts$1.L$14;
                        Object obj30 = (Iterable) investmentsViewModel$addPortfolios$handleAccounts$1.L$13;
                        AccountEntity accountEntity4 = (AccountEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$12;
                        obj5 = investmentsViewModel$addPortfolios$handleAccounts$1.L$11;
                        Iterator it11 = (Iterator) investmentsViewModel$addPortfolios$handleAccounts$1.L$10;
                        Object obj31 = (Iterable) investmentsViewModel$addPortfolios$handleAccounts$1.L$9;
                        List<AccountEntity> list34 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$8;
                        List<AbsDashboardViewHolderModel> list35 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$7;
                        Map<PortfolioProductType, PortfolioConstraintCreation[]> map10 = (Map) investmentsViewModel$addPortfolios$handleAccounts$1.L$6;
                        List<PaymentEntity> list36 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$5;
                        UserEntity userEntity5 = (UserEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$4;
                        Map<String, String> map11 = (Map) investmentsViewModel$addPortfolios$handleAccounts$1.L$3;
                        List<Function0<Unit>> list37 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$2;
                        InvestmentsViewModel investmentsViewModel10 = (InvestmentsViewModel) investmentsViewModel$addPortfolios$handleAccounts$1.L$1;
                        CoroutineScope coroutineScope5 = (CoroutineScope) investmentsViewModel$addPortfolios$handleAccounts$1.L$0;
                        ResultKt.throwOnFailure(obj17);
                        i18 = i31;
                        i17 = i32;
                        i16 = i33;
                        deferred = deferred8;
                        deferred2 = deferred9;
                        productEntity4 = productEntity6;
                        obj3 = obj29;
                        it7 = it10;
                        obj2 = obj30;
                        i19 = i30;
                        it2 = it11;
                        list25 = list34;
                        list8 = list35;
                        map5 = map10;
                        list9 = list36;
                        list10 = list37;
                        investmentsViewModel$addPortfolios$handleAccounts$13 = investmentsViewModel$addPortfolios$handleAccounts$1;
                        obj16 = coroutine_suspended;
                        performanceType4 = performanceType6;
                        investmentsViewModel6 = investmentsViewModel10;
                        obj4 = obj31;
                        map6 = map11;
                        portfolioPreview5 = portfolioPreview9;
                        accountEntity2 = accountEntity4;
                        coroutineScope3 = coroutineScope5;
                        list26 = list33;
                        userEntity3 = userEntity5;
                        PortfolioDefinition portfolioDefinition4 = (PortfolioDefinition) obj17;
                        PerformanceType performanceType7 = performanceType4;
                        UserDataSource userDataSource = investmentsViewModel6.userDataSource;
                        String id = portfolioPreview5.getId();
                        List<? extends PerformanceTypeEntity> listOf = CollectionsKt.listOf((Object[]) new PerformanceTypeEntity[]{PerformanceTypeEntity.MoneyWeighted, PerformanceTypeEntity.TimeWeighted});
                        List<? extends PortfolioPerformanceEntity.Period> listOf2 = CollectionsKt.listOf((Object[]) new PortfolioPerformanceEntity.Period[]{PortfolioPerformanceEntity.Period.All.INSTANCE, PortfolioPerformanceEntity.Period.YTD.INSTANCE});
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$0 = coroutineScope3;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$1 = investmentsViewModel6;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$2 = list10;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$3 = map6;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$4 = userEntity3;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$5 = list9;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$6 = map5;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$7 = list8;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$8 = SpillingKt.nullOutSpilledVariable(list25);
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$9 = SpillingKt.nullOutSpilledVariable(obj4);
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$10 = it2;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$11 = SpillingKt.nullOutSpilledVariable(obj5);
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$12 = accountEntity2;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$13 = SpillingKt.nullOutSpilledVariable(obj2);
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$14 = it7;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$15 = SpillingKt.nullOutSpilledVariable(obj3);
                        AccountEntity.PortfolioPreview portfolioPreview10 = portfolioPreview5;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$16 = portfolioPreview10;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$17 = productEntity4;
                        InvestmentsViewModel investmentsViewModel11 = investmentsViewModel6;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$18 = SpillingKt.nullOutSpilledVariable(deferred2);
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$19 = SpillingKt.nullOutSpilledVariable(deferred);
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$20 = list26;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$21 = portfolioDefinition4;
                        List<? extends PortfolioDisinvestmentRequestEntity> list38 = list26;
                        investmentsViewModel$addPortfolios$handleAccounts$13.L$22 = performanceType7;
                        investmentsViewModel$addPortfolios$handleAccounts$13.I$0 = i16;
                        investmentsViewModel$addPortfolios$handleAccounts$13.I$1 = i17;
                        investmentsViewModel$addPortfolios$handleAccounts$13.I$2 = i18;
                        investmentsViewModel$addPortfolios$handleAccounts$13.I$3 = i19;
                        investmentsViewModel$addPortfolios$handleAccounts$13.label = 3;
                        ProductEntity productEntity7 = productEntity4;
                        portfolioPerformances = userDataSource.getPortfolioPerformances(id, listOf, listOf2, investmentsViewModel$addPortfolios$handleAccounts$13);
                        obj12 = obj16;
                        if (portfolioPerformances != obj12) {
                        }
                        return obj12;
                    }
                    if (i == 3) {
                        int i34 = investmentsViewModel$addPortfolios$handleAccounts$1.I$3;
                        int i35 = investmentsViewModel$addPortfolios$handleAccounts$1.I$2;
                        int i36 = investmentsViewModel$addPortfolios$handleAccounts$1.I$1;
                        int i37 = investmentsViewModel$addPortfolios$handleAccounts$1.I$0;
                        PerformanceType performanceType8 = (PerformanceType) investmentsViewModel$addPortfolios$handleAccounts$1.L$22;
                        PortfolioDefinition portfolioDefinition5 = (PortfolioDefinition) investmentsViewModel$addPortfolios$handleAccounts$1.L$21;
                        List<? extends PortfolioDisinvestmentRequestEntity> list39 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$20;
                        Deferred deferred10 = (Deferred) investmentsViewModel$addPortfolios$handleAccounts$1.L$19;
                        Deferred deferred11 = (Deferred) investmentsViewModel$addPortfolios$handleAccounts$1.L$18;
                        ProductEntity productEntity8 = (ProductEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$17;
                        AccountEntity.PortfolioPreview portfolioPreview11 = (AccountEntity.PortfolioPreview) investmentsViewModel$addPortfolios$handleAccounts$1.L$16;
                        Object obj32 = investmentsViewModel$addPortfolios$handleAccounts$1.L$15;
                        Iterator it12 = (Iterator) investmentsViewModel$addPortfolios$handleAccounts$1.L$14;
                        Object obj33 = (Iterable) investmentsViewModel$addPortfolios$handleAccounts$1.L$13;
                        AccountEntity accountEntity5 = (AccountEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$12;
                        obj5 = investmentsViewModel$addPortfolios$handleAccounts$1.L$11;
                        Iterator it13 = (Iterator) investmentsViewModel$addPortfolios$handleAccounts$1.L$10;
                        Object obj34 = (Iterable) investmentsViewModel$addPortfolios$handleAccounts$1.L$9;
                        List<AccountEntity> list40 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$8;
                        List<AbsDashboardViewHolderModel> list41 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$7;
                        Map<PortfolioProductType, PortfolioConstraintCreation[]> map12 = (Map) investmentsViewModel$addPortfolios$handleAccounts$1.L$6;
                        List<PaymentEntity> list42 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$5;
                        UserEntity userEntity6 = (UserEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$4;
                        Map<String, String> map13 = (Map) investmentsViewModel$addPortfolios$handleAccounts$1.L$3;
                        List<Function0<Unit>> list43 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$2;
                        InvestmentsViewModel investmentsViewModel12 = (InvestmentsViewModel) investmentsViewModel$addPortfolios$handleAccounts$1.L$1;
                        CoroutineScope coroutineScope6 = (CoroutineScope) investmentsViewModel$addPortfolios$handleAccounts$1.L$0;
                        ResultKt.throwOnFailure(obj24);
                        i14 = i36;
                        i13 = i37;
                        portfolioDefinition3 = portfolioDefinition5;
                        deferred = deferred10;
                        deferred2 = deferred11;
                        obj3 = obj32;
                        obj2 = obj33;
                        list10 = list43;
                        obj4 = obj34;
                        list8 = list41;
                        map5 = map12;
                        userEntity3 = userEntity6;
                        coroutineScope3 = coroutineScope6;
                        investmentsViewModel$addPortfolios$handleAccounts$13 = investmentsViewModel$addPortfolios$handleAccounts$1;
                        performanceType3 = performanceType8;
                        productEntity3 = productEntity8;
                        it6 = it12;
                        accountEntity2 = accountEntity5;
                        it2 = it13;
                        list23 = list40;
                        map6 = map13;
                        portfolioPreview4 = portfolioPreview11;
                        obj14 = obj24;
                        i9 = i34;
                        obj15 = coroutine_suspended;
                        list24 = list39;
                        investmentsViewModel5 = investmentsViewModel12;
                        list9 = list42;
                        i15 = i35;
                        Either either2 = (Either) obj14;
                        performanceType = performanceType3;
                        if (WhenMappings.$EnumSwitchMapping$2[productEntity3.ordinal()] != 1) {
                        }
                    } else if (i == 4) {
                        int i38 = investmentsViewModel$addPortfolios$handleAccounts$1.I$3;
                        i12 = investmentsViewModel$addPortfolios$handleAccounts$1.I$2;
                        i11 = investmentsViewModel$addPortfolios$handleAccounts$1.I$1;
                        i10 = investmentsViewModel$addPortfolios$handleAccounts$1.I$0;
                        PerformanceType performanceType9 = (PerformanceType) investmentsViewModel$addPortfolios$handleAccounts$1.L$23;
                        Either either3 = (Either) investmentsViewModel$addPortfolios$handleAccounts$1.L$22;
                        PortfolioDefinition portfolioDefinition6 = (PortfolioDefinition) investmentsViewModel$addPortfolios$handleAccounts$1.L$21;
                        List<? extends PortfolioDisinvestmentRequestEntity> list44 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$20;
                        Deferred deferred12 = (Deferred) investmentsViewModel$addPortfolios$handleAccounts$1.L$19;
                        Deferred deferred13 = (Deferred) investmentsViewModel$addPortfolios$handleAccounts$1.L$18;
                        ProductEntity productEntity9 = (ProductEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$17;
                        AccountEntity.PortfolioPreview portfolioPreview12 = (AccountEntity.PortfolioPreview) investmentsViewModel$addPortfolios$handleAccounts$1.L$16;
                        Object obj35 = investmentsViewModel$addPortfolios$handleAccounts$1.L$15;
                        Iterator it14 = (Iterator) investmentsViewModel$addPortfolios$handleAccounts$1.L$14;
                        Object obj36 = (Iterable) investmentsViewModel$addPortfolios$handleAccounts$1.L$13;
                        AccountEntity accountEntity6 = (AccountEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$12;
                        obj5 = investmentsViewModel$addPortfolios$handleAccounts$1.L$11;
                        Iterator it15 = (Iterator) investmentsViewModel$addPortfolios$handleAccounts$1.L$10;
                        Object obj37 = (Iterable) investmentsViewModel$addPortfolios$handleAccounts$1.L$9;
                        List<AccountEntity> list45 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$8;
                        List<AbsDashboardViewHolderModel> list46 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$7;
                        Map<PortfolioProductType, PortfolioConstraintCreation[]> map14 = (Map) investmentsViewModel$addPortfolios$handleAccounts$1.L$6;
                        List<PaymentEntity> list47 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$5;
                        UserEntity userEntity7 = (UserEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$4;
                        Map<String, String> map15 = (Map) investmentsViewModel$addPortfolios$handleAccounts$1.L$3;
                        list21 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$2;
                        investmentsViewModel4 = (InvestmentsViewModel) investmentsViewModel$addPortfolios$handleAccounts$1.L$1;
                        CoroutineScope coroutineScope7 = (CoroutineScope) investmentsViewModel$addPortfolios$handleAccounts$1.L$0;
                        ResultKt.throwOnFailure(obj24);
                        obj2 = obj36;
                        portfolioDefinition2 = portfolioDefinition6;
                        list20 = list44;
                        deferred = deferred12;
                        deferred3 = deferred13;
                        productEntity2 = productEntity9;
                        portfolioPreview3 = portfolioPreview12;
                        obj11 = obj35;
                        it5 = it14;
                        accountEntity2 = accountEntity6;
                        it2 = it15;
                        list8 = list46;
                        map5 = map14;
                        list9 = list47;
                        coroutineScope3 = coroutineScope7;
                        investmentsViewModel$addPortfolios$handleAccounts$13 = investmentsViewModel$addPortfolios$handleAccounts$1;
                        obj12 = coroutine_suspended;
                        performanceType2 = performanceType9;
                        obj13 = obj24;
                        i9 = i38;
                        map6 = map15;
                        obj4 = obj37;
                        list22 = list45;
                        either = either3;
                        userEntity3 = userEntity7;
                        portfolioPromotionInterestsEntity = (PortfolioPromotionInterestsEntity) ((Either) obj13).getOrNull();
                        list11 = list22;
                        list13 = list9;
                        map7 = map5;
                        accountEntity = accountEntity2;
                        performanceType = performanceType2;
                        investmentsViewModel3 = investmentsViewModel4;
                        portfolioDefinition = portfolioDefinition2;
                        list12 = list20;
                        deferred2 = deferred3;
                        portfolioPreview = portfolioPreview3;
                        obj3 = obj11;
                        it4 = it5;
                        i4 = i10;
                        list10 = list21;
                        i3 = i9;
                        obj6 = obj12;
                        i6 = i11;
                        i5 = i12;
                        productEntity = productEntity2;
                        list14 = (List) either.getOrNull();
                        if (list14 != null) {
                        }
                        number = null;
                        list15 = (List) either.getOrNull();
                        if (list15 == null) {
                        }
                        number3 = null;
                        list16 = (List) either.getOrNull();
                        if (list16 != null) {
                        }
                        number5 = null;
                        list17 = (List) either.getOrNull();
                        if (list17 == null) {
                        }
                        number7 = null;
                        if (performanceType == null) {
                        }
                        number8 = number7;
                        if (r4 == 1) {
                        }
                        if (number9 != null) {
                        }
                        number10 = null;
                        if (performanceType != null) {
                        }
                        if (r4 == 1) {
                        }
                        if (number11 == null) {
                        }
                        number12 = null;
                        Iterator it16 = it4;
                        if (portfolioDefinition instanceof PortfolioEntity) {
                        }
                        list8.add(r1);
                        int i39 = r5;
                        CoroutineScope coroutineScope8 = coroutineScope3;
                        coroutine_suspended = obj6;
                        Object obj38 = r22;
                        Object obj39 = obj5;
                        list10 = r24;
                        int i40 = r27;
                        Object obj40 = obj2;
                        AccountEntity accountEntity7 = r34;
                        if (it3.hasNext()) {
                        }
                    } else {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i41 = investmentsViewModel$addPortfolios$handleAccounts$1.I$3;
                        int i42 = investmentsViewModel$addPortfolios$handleAccounts$1.I$2;
                        int i43 = investmentsViewModel$addPortfolios$handleAccounts$1.I$1;
                        int i44 = investmentsViewModel$addPortfolios$handleAccounts$1.I$0;
                        Function1<? super View, Unit> function12 = (Function1) investmentsViewModel$addPortfolios$handleAccounts$1.L$31;
                        ViewHolderState viewHolderState3 = (ViewHolderState) investmentsViewModel$addPortfolios$handleAccounts$1.L$30;
                        Number number13 = (Number) investmentsViewModel$addPortfolios$handleAccounts$1.L$29;
                        Number number14 = (Number) investmentsViewModel$addPortfolios$handleAccounts$1.L$28;
                        PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity2 = (PortfolioPromotionInterestsEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$23;
                        PortfolioDefinition portfolioDefinition7 = (PortfolioDefinition) investmentsViewModel$addPortfolios$handleAccounts$1.L$21;
                        List<? extends PortfolioDisinvestmentRequestEntity> list48 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$20;
                        ProductEntity productEntity10 = (ProductEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$17;
                        AccountEntity.PortfolioPreview portfolioPreview13 = (AccountEntity.PortfolioPreview) investmentsViewModel$addPortfolios$handleAccounts$1.L$16;
                        Object obj41 = investmentsViewModel$addPortfolios$handleAccounts$1.L$15;
                        Iterator it17 = (Iterator) investmentsViewModel$addPortfolios$handleAccounts$1.L$14;
                        Object obj42 = obj24;
                        Object obj43 = (Iterable) investmentsViewModel$addPortfolios$handleAccounts$1.L$13;
                        AccountEntity accountEntity8 = (AccountEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$12;
                        Object obj44 = investmentsViewModel$addPortfolios$handleAccounts$1.L$11;
                        Iterator it18 = (Iterator) investmentsViewModel$addPortfolios$handleAccounts$1.L$10;
                        Object obj45 = (Iterable) investmentsViewModel$addPortfolios$handleAccounts$1.L$9;
                        List<AccountEntity> list49 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$8;
                        List<AbsDashboardViewHolderModel> list50 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$7;
                        Map<PortfolioProductType, PortfolioConstraintCreation[]> map16 = (Map) investmentsViewModel$addPortfolios$handleAccounts$1.L$6;
                        List<PaymentEntity> list51 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$5;
                        UserEntity userEntity8 = (UserEntity) investmentsViewModel$addPortfolios$handleAccounts$1.L$4;
                        Map<String, String> map17 = (Map) investmentsViewModel$addPortfolios$handleAccounts$1.L$3;
                        List<Function0<Unit>> list52 = (List) investmentsViewModel$addPortfolios$handleAccounts$1.L$2;
                        InvestmentsViewModel investmentsViewModel13 = (InvestmentsViewModel) investmentsViewModel$addPortfolios$handleAccounts$1.L$1;
                        CoroutineScope coroutineScope9 = (CoroutineScope) investmentsViewModel$addPortfolios$handleAccounts$1.L$0;
                        ResultKt.throwOnFailure(obj42);
                        obj2 = obj43;
                        AccountEntity accountEntity9 = accountEntity8;
                        List<? extends PortfolioDisinvestmentRequestEntity> list53 = list48;
                        AccountEntity.PortfolioPreview portfolioPreview14 = portfolioPreview13;
                        int i45 = i43;
                        int i46 = i44;
                        Function1<? super View, Unit> function13 = function12;
                        ViewHolderState viewHolderState4 = viewHolderState3;
                        Number number15 = number13;
                        it2 = it18;
                        Map<PortfolioProductType, PortfolioConstraintCreation[]> map18 = map16;
                        list9 = list51;
                        coroutineScope3 = coroutineScope9;
                        investmentsViewModel$addPortfolios$handleAccounts$13 = investmentsViewModel$addPortfolios$handleAccounts$1;
                        Object obj46 = coroutine_suspended;
                        PortfolioDefinition portfolioDefinition8 = portfolioDefinition7;
                        Iterator it19 = it17;
                        map6 = map17;
                        obj5 = obj44;
                        Object obj47 = obj45;
                        List<AccountEntity> list54 = list49;
                        list8 = list50;
                        number10 = number14;
                        PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity3 = portfolioPromotionInterestsEntity2;
                        List<PaymentEntity> list55 = list9;
                        List<AccountEntity> list56 = list54;
                        int i47 = i42;
                        PortfolioDefinition portfolioDefinition9 = portfolioDefinition8;
                        productEntity = productEntity10;
                        List<PaymentOrderEntity> list57 = (List) obj42;
                        userEntity3 = userEntity8;
                        ViewHolderState viewHolderState5 = viewHolderState4;
                        Object obj48 = obj47;
                        investmentsViewModel3 = investmentsViewModel13;
                        Map<PortfolioProductType, PortfolioConstraintCreation[]> map19 = map18;
                        AccountEntity.PortfolioPreview portfolioPreview15 = portfolioPreview14;
                        CoroutineScope coroutineScope10 = coroutineScope3;
                        ViewHolderState viewHolderState6 = viewHolderState5;
                        Function1<? super View, Unit> function14 = function13;
                        coroutineScope3 = coroutineScope10;
                        int i48 = i45;
                        Map<PortfolioProductType, PortfolioConstraintCreation[]> map20 = map19;
                        PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity4 = portfolioPromotionInterestsEntity3;
                        List<PaymentEntity> list58 = list55;
                        List<PaymentOrderEntity> list59 = list57;
                        int i49 = i46;
                        Number number16 = number10;
                        List<? extends PortfolioDisinvestmentRequestEntity> list60 = list53;
                        Number number17 = number15;
                        PortfolioApplicationUtils portfolioApplicationUtils2 = PortfolioApplicationUtils.INSTANCE;
                        obj6 = obj46;
                        String str2 = map6.get(portfolioPreview15.getId());
                        AccountProductEntity product = accountEntity9.getProduct();
                        PortfolioTypeEntity investmentType = accountEntity9.getProduct().getInvestmentType();
                        InvestmentStrategyEntity investmentStrategy = accountEntity9.getProduct().getInvestmentStrategy();
                        InvestmentStyleEntity investmentStyleEntity = InvestmentStyleEntity.Undefined;
                        InvestmentAllocationEntity investmentAllocationEntity = InvestmentAllocationEntity.Undefined;
                        List<String> emptyList = CollectionsKt.emptyList();
                        PlatformEntity platform = userEntity3.getPlatform();
                        List<InvestmentOrdersEntity.InvestmentOrder> list61 = investmentsViewModel3.mCachedInvestmentOrders.get(portfolioPreview15.getId());
                        if (list61 == null) {
                            list61 = CollectionsKt.emptyList();
                        }
                        List<InvestmentOrdersEntity.InvestmentOrder> list62 = list61;
                        int i50 = i48;
                        UiModelCta discoverProductCta = investmentsViewModel3.getDiscoverProductCta(accountEntity9.getProduct().getId(), ((XoPortfolioEntity) portfolioDefinition9).getId(), accountEntity9.getProduct().getInvestmentStrategy());
                        InvestmentsViewModel$addPortfolios$handleAccounts$2$2$12 investmentsViewModel$addPortfolios$handleAccounts$2$2$12 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$12(investmentsViewModel3);
                        InvestmentsViewModel$addPortfolios$handleAccounts$2$2$13 investmentsViewModel$addPortfolios$handleAccounts$2$2$13 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$13(investmentsViewModel3);
                        InvestmentsViewModel$addPortfolios$handleAccounts$2$2$14 investmentsViewModel$addPortfolios$handleAccounts$2$2$14 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$14(investmentsViewModel3);
                        InvestmentsViewModel$addPortfolios$handleAccounts$2$2$15 investmentsViewModel$addPortfolios$handleAccounts$2$2$15 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$15(investmentsViewModel3);
                        InvestmentsViewModel$addPortfolios$handleAccounts$2$2$16 investmentsViewModel$addPortfolios$handleAccounts$2$2$16 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$16(investmentsViewModel3);
                        if (!investmentsViewModel3.shouldShowPerformanceAlert(portfolioDefinition9, productEntity, list8)) {
                            investmentsViewModel$addPortfolios$handleAccounts$2$2$16 = null;
                        }
                        PortfolioApplicationRow portfolioErrorRow = portfolioApplicationUtils2.getPortfolioRow(portfolioDefinition9, str2, number16, number17, product, investmentType, investmentStrategy, investmentStyleEntity, investmentAllocationEntity, null, null, null, emptyList, platform, list58, list59, list62, map20, list60, portfolioPromotionInterestsEntity4, discoverProductCta, function14, viewHolderState6, investmentsViewModel$addPortfolios$handleAccounts$2$2$12, investmentsViewModel$addPortfolios$handleAccounts$2$2$13, investmentsViewModel$addPortfolios$handleAccounts$2$2$14, investmentsViewModel$addPortfolios$handleAccounts$2$2$15, investmentsViewModel$addPortfolios$handleAccounts$2$2$16);
                        int i51 = i50;
                        List<AccountEntity> list63 = list56;
                        i46 = i49;
                        it3 = it19;
                        list9 = list58;
                        map5 = map20;
                        InvestmentsViewModel investmentsViewModel14 = investmentsViewModel3;
                        list8.add(portfolioErrorRow);
                        int i392 = i47;
                        CoroutineScope coroutineScope82 = coroutineScope3;
                        coroutine_suspended = obj6;
                        Object obj382 = obj48;
                        Object obj392 = obj5;
                        list10 = list52;
                        int i402 = i46;
                        Object obj402 = obj2;
                        AccountEntity accountEntity72 = accountEntity9;
                        if (it3.hasNext()) {
                            obj21 = it3.next();
                            List<AccountEntity> list64 = list63;
                            AccountEntity.PortfolioPreview portfolioPreview16 = (AccountEntity.PortfolioPreview) obj21;
                            obj4 = obj382;
                            ProductEntity productEntity11 = DomainmodelExtensionsKt.toProductEntity(accountEntity72.getProduct());
                            Object obj49 = coroutine_suspended;
                            performanceType4 = investmentsViewModel14.preferencesManager.getPortfolioPerformanceType();
                            if (performanceType4 == null) {
                                performanceType4 = PreferencesManager.INSTANCE.getDEFAULT_PORTFOLIO_PERFORMANCE_TYPE();
                            }
                            i23 = i392;
                            if (!DomainmodelExtensionsKt.getSupportedPerformanceTypes(productEntity11).contains(performanceType4)) {
                                performanceType4 = null;
                            }
                            if (performanceType4 == null) {
                                performanceType4 = (PerformanceType) CollectionsKt.firstOrNull(DomainmodelExtensionsKt.getSupportedPerformanceTypes(productEntity11));
                            }
                            int i52 = i51;
                            AccountEntity accountEntity10 = accountEntity72;
                            int i53 = i402;
                            async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope82, null, null, new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$disinvestmentRequestsDeferred$1(accountEntity10, investmentsViewModel14, portfolioPreview16, null), 3, null);
                            deferred2 = async$default;
                            async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope82, null, null, new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$portfolioDetailDeferred$1(investmentsViewModel14, portfolioPreview16, null), 3, null);
                            coroutineScope3 = coroutineScope82;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$0 = coroutineScope3;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$1 = investmentsViewModel14;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$2 = list10;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$3 = map6;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$4 = userEntity3;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$5 = list9;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$6 = map5;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$7 = list8;
                            InvestmentsViewModel investmentsViewModel15 = investmentsViewModel14;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$8 = SpillingKt.nullOutSpilledVariable(list64);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$9 = SpillingKt.nullOutSpilledVariable(obj4);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$10 = it2;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$11 = SpillingKt.nullOutSpilledVariable(obj392);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$12 = accountEntity10;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$13 = SpillingKt.nullOutSpilledVariable(obj402);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$14 = it3;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$15 = SpillingKt.nullOutSpilledVariable(obj21);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$16 = portfolioPreview16;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$17 = productEntity11;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$18 = SpillingKt.nullOutSpilledVariable(deferred2);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$19 = async$default2;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$20 = performanceType4;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$21 = null;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$22 = null;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$23 = null;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$24 = null;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$25 = null;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$26 = null;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$27 = null;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$28 = null;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$29 = null;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$30 = null;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$31 = null;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$32 = null;
                            investmentsViewModel$addPortfolios$handleAccounts$13.I$0 = i53;
                            investmentsViewModel$addPortfolios$handleAccounts$13.I$1 = i52;
                            investmentsViewModel$addPortfolios$handleAccounts$13.I$2 = i23;
                            investmentsViewModel$addPortfolios$handleAccounts$13.I$3 = 0;
                            investmentsViewModel$addPortfolios$handleAccounts$13.label = 1;
                            Object await2 = deferred2.await(investmentsViewModel$addPortfolios$handleAccounts$13);
                            if (await2 == obj49) {
                                return obj49;
                            }
                            obj20 = obj49;
                            portfolioPreview6 = portfolioPreview16;
                            obj18 = obj392;
                            accountEntity2 = accountEntity10;
                            i20 = 0;
                            obj22 = await2;
                            i21 = i53;
                            investmentsViewModel7 = investmentsViewModel15;
                            it7 = it3;
                            productEntity4 = productEntity11;
                            i22 = i52;
                            obj19 = obj402;
                            deferred4 = async$default2;
                            list25 = list64;
                            List<? extends PortfolioDisinvestmentRequestEntity> list322 = (List) obj22;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$0 = coroutineScope3;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$1 = investmentsViewModel7;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$2 = list10;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$3 = map6;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$4 = userEntity3;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$5 = list9;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$6 = map5;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$7 = list8;
                            InvestmentsViewModel investmentsViewModel92 = investmentsViewModel7;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$8 = SpillingKt.nullOutSpilledVariable(list25);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$9 = SpillingKt.nullOutSpilledVariable(obj4);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$10 = it2;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$11 = SpillingKt.nullOutSpilledVariable(obj18);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$12 = accountEntity2;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$13 = SpillingKt.nullOutSpilledVariable(obj19);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$14 = it7;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$15 = SpillingKt.nullOutSpilledVariable(obj21);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$16 = portfolioPreview6;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$17 = productEntity4;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$18 = SpillingKt.nullOutSpilledVariable(deferred2);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$19 = SpillingKt.nullOutSpilledVariable(deferred4);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$20 = list322;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$21 = performanceType4;
                            int i282 = i21;
                            investmentsViewModel$addPortfolios$handleAccounts$13.I$0 = i282;
                            AccountEntity.PortfolioPreview portfolioPreview82 = portfolioPreview6;
                            investmentsViewModel$addPortfolios$handleAccounts$13.I$1 = i22;
                            investmentsViewModel$addPortfolios$handleAccounts$13.I$2 = i23;
                            int i292 = i20;
                            investmentsViewModel$addPortfolios$handleAccounts$13.I$3 = i292;
                            investmentsViewModel$addPortfolios$handleAccounts$13.label = 2;
                            Deferred deferred72 = deferred4;
                            i16 = i282;
                            await = deferred72.await(investmentsViewModel$addPortfolios$handleAccounts$13);
                            deferred = deferred72;
                            obj23 = obj20;
                            if (await != obj23) {
                                return obj23;
                            }
                            obj17 = await;
                            investmentsViewModel6 = investmentsViewModel92;
                            int i54 = i22;
                            i18 = i23;
                            i19 = i292;
                            i17 = i54;
                            obj5 = obj18;
                            portfolioPreview5 = portfolioPreview82;
                            obj2 = obj19;
                            obj3 = obj21;
                            obj16 = obj23;
                            list26 = list322;
                            PortfolioDefinition portfolioDefinition42 = (PortfolioDefinition) obj17;
                            PerformanceType performanceType72 = performanceType4;
                            UserDataSource userDataSource2 = investmentsViewModel6.userDataSource;
                            String id2 = portfolioPreview5.getId();
                            List<? extends PerformanceTypeEntity> listOf3 = CollectionsKt.listOf((Object[]) new PerformanceTypeEntity[]{PerformanceTypeEntity.MoneyWeighted, PerformanceTypeEntity.TimeWeighted});
                            List<? extends PortfolioPerformanceEntity.Period> listOf22 = CollectionsKt.listOf((Object[]) new PortfolioPerformanceEntity.Period[]{PortfolioPerformanceEntity.Period.All.INSTANCE, PortfolioPerformanceEntity.Period.YTD.INSTANCE});
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$0 = coroutineScope3;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$1 = investmentsViewModel6;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$2 = list10;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$3 = map6;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$4 = userEntity3;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$5 = list9;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$6 = map5;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$7 = list8;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$8 = SpillingKt.nullOutSpilledVariable(list25);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$9 = SpillingKt.nullOutSpilledVariable(obj4);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$10 = it2;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$11 = SpillingKt.nullOutSpilledVariable(obj5);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$12 = accountEntity2;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$13 = SpillingKt.nullOutSpilledVariable(obj2);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$14 = it7;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$15 = SpillingKt.nullOutSpilledVariable(obj3);
                            AccountEntity.PortfolioPreview portfolioPreview102 = portfolioPreview5;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$16 = portfolioPreview102;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$17 = productEntity4;
                            InvestmentsViewModel investmentsViewModel112 = investmentsViewModel6;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$18 = SpillingKt.nullOutSpilledVariable(deferred2);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$19 = SpillingKt.nullOutSpilledVariable(deferred);
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$20 = list26;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$21 = portfolioDefinition42;
                            List<? extends PortfolioDisinvestmentRequestEntity> list382 = list26;
                            investmentsViewModel$addPortfolios$handleAccounts$13.L$22 = performanceType72;
                            investmentsViewModel$addPortfolios$handleAccounts$13.I$0 = i16;
                            investmentsViewModel$addPortfolios$handleAccounts$13.I$1 = i17;
                            investmentsViewModel$addPortfolios$handleAccounts$13.I$2 = i18;
                            investmentsViewModel$addPortfolios$handleAccounts$13.I$3 = i19;
                            investmentsViewModel$addPortfolios$handleAccounts$13.label = 3;
                            ProductEntity productEntity72 = productEntity4;
                            portfolioPerformances = userDataSource2.getPortfolioPerformances(id2, listOf3, listOf22, investmentsViewModel$addPortfolios$handleAccounts$13);
                            obj12 = obj16;
                            if (portfolioPerformances != obj12) {
                                investmentsViewModel5 = investmentsViewModel112;
                                obj15 = obj12;
                                performanceType3 = performanceType72;
                                i9 = i19;
                                i15 = i18;
                                i14 = i17;
                                i13 = i16;
                                list23 = list25;
                                obj14 = portfolioPerformances;
                                it6 = it7;
                                portfolioDefinition3 = portfolioDefinition42;
                                productEntity3 = productEntity72;
                                portfolioPreview4 = portfolioPreview102;
                                list24 = list382;
                                Either either22 = (Either) obj14;
                                performanceType = performanceType3;
                                if (WhenMappings.$EnumSwitchMapping$2[productEntity3.ordinal()] != 1) {
                                    UserDataSource userDataSource3 = investmentsViewModel5.userDataSource;
                                    String id3 = portfolioPreview4.getId();
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$0 = coroutineScope3;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$1 = investmentsViewModel5;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$2 = list10;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$3 = map6;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$4 = userEntity3;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$5 = list9;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$6 = map5;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$7 = list8;
                                    InvestmentsViewModel investmentsViewModel16 = investmentsViewModel5;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$8 = SpillingKt.nullOutSpilledVariable(list23);
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$9 = SpillingKt.nullOutSpilledVariable(obj4);
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$10 = it2;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$11 = SpillingKt.nullOutSpilledVariable(obj5);
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$12 = accountEntity2;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$13 = SpillingKt.nullOutSpilledVariable(obj2);
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$14 = it6;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$15 = SpillingKt.nullOutSpilledVariable(obj3);
                                    AccountEntity.PortfolioPreview portfolioPreview17 = portfolioPreview4;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$16 = portfolioPreview17;
                                    Iterator it20 = it6;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$17 = productEntity3;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$18 = SpillingKt.nullOutSpilledVariable(deferred2);
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$19 = SpillingKt.nullOutSpilledVariable(deferred);
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$20 = list24;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$21 = portfolioDefinition3;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$22 = either22;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$23 = performanceType;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.I$0 = i13;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.I$1 = i14;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.I$2 = i15;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.I$3 = i9;
                                    investmentsViewModel$addPortfolios$handleAccounts$13.label = 4;
                                    obj13 = userDataSource3.getPortfolioPromotionInterests(id3, investmentsViewModel$addPortfolios$handleAccounts$13);
                                    obj12 = obj15;
                                    if (obj13 != obj12) {
                                        int i55 = i14;
                                        portfolioDefinition2 = portfolioDefinition3;
                                        i11 = i55;
                                        either = either22;
                                        i12 = i15;
                                        obj11 = obj3;
                                        investmentsViewModel4 = investmentsViewModel16;
                                        it5 = it20;
                                        productEntity2 = productEntity3;
                                        portfolioPreview3 = portfolioPreview17;
                                        list21 = list10;
                                        i10 = i13;
                                        list22 = list23;
                                        deferred3 = deferred2;
                                        list20 = list24;
                                        performanceType2 = performanceType;
                                        portfolioPromotionInterestsEntity = (PortfolioPromotionInterestsEntity) ((Either) obj13).getOrNull();
                                        list11 = list22;
                                        list13 = list9;
                                        map7 = map5;
                                        accountEntity = accountEntity2;
                                        performanceType = performanceType2;
                                        investmentsViewModel3 = investmentsViewModel4;
                                        portfolioDefinition = portfolioDefinition2;
                                        list12 = list20;
                                        deferred2 = deferred3;
                                        portfolioPreview = portfolioPreview3;
                                        obj3 = obj11;
                                        it4 = it5;
                                        i4 = i10;
                                        list10 = list21;
                                        i3 = i9;
                                        obj6 = obj12;
                                        i6 = i11;
                                        i5 = i12;
                                        productEntity = productEntity2;
                                        list14 = (List) either.getOrNull();
                                        if (list14 != null) {
                                            Iterator it21 = list14.iterator();
                                            while (true) {
                                                if (!it21.hasNext()) {
                                                    i7 = i6;
                                                    i8 = i5;
                                                    obj10 = null;
                                                    break;
                                                }
                                                obj10 = it21.next();
                                                PortfolioPerformanceEntity portfolioPerformanceEntity = (PortfolioPerformanceEntity) obj10;
                                                i8 = i5;
                                                i7 = i6;
                                                if (Intrinsics.areEqual(portfolioPerformanceEntity.getPeriod(), PortfolioPerformanceEntity.Period.All.INSTANCE) && portfolioPerformanceEntity.getPerformanceType() == PerformanceTypeEntity.TimeWeighted) {
                                                    break;
                                                }
                                                i5 = i8;
                                                i6 = i7;
                                            }
                                            PortfolioPerformanceEntity portfolioPerformanceEntity2 = (PortfolioPerformanceEntity) obj10;
                                            if (portfolioPerformanceEntity2 != null) {
                                                number = portfolioPerformanceEntity2.getValue();
                                                list15 = (List) either.getOrNull();
                                                if (list15 == null) {
                                                    Iterator it22 = list15.iterator();
                                                    while (true) {
                                                        if (!it22.hasNext()) {
                                                            number2 = number;
                                                            obj9 = null;
                                                            break;
                                                        }
                                                        obj9 = it22.next();
                                                        PortfolioPerformanceEntity portfolioPerformanceEntity3 = (PortfolioPerformanceEntity) obj9;
                                                        number2 = number;
                                                        Iterator it23 = it22;
                                                        if (Intrinsics.areEqual(portfolioPerformanceEntity3.getPeriod(), PortfolioPerformanceEntity.Period.All.INSTANCE) && portfolioPerformanceEntity3.getPerformanceType() == PerformanceTypeEntity.MoneyWeighted) {
                                                            break;
                                                        }
                                                        number = number2;
                                                        it22 = it23;
                                                    }
                                                    PortfolioPerformanceEntity portfolioPerformanceEntity4 = (PortfolioPerformanceEntity) obj9;
                                                    if (portfolioPerformanceEntity4 != null) {
                                                        number3 = portfolioPerformanceEntity4.getValue();
                                                        list16 = (List) either.getOrNull();
                                                        if (list16 != null) {
                                                            Iterator it24 = list16.iterator();
                                                            while (true) {
                                                                if (!it24.hasNext()) {
                                                                    number4 = number3;
                                                                    obj8 = null;
                                                                    break;
                                                                }
                                                                obj8 = it24.next();
                                                                PortfolioPerformanceEntity portfolioPerformanceEntity5 = (PortfolioPerformanceEntity) obj8;
                                                                number4 = number3;
                                                                Iterator it25 = it24;
                                                                if (Intrinsics.areEqual(portfolioPerformanceEntity5.getPeriod(), PortfolioPerformanceEntity.Period.YTD.INSTANCE) && portfolioPerformanceEntity5.getPerformanceType() == PerformanceTypeEntity.TimeWeighted) {
                                                                    break;
                                                                }
                                                                number3 = number4;
                                                                it24 = it25;
                                                            }
                                                            PortfolioPerformanceEntity portfolioPerformanceEntity6 = (PortfolioPerformanceEntity) obj8;
                                                            if (portfolioPerformanceEntity6 != null) {
                                                                number5 = portfolioPerformanceEntity6.getValue();
                                                                list17 = (List) either.getOrNull();
                                                                if (list17 == null) {
                                                                    Iterator it26 = list17.iterator();
                                                                    while (true) {
                                                                        if (!it26.hasNext()) {
                                                                            number6 = number5;
                                                                            obj7 = null;
                                                                            break;
                                                                        }
                                                                        obj7 = it26.next();
                                                                        PortfolioPerformanceEntity portfolioPerformanceEntity7 = (PortfolioPerformanceEntity) obj7;
                                                                        number6 = number5;
                                                                        Iterator it27 = it26;
                                                                        if (Intrinsics.areEqual(portfolioPerformanceEntity7.getPeriod(), PortfolioPerformanceEntity.Period.YTD.INSTANCE) && portfolioPerformanceEntity7.getPerformanceType() == PerformanceTypeEntity.MoneyWeighted) {
                                                                            break;
                                                                        }
                                                                        number5 = number6;
                                                                        it26 = it27;
                                                                    }
                                                                    PortfolioPerformanceEntity portfolioPerformanceEntity8 = (PortfolioPerformanceEntity) obj7;
                                                                    if (portfolioPerformanceEntity8 != null) {
                                                                        number7 = portfolioPerformanceEntity8.getValue();
                                                                        int i56 = performanceType == null ? -1 : WhenMappings.$EnumSwitchMapping$3[performanceType.ordinal()];
                                                                        number8 = number7;
                                                                        number9 = i56 == 1 ? number2 : i56 != 2 ? null : number4;
                                                                        if (number9 != null) {
                                                                            String firstInvestmentOn = portfolioDefinition != null ? portfolioDefinition.getFirstInvestmentOn() : null;
                                                                            if (firstInvestmentOn != null && firstInvestmentOn.length() != 0) {
                                                                                number10 = number9;
                                                                                int i57 = performanceType != null ? -1 : WhenMappings.$EnumSwitchMapping$3[performanceType.ordinal()];
                                                                                number11 = i57 == 1 ? number6 : i57 != 2 ? null : number8;
                                                                                if (number11 == null) {
                                                                                    Calendar calendar = Calendar.getInstance();
                                                                                    Number number18 = number11;
                                                                                    MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
                                                                                    if (portfolioDefinition != null) {
                                                                                        i46 = i4;
                                                                                        str = portfolioDefinition.getFirstInvestmentOn();
                                                                                    } else {
                                                                                        i46 = i4;
                                                                                        str = null;
                                                                                    }
                                                                                    Date parseServerDate = mfStringUtils.parseServerDate(str);
                                                                                    if (parseServerDate != null) {
                                                                                        calendar.setTime(parseServerDate);
                                                                                        Unit unit = Unit.INSTANCE;
                                                                                    }
                                                                                    Calendar calendar2 = Calendar.getInstance();
                                                                                    portfolioPreview14 = portfolioPreview;
                                                                                    calendar2.set(6, 1);
                                                                                    if (calendar.before(calendar2)) {
                                                                                        number12 = number18;
                                                                                        Iterator it162 = it4;
                                                                                        if (portfolioDefinition instanceof PortfolioEntity) {
                                                                                            PortfolioEntity portfolioEntity = (PortfolioEntity) portfolioDefinition;
                                                                                            boolean z = portfolioEntity.getPortfolioType() == PortfolioTypeEntity.LIFE_INSURANCE;
                                                                                            if (portfolioEntity.getNetContribution().doubleValue() > 0.0d || portfolioEntity.getMarketValue().doubleValue() > 0.0d) {
                                                                                                if (z) {
                                                                                                    viewHolderState = ViewHolderState.READY;
                                                                                                } else {
                                                                                                    list10.add(new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda44
                                                                                                        @Override // kotlin.jvm.functions.Function0
                                                                                                        public final Object invoke() {
                                                                                                            Unit addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$53;
                                                                                                            addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$53 = InvestmentsViewModel.addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$53(InvestmentsViewModel.this, portfolioDefinition, accountEntity);
                                                                                                            return addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$53;
                                                                                                        }
                                                                                                    });
                                                                                                    viewHolderState = ViewHolderState.LOADING;
                                                                                                }
                                                                                            } else if (z) {
                                                                                                viewHolderState = ViewHolderState.READY;
                                                                                            } else {
                                                                                                list10.add(new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda22
                                                                                                    @Override // kotlin.jvm.functions.Function0
                                                                                                    public final Object invoke() {
                                                                                                        Unit addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$51;
                                                                                                        addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$51 = InvestmentsViewModel.addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$51(InvestmentsViewModel.this, portfolioDefinition);
                                                                                                        return addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$51;
                                                                                                    }
                                                                                                });
                                                                                                viewHolderState2 = ViewHolderState.LOADING;
                                                                                                function1 = new Function1() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda33
                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                    public final Object invoke(Object obj50) {
                                                                                                        Unit addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$52;
                                                                                                        addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$52 = InvestmentsViewModel.addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$52((View) obj50);
                                                                                                        return addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$52;
                                                                                                    }
                                                                                                };
                                                                                                portfolioPreview2 = portfolioPreview14;
                                                                                                PortfolioApplicationUtils portfolioApplicationUtils3 = PortfolioApplicationUtils.INSTANCE;
                                                                                                String str3 = map6.get(portfolioPreview2.getId());
                                                                                                AccountProductEntity product2 = accountEntity.getProduct();
                                                                                                PortfolioTypeEntity investmentType2 = accountEntity.getProduct().getInvestmentType();
                                                                                                InvestmentStrategyEntity investmentStrategy2 = accountEntity.getProduct().getInvestmentStrategy();
                                                                                                InvestmentStyleEntity investmentStyle = portfolioEntity.getRecommendation().getInvestmentStyle();
                                                                                                InvestmentAllocationEntity investmentAllocation = portfolioEntity.getRecommendation().getInvestmentAllocation();
                                                                                                Integer boxInt = Boxing.boxInt(portfolioEntity.getRecommendation().getRiskLevel());
                                                                                                Integer boxInt2 = Boxing.boxInt(portfolioEntity.getMaxPortfolioLevels().intValue());
                                                                                                String modelPortfolioId = portfolioEntity.getModelPortfolioId();
                                                                                                List<String> satellites = portfolioEntity.getRecommendation().getSatellites();
                                                                                                PlatformEntity platform2 = userEntity3.getPlatform();
                                                                                                list18 = investmentsViewModel3.mCachedPaymentOrders.get(portfolioPreview2.getId());
                                                                                                if (list18 == null) {
                                                                                                    list18 = CollectionsKt.emptyList();
                                                                                                }
                                                                                                List<PaymentOrderEntity> list65 = list18;
                                                                                                list19 = investmentsViewModel3.mCachedInvestmentOrders.get(portfolioPreview2.getId());
                                                                                                if (list19 == null) {
                                                                                                    list19 = CollectionsKt.emptyList();
                                                                                                }
                                                                                                List<InvestmentOrdersEntity.InvestmentOrder> list66 = list19;
                                                                                                InvestmentsViewModel$addPortfolios$handleAccounts$2$2$4 investmentsViewModel$addPortfolios$handleAccounts$2$2$4 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$4(investmentsViewModel3);
                                                                                                InvestmentsViewModel$addPortfolios$handleAccounts$2$2$5 investmentsViewModel$addPortfolios$handleAccounts$2$2$5 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$5(investmentsViewModel3);
                                                                                                InvestmentsViewModel$addPortfolios$handleAccounts$2$2$6 investmentsViewModel$addPortfolios$handleAccounts$2$2$6 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$6(investmentsViewModel3);
                                                                                                InvestmentsViewModel$addPortfolios$handleAccounts$2$2$7 investmentsViewModel$addPortfolios$handleAccounts$2$2$7 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$7(investmentsViewModel3);
                                                                                                InvestmentsViewModel$addPortfolios$handleAccounts$2$2$8 investmentsViewModel$addPortfolios$handleAccounts$2$2$8 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$8(investmentsViewModel3);
                                                                                                if (!investmentsViewModel3.shouldShowPerformanceAlert(portfolioDefinition, productEntity, list8)) {
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$2$2$8 = null;
                                                                                                }
                                                                                                PortfolioDefinition portfolioDefinition10 = portfolioDefinition;
                                                                                                list9 = list13;
                                                                                                portfolioErrorRow = portfolioApplicationUtils3.getPortfolioRow(portfolioDefinition10, str3, number10, number12, product2, investmentType2, investmentStrategy2, investmentStyle, investmentAllocation, boxInt, boxInt2, modelPortfolioId, satellites, platform2, list13, list65, list66, map7, list12, portfolioPromotionInterestsEntity, null, function1, viewHolderState2, investmentsViewModel$addPortfolios$handleAccounts$2$2$4, investmentsViewModel$addPortfolios$handleAccounts$2$2$5, investmentsViewModel$addPortfolios$handleAccounts$2$2$6, investmentsViewModel$addPortfolios$handleAccounts$2$2$7, investmentsViewModel$addPortfolios$handleAccounts$2$2$8);
                                                                                                accountEntity9 = accountEntity;
                                                                                                it3 = it162;
                                                                                                map5 = map7;
                                                                                                obj48 = obj4;
                                                                                                list63 = list11;
                                                                                                i51 = i7;
                                                                                                investmentsViewModel14 = investmentsViewModel3;
                                                                                                list52 = list10;
                                                                                                i47 = i8;
                                                                                            }
                                                                                            viewHolderState2 = viewHolderState;
                                                                                            portfolioPreview2 = portfolioPreview14;
                                                                                            function1 = null;
                                                                                            PortfolioApplicationUtils portfolioApplicationUtils32 = PortfolioApplicationUtils.INSTANCE;
                                                                                            String str32 = map6.get(portfolioPreview2.getId());
                                                                                            AccountProductEntity product22 = accountEntity.getProduct();
                                                                                            PortfolioTypeEntity investmentType22 = accountEntity.getProduct().getInvestmentType();
                                                                                            InvestmentStrategyEntity investmentStrategy22 = accountEntity.getProduct().getInvestmentStrategy();
                                                                                            InvestmentStyleEntity investmentStyle2 = portfolioEntity.getRecommendation().getInvestmentStyle();
                                                                                            InvestmentAllocationEntity investmentAllocation2 = portfolioEntity.getRecommendation().getInvestmentAllocation();
                                                                                            Integer boxInt3 = Boxing.boxInt(portfolioEntity.getRecommendation().getRiskLevel());
                                                                                            Integer boxInt22 = Boxing.boxInt(portfolioEntity.getMaxPortfolioLevels().intValue());
                                                                                            String modelPortfolioId2 = portfolioEntity.getModelPortfolioId();
                                                                                            List<String> satellites2 = portfolioEntity.getRecommendation().getSatellites();
                                                                                            PlatformEntity platform22 = userEntity3.getPlatform();
                                                                                            list18 = investmentsViewModel3.mCachedPaymentOrders.get(portfolioPreview2.getId());
                                                                                            if (list18 == null) {
                                                                                            }
                                                                                            List<PaymentOrderEntity> list652 = list18;
                                                                                            list19 = investmentsViewModel3.mCachedInvestmentOrders.get(portfolioPreview2.getId());
                                                                                            if (list19 == null) {
                                                                                            }
                                                                                            List<InvestmentOrdersEntity.InvestmentOrder> list662 = list19;
                                                                                            InvestmentsViewModel$addPortfolios$handleAccounts$2$2$4 investmentsViewModel$addPortfolios$handleAccounts$2$2$42 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$4(investmentsViewModel3);
                                                                                            InvestmentsViewModel$addPortfolios$handleAccounts$2$2$5 investmentsViewModel$addPortfolios$handleAccounts$2$2$52 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$5(investmentsViewModel3);
                                                                                            InvestmentsViewModel$addPortfolios$handleAccounts$2$2$6 investmentsViewModel$addPortfolios$handleAccounts$2$2$62 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$6(investmentsViewModel3);
                                                                                            InvestmentsViewModel$addPortfolios$handleAccounts$2$2$7 investmentsViewModel$addPortfolios$handleAccounts$2$2$72 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$7(investmentsViewModel3);
                                                                                            InvestmentsViewModel$addPortfolios$handleAccounts$2$2$8 investmentsViewModel$addPortfolios$handleAccounts$2$2$82 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$8(investmentsViewModel3);
                                                                                            if (!investmentsViewModel3.shouldShowPerformanceAlert(portfolioDefinition, productEntity, list8)) {
                                                                                            }
                                                                                            PortfolioDefinition portfolioDefinition102 = portfolioDefinition;
                                                                                            list9 = list13;
                                                                                            portfolioErrorRow = portfolioApplicationUtils32.getPortfolioRow(portfolioDefinition102, str32, number10, number12, product22, investmentType22, investmentStrategy22, investmentStyle2, investmentAllocation2, boxInt3, boxInt22, modelPortfolioId2, satellites2, platform22, list13, list652, list662, map7, list12, portfolioPromotionInterestsEntity, null, function1, viewHolderState2, investmentsViewModel$addPortfolios$handleAccounts$2$2$42, investmentsViewModel$addPortfolios$handleAccounts$2$2$52, investmentsViewModel$addPortfolios$handleAccounts$2$2$62, investmentsViewModel$addPortfolios$handleAccounts$2$2$72, investmentsViewModel$addPortfolios$handleAccounts$2$2$82);
                                                                                            accountEntity9 = accountEntity;
                                                                                            it3 = it162;
                                                                                            map5 = map7;
                                                                                            obj48 = obj4;
                                                                                            list63 = list11;
                                                                                            i51 = i7;
                                                                                            investmentsViewModel14 = investmentsViewModel3;
                                                                                            list52 = list10;
                                                                                            i47 = i8;
                                                                                        } else {
                                                                                            final PortfolioDefinition portfolioDefinition11 = portfolioDefinition;
                                                                                            number15 = number12;
                                                                                            list9 = list13;
                                                                                            map18 = map7;
                                                                                            List<? extends PortfolioDisinvestmentRequestEntity> list67 = list12;
                                                                                            PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity5 = portfolioPromotionInterestsEntity;
                                                                                            if (portfolioDefinition11 instanceof XoPortfolioEntity) {
                                                                                                list53 = list67;
                                                                                                List<AbsDashboardViewHolderModel> list68 = list8;
                                                                                                if (!Intrinsics.areEqual(number2 != null ? Boxing.boxDouble(number2.doubleValue()) : null, 0.0d)) {
                                                                                                    if (!Intrinsics.areEqual(number4 != null ? Boxing.boxDouble(number4.doubleValue()) : null, 0.0d)) {
                                                                                                        list10.add(new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda49
                                                                                                            @Override // kotlin.jvm.functions.Function0
                                                                                                            public final Object invoke() {
                                                                                                                Unit addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$56;
                                                                                                                addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$56 = InvestmentsViewModel.addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$56(InvestmentsViewModel.this, portfolioDefinition11, accountEntity);
                                                                                                                return addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$56;
                                                                                                            }
                                                                                                        });
                                                                                                        ViewHolderState viewHolderState7 = ViewHolderState.LOADING;
                                                                                                        list57 = investmentsViewModel3.mCachedPaymentOrders.get(portfolioPreview14.getId());
                                                                                                        if (list57 == null) {
                                                                                                            list57 = CollectionsKt.emptyList();
                                                                                                        }
                                                                                                        accountEntity9 = accountEntity;
                                                                                                        viewHolderState6 = viewHolderState7;
                                                                                                        list58 = list9;
                                                                                                        map20 = map18;
                                                                                                        portfolioPromotionInterestsEntity4 = portfolioPromotionInterestsEntity5;
                                                                                                        obj46 = obj6;
                                                                                                        obj48 = obj4;
                                                                                                        portfolioPreview15 = portfolioPreview14;
                                                                                                        list8 = list68;
                                                                                                        function14 = null;
                                                                                                        it19 = it162;
                                                                                                        i48 = i7;
                                                                                                        portfolioDefinition9 = portfolioDefinition11;
                                                                                                        list52 = list10;
                                                                                                        list56 = list11;
                                                                                                        i47 = i8;
                                                                                                        List<PaymentOrderEntity> list592 = list57;
                                                                                                        int i492 = i46;
                                                                                                        Number number162 = number10;
                                                                                                        List<? extends PortfolioDisinvestmentRequestEntity> list602 = list53;
                                                                                                        Number number172 = number15;
                                                                                                        PortfolioApplicationUtils portfolioApplicationUtils22 = PortfolioApplicationUtils.INSTANCE;
                                                                                                        obj6 = obj46;
                                                                                                        String str22 = map6.get(portfolioPreview15.getId());
                                                                                                        AccountProductEntity product3 = accountEntity9.getProduct();
                                                                                                        PortfolioTypeEntity investmentType3 = accountEntity9.getProduct().getInvestmentType();
                                                                                                        InvestmentStrategyEntity investmentStrategy3 = accountEntity9.getProduct().getInvestmentStrategy();
                                                                                                        InvestmentStyleEntity investmentStyleEntity2 = InvestmentStyleEntity.Undefined;
                                                                                                        InvestmentAllocationEntity investmentAllocationEntity2 = InvestmentAllocationEntity.Undefined;
                                                                                                        List<String> emptyList2 = CollectionsKt.emptyList();
                                                                                                        PlatformEntity platform3 = userEntity3.getPlatform();
                                                                                                        List<InvestmentOrdersEntity.InvestmentOrder> list612 = investmentsViewModel3.mCachedInvestmentOrders.get(portfolioPreview15.getId());
                                                                                                        if (list612 == null) {
                                                                                                        }
                                                                                                        List<InvestmentOrdersEntity.InvestmentOrder> list622 = list612;
                                                                                                        int i502 = i48;
                                                                                                        UiModelCta discoverProductCta2 = investmentsViewModel3.getDiscoverProductCta(accountEntity9.getProduct().getId(), ((XoPortfolioEntity) portfolioDefinition9).getId(), accountEntity9.getProduct().getInvestmentStrategy());
                                                                                                        InvestmentsViewModel$addPortfolios$handleAccounts$2$2$12 investmentsViewModel$addPortfolios$handleAccounts$2$2$122 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$12(investmentsViewModel3);
                                                                                                        InvestmentsViewModel$addPortfolios$handleAccounts$2$2$13 investmentsViewModel$addPortfolios$handleAccounts$2$2$132 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$13(investmentsViewModel3);
                                                                                                        InvestmentsViewModel$addPortfolios$handleAccounts$2$2$14 investmentsViewModel$addPortfolios$handleAccounts$2$2$142 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$14(investmentsViewModel3);
                                                                                                        InvestmentsViewModel$addPortfolios$handleAccounts$2$2$15 investmentsViewModel$addPortfolios$handleAccounts$2$2$152 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$15(investmentsViewModel3);
                                                                                                        InvestmentsViewModel$addPortfolios$handleAccounts$2$2$16 investmentsViewModel$addPortfolios$handleAccounts$2$2$162 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$16(investmentsViewModel3);
                                                                                                        if (!investmentsViewModel3.shouldShowPerformanceAlert(portfolioDefinition9, productEntity, list8)) {
                                                                                                        }
                                                                                                        PortfolioApplicationRow portfolioErrorRow2 = portfolioApplicationUtils22.getPortfolioRow(portfolioDefinition9, str22, number162, number172, product3, investmentType3, investmentStrategy3, investmentStyleEntity2, investmentAllocationEntity2, null, null, null, emptyList2, platform3, list58, list592, list622, map20, list602, portfolioPromotionInterestsEntity4, discoverProductCta2, function14, viewHolderState6, investmentsViewModel$addPortfolios$handleAccounts$2$2$122, investmentsViewModel$addPortfolios$handleAccounts$2$2$132, investmentsViewModel$addPortfolios$handleAccounts$2$2$142, investmentsViewModel$addPortfolios$handleAccounts$2$2$152, investmentsViewModel$addPortfolios$handleAccounts$2$2$162);
                                                                                                        int i512 = i502;
                                                                                                        List<AccountEntity> list632 = list56;
                                                                                                        i46 = i492;
                                                                                                        it3 = it19;
                                                                                                        list9 = list58;
                                                                                                        map5 = map20;
                                                                                                        InvestmentsViewModel investmentsViewModel142 = investmentsViewModel3;
                                                                                                    }
                                                                                                }
                                                                                                viewHolderState5 = ViewHolderState.READY;
                                                                                                XoPortfolioEntity xoPortfolioEntity = (XoPortfolioEntity) portfolioDefinition11;
                                                                                                function13 = new Function1() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda48
                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                    public final Object invoke(Object obj50) {
                                                                                                        Unit addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$55;
                                                                                                        addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$55 = InvestmentsViewModel.addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$55(InvestmentsViewModel.this, portfolioDefinition11, accountEntity, (View) obj50);
                                                                                                        return addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$55;
                                                                                                    }
                                                                                                };
                                                                                                list57 = investmentsViewModel3.mCachedPaymentOrders.get(xoPortfolioEntity.getId());
                                                                                                if (list57 == null) {
                                                                                                    String id4 = xoPortfolioEntity.getId();
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$0 = coroutineScope3;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$1 = investmentsViewModel3;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$2 = list10;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$3 = map6;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$4 = userEntity3;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$5 = list9;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$6 = map18;
                                                                                                    list8 = list68;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$7 = list8;
                                                                                                    List<Function0<Unit>> list69 = list10;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$8 = SpillingKt.nullOutSpilledVariable(list11);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$9 = SpillingKt.nullOutSpilledVariable(obj4);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$10 = it2;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$11 = SpillingKt.nullOutSpilledVariable(obj5);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$12 = accountEntity;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$13 = SpillingKt.nullOutSpilledVariable(obj2);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$14 = it162;
                                                                                                    accountEntity9 = accountEntity;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$15 = SpillingKt.nullOutSpilledVariable(obj3);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$16 = portfolioPreview14;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$17 = productEntity;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$18 = SpillingKt.nullOutSpilledVariable(deferred2);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$19 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$20 = list53;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$21 = portfolioDefinition11;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$22 = SpillingKt.nullOutSpilledVariable(either);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$23 = portfolioPromotionInterestsEntity5;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$24 = SpillingKt.nullOutSpilledVariable(performanceType);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$25 = SpillingKt.nullOutSpilledVariable(number2);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$26 = SpillingKt.nullOutSpilledVariable(number4);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$27 = SpillingKt.nullOutSpilledVariable(number8);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$28 = number10;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$29 = number15;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$30 = viewHolderState5;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$31 = function13;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.L$32 = SpillingKt.nullOutSpilledVariable(number6);
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.I$0 = i46;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.I$1 = i7;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.I$2 = i8;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.I$3 = i3;
                                                                                                    investmentsViewModel$addPortfolios$handleAccounts$13.label = 5;
                                                                                                    Object fetchPaymentOrders = investmentsViewModel3.fetchPaymentOrders(id4, investmentsViewModel$addPortfolios$handleAccounts$13);
                                                                                                    obj46 = obj6;
                                                                                                    if (fetchPaymentOrders == obj46) {
                                                                                                        return obj46;
                                                                                                    }
                                                                                                    it19 = it162;
                                                                                                    portfolioPromotionInterestsEntity2 = portfolioPromotionInterestsEntity5;
                                                                                                    i45 = i7;
                                                                                                    viewHolderState4 = viewHolderState5;
                                                                                                    investmentsViewModel13 = investmentsViewModel3;
                                                                                                    userEntity8 = userEntity3;
                                                                                                    obj42 = fetchPaymentOrders;
                                                                                                    obj47 = obj4;
                                                                                                    list52 = list69;
                                                                                                    list54 = list11;
                                                                                                    productEntity10 = productEntity;
                                                                                                    portfolioDefinition8 = portfolioDefinition11;
                                                                                                    number14 = number10;
                                                                                                    i42 = i8;
                                                                                                    number10 = number14;
                                                                                                    PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity32 = portfolioPromotionInterestsEntity2;
                                                                                                    List<PaymentEntity> list552 = list9;
                                                                                                    List<AccountEntity> list562 = list54;
                                                                                                    int i472 = i42;
                                                                                                    PortfolioDefinition portfolioDefinition92 = portfolioDefinition8;
                                                                                                    productEntity = productEntity10;
                                                                                                    List<PaymentOrderEntity> list572 = (List) obj42;
                                                                                                    userEntity3 = userEntity8;
                                                                                                    ViewHolderState viewHolderState52 = viewHolderState4;
                                                                                                    Object obj482 = obj47;
                                                                                                    investmentsViewModel3 = investmentsViewModel13;
                                                                                                    Map<PortfolioProductType, PortfolioConstraintCreation[]> map192 = map18;
                                                                                                    AccountEntity.PortfolioPreview portfolioPreview152 = portfolioPreview14;
                                                                                                    CoroutineScope coroutineScope102 = coroutineScope3;
                                                                                                    ViewHolderState viewHolderState62 = viewHolderState52;
                                                                                                    Function1<? super View, Unit> function142 = function13;
                                                                                                    coroutineScope3 = coroutineScope102;
                                                                                                    int i482 = i45;
                                                                                                    Map<PortfolioProductType, PortfolioConstraintCreation[]> map202 = map192;
                                                                                                    PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity42 = portfolioPromotionInterestsEntity32;
                                                                                                    List<PaymentEntity> list582 = list552;
                                                                                                    List<PaymentOrderEntity> list5922 = list572;
                                                                                                    int i4922 = i46;
                                                                                                    Number number1622 = number10;
                                                                                                    List<? extends PortfolioDisinvestmentRequestEntity> list6022 = list53;
                                                                                                    Number number1722 = number15;
                                                                                                    PortfolioApplicationUtils portfolioApplicationUtils222 = PortfolioApplicationUtils.INSTANCE;
                                                                                                    obj6 = obj46;
                                                                                                    String str222 = map6.get(portfolioPreview152.getId());
                                                                                                    AccountProductEntity product32 = accountEntity9.getProduct();
                                                                                                    PortfolioTypeEntity investmentType32 = accountEntity9.getProduct().getInvestmentType();
                                                                                                    InvestmentStrategyEntity investmentStrategy32 = accountEntity9.getProduct().getInvestmentStrategy();
                                                                                                    InvestmentStyleEntity investmentStyleEntity22 = InvestmentStyleEntity.Undefined;
                                                                                                    InvestmentAllocationEntity investmentAllocationEntity22 = InvestmentAllocationEntity.Undefined;
                                                                                                    List<String> emptyList22 = CollectionsKt.emptyList();
                                                                                                    PlatformEntity platform32 = userEntity3.getPlatform();
                                                                                                    List<InvestmentOrdersEntity.InvestmentOrder> list6122 = investmentsViewModel3.mCachedInvestmentOrders.get(portfolioPreview152.getId());
                                                                                                    if (list6122 == null) {
                                                                                                    }
                                                                                                    List<InvestmentOrdersEntity.InvestmentOrder> list6222 = list6122;
                                                                                                    int i5022 = i482;
                                                                                                    UiModelCta discoverProductCta22 = investmentsViewModel3.getDiscoverProductCta(accountEntity9.getProduct().getId(), ((XoPortfolioEntity) portfolioDefinition92).getId(), accountEntity9.getProduct().getInvestmentStrategy());
                                                                                                    InvestmentsViewModel$addPortfolios$handleAccounts$2$2$12 investmentsViewModel$addPortfolios$handleAccounts$2$2$1222 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$12(investmentsViewModel3);
                                                                                                    InvestmentsViewModel$addPortfolios$handleAccounts$2$2$13 investmentsViewModel$addPortfolios$handleAccounts$2$2$1322 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$13(investmentsViewModel3);
                                                                                                    InvestmentsViewModel$addPortfolios$handleAccounts$2$2$14 investmentsViewModel$addPortfolios$handleAccounts$2$2$1422 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$14(investmentsViewModel3);
                                                                                                    InvestmentsViewModel$addPortfolios$handleAccounts$2$2$15 investmentsViewModel$addPortfolios$handleAccounts$2$2$1522 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$15(investmentsViewModel3);
                                                                                                    InvestmentsViewModel$addPortfolios$handleAccounts$2$2$16 investmentsViewModel$addPortfolios$handleAccounts$2$2$1622 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$16(investmentsViewModel3);
                                                                                                    if (!investmentsViewModel3.shouldShowPerformanceAlert(portfolioDefinition92, productEntity, list8)) {
                                                                                                    }
                                                                                                    PortfolioApplicationRow portfolioErrorRow22 = portfolioApplicationUtils222.getPortfolioRow(portfolioDefinition92, str222, number1622, number1722, product32, investmentType32, investmentStrategy32, investmentStyleEntity22, investmentAllocationEntity22, null, null, null, emptyList22, platform32, list582, list5922, list6222, map202, list6022, portfolioPromotionInterestsEntity42, discoverProductCta22, function142, viewHolderState62, investmentsViewModel$addPortfolios$handleAccounts$2$2$1222, investmentsViewModel$addPortfolios$handleAccounts$2$2$1322, investmentsViewModel$addPortfolios$handleAccounts$2$2$1422, investmentsViewModel$addPortfolios$handleAccounts$2$2$1522, investmentsViewModel$addPortfolios$handleAccounts$2$2$1622);
                                                                                                    int i5122 = i5022;
                                                                                                    List<AccountEntity> list6322 = list562;
                                                                                                    i46 = i4922;
                                                                                                    it3 = it19;
                                                                                                    list9 = list582;
                                                                                                    map5 = map202;
                                                                                                    InvestmentsViewModel investmentsViewModel1422 = investmentsViewModel3;
                                                                                                } else {
                                                                                                    accountEntity9 = accountEntity;
                                                                                                    obj46 = obj6;
                                                                                                    list8 = list68;
                                                                                                    i45 = i7;
                                                                                                    list552 = list9;
                                                                                                    portfolioPromotionInterestsEntity32 = portfolioPromotionInterestsEntity5;
                                                                                                    obj482 = obj4;
                                                                                                    list52 = list10;
                                                                                                    portfolioDefinition92 = portfolioDefinition11;
                                                                                                    it19 = it162;
                                                                                                    list562 = list11;
                                                                                                    i472 = i8;
                                                                                                    map192 = map18;
                                                                                                    coroutineScope102 = coroutineScope3;
                                                                                                    portfolioPreview152 = portfolioPreview14;
                                                                                                    ViewHolderState viewHolderState622 = viewHolderState52;
                                                                                                    Function1<? super View, Unit> function1422 = function13;
                                                                                                    coroutineScope3 = coroutineScope102;
                                                                                                    int i4822 = i45;
                                                                                                    Map<PortfolioProductType, PortfolioConstraintCreation[]> map2022 = map192;
                                                                                                    PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity422 = portfolioPromotionInterestsEntity32;
                                                                                                    List<PaymentEntity> list5822 = list552;
                                                                                                    List<PaymentOrderEntity> list59222 = list572;
                                                                                                    int i49222 = i46;
                                                                                                    Number number16222 = number10;
                                                                                                    List<? extends PortfolioDisinvestmentRequestEntity> list60222 = list53;
                                                                                                    Number number17222 = number15;
                                                                                                    PortfolioApplicationUtils portfolioApplicationUtils2222 = PortfolioApplicationUtils.INSTANCE;
                                                                                                    obj6 = obj46;
                                                                                                    String str2222 = map6.get(portfolioPreview152.getId());
                                                                                                    AccountProductEntity product322 = accountEntity9.getProduct();
                                                                                                    PortfolioTypeEntity investmentType322 = accountEntity9.getProduct().getInvestmentType();
                                                                                                    InvestmentStrategyEntity investmentStrategy322 = accountEntity9.getProduct().getInvestmentStrategy();
                                                                                                    InvestmentStyleEntity investmentStyleEntity222 = InvestmentStyleEntity.Undefined;
                                                                                                    InvestmentAllocationEntity investmentAllocationEntity222 = InvestmentAllocationEntity.Undefined;
                                                                                                    List<String> emptyList222 = CollectionsKt.emptyList();
                                                                                                    PlatformEntity platform322 = userEntity3.getPlatform();
                                                                                                    List<InvestmentOrdersEntity.InvestmentOrder> list61222 = investmentsViewModel3.mCachedInvestmentOrders.get(portfolioPreview152.getId());
                                                                                                    if (list61222 == null) {
                                                                                                    }
                                                                                                    List<InvestmentOrdersEntity.InvestmentOrder> list62222 = list61222;
                                                                                                    int i50222 = i4822;
                                                                                                    UiModelCta discoverProductCta222 = investmentsViewModel3.getDiscoverProductCta(accountEntity9.getProduct().getId(), ((XoPortfolioEntity) portfolioDefinition92).getId(), accountEntity9.getProduct().getInvestmentStrategy());
                                                                                                    InvestmentsViewModel$addPortfolios$handleAccounts$2$2$12 investmentsViewModel$addPortfolios$handleAccounts$2$2$12222 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$12(investmentsViewModel3);
                                                                                                    InvestmentsViewModel$addPortfolios$handleAccounts$2$2$13 investmentsViewModel$addPortfolios$handleAccounts$2$2$13222 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$13(investmentsViewModel3);
                                                                                                    InvestmentsViewModel$addPortfolios$handleAccounts$2$2$14 investmentsViewModel$addPortfolios$handleAccounts$2$2$14222 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$14(investmentsViewModel3);
                                                                                                    InvestmentsViewModel$addPortfolios$handleAccounts$2$2$15 investmentsViewModel$addPortfolios$handleAccounts$2$2$15222 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$15(investmentsViewModel3);
                                                                                                    InvestmentsViewModel$addPortfolios$handleAccounts$2$2$16 investmentsViewModel$addPortfolios$handleAccounts$2$2$16222 = new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$16(investmentsViewModel3);
                                                                                                    if (!investmentsViewModel3.shouldShowPerformanceAlert(portfolioDefinition92, productEntity, list8)) {
                                                                                                    }
                                                                                                    PortfolioApplicationRow portfolioErrorRow222 = portfolioApplicationUtils2222.getPortfolioRow(portfolioDefinition92, str2222, number16222, number17222, product322, investmentType322, investmentStrategy322, investmentStyleEntity222, investmentAllocationEntity222, null, null, null, emptyList222, platform322, list5822, list59222, list62222, map2022, list60222, portfolioPromotionInterestsEntity422, discoverProductCta222, function1422, viewHolderState622, investmentsViewModel$addPortfolios$handleAccounts$2$2$12222, investmentsViewModel$addPortfolios$handleAccounts$2$2$13222, investmentsViewModel$addPortfolios$handleAccounts$2$2$14222, investmentsViewModel$addPortfolios$handleAccounts$2$2$15222, investmentsViewModel$addPortfolios$handleAccounts$2$2$16222);
                                                                                                    int i51222 = i50222;
                                                                                                    List<AccountEntity> list63222 = list562;
                                                                                                    i46 = i49222;
                                                                                                    it3 = it19;
                                                                                                    list9 = list5822;
                                                                                                    map5 = map2022;
                                                                                                    InvestmentsViewModel investmentsViewModel14222 = investmentsViewModel3;
                                                                                                }
                                                                                            } else {
                                                                                                accountEntity9 = accountEntity;
                                                                                                List<Function0<Unit>> list70 = list10;
                                                                                                if (portfolioDefinition11 != null) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                                boolean z2 = accountEntity9.getProduct().getInvestmentType() == PortfolioTypeEntity.LIFE_INSURANCE;
                                                                                                PortfolioApplicationUtils portfolioApplicationUtils4 = PortfolioApplicationUtils.INSTANCE;
                                                                                                AccountProductEntity product4 = accountEntity9.getProduct();
                                                                                                if (z2) {
                                                                                                    portfolioApplicationUtils = portfolioApplicationUtils4;
                                                                                                    uiModelCta = null;
                                                                                                } else {
                                                                                                    portfolioApplicationUtils = portfolioApplicationUtils4;
                                                                                                    uiModelCta = new UiModelCta(ButtonSimple.Style.PrimarySmall.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(WhenMappings.$EnumSwitchMapping$4[accountEntity9.getProduct().getInvestmentStrategy().ordinal()] == 1 ? MfSSmithersKey.INSTANCE.m13405getDashboardPortfolioCardStartInvestingCtaJxLJQgU() : MfSSmithersKey.INSTANCE.m14922getPortfolioActionsAddFundsJxLJQgU(), new MfSParam[0]), null, 4, null);
                                                                                                }
                                                                                                int i58 = WhenMappings.$EnumSwitchMapping$4[accountEntity9.getProduct().getInvestmentStrategy().ordinal()];
                                                                                                if (i58 == 1) {
                                                                                                    uiModelCta2 = uiModelCta;
                                                                                                    uiModelCta3 = new UiModelCta(ButtonSimple.Style.SecondarySmall.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13389getDashboardPortfolioCardDiscoverStocksLinkJxLJQgU(), new MfSParam[0]), null, 4, null);
                                                                                                } else if (i58 == 2 || i58 == 3) {
                                                                                                    uiModelCta2 = uiModelCta;
                                                                                                    uiModelCta3 = null;
                                                                                                } else {
                                                                                                    if (i58 != 4) {
                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                    }
                                                                                                    uiModelCta2 = uiModelCta;
                                                                                                    uiModelCta3 = new UiModelCta(ButtonSimple.Style.SecondarySmall.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13388getDashboardPortfolioCardDiscoverProductsLinkJxLJQgU(), new MfSParam[0]), null, 4, null);
                                                                                                }
                                                                                                portfolioErrorRow222 = portfolioApplicationUtils.getPortfolioErrorRow(portfolioPreview14, product4, uiModelCta2, uiModelCta3, new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda50
                                                                                                    @Override // kotlin.jvm.functions.Function0
                                                                                                    public final Object invoke() {
                                                                                                        Unit addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$58;
                                                                                                        addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$58 = InvestmentsViewModel.addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$58(InvestmentsViewModel.this);
                                                                                                        return addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$58;
                                                                                                    }
                                                                                                });
                                                                                                i51222 = i7;
                                                                                                investmentsViewModel14222 = investmentsViewModel3;
                                                                                                it3 = it162;
                                                                                                map5 = map18;
                                                                                                obj482 = obj4;
                                                                                                list52 = list70;
                                                                                                list63222 = list11;
                                                                                                i472 = i8;
                                                                                            }
                                                                                        }
                                                                                        list8.add(portfolioErrorRow222);
                                                                                        int i3922 = i472;
                                                                                        CoroutineScope coroutineScope822 = coroutineScope3;
                                                                                        coroutine_suspended = obj6;
                                                                                        Object obj3822 = obj482;
                                                                                        Object obj3922 = obj5;
                                                                                        list10 = list52;
                                                                                        int i4022 = i46;
                                                                                        Object obj4022 = obj2;
                                                                                        AccountEntity accountEntity722 = accountEntity9;
                                                                                        if (it3.hasNext()) {
                                                                                            list4 = list63222;
                                                                                            Object obj50 = obj3822;
                                                                                            list7 = list10;
                                                                                            userEntity2 = userEntity3;
                                                                                            map4 = map5;
                                                                                            investmentsViewModel$addPortfolios$handleAccounts$12 = investmentsViewModel$addPortfolios$handleAccounts$13;
                                                                                            it = it2;
                                                                                            coroutineScope2 = coroutineScope822;
                                                                                            investmentsViewModel2 = investmentsViewModel14222;
                                                                                            i2 = i4022;
                                                                                            map3 = map6;
                                                                                            list5 = list9;
                                                                                            list6 = list8;
                                                                                            obj = obj50;
                                                                                            List<AccountEntity> list272 = list4;
                                                                                            if (it.hasNext()) {
                                                                                                return Unit.INSTANCE;
                                                                                            }
                                                                                            Object next = it.next();
                                                                                            AccountEntity accountEntity11 = (AccountEntity) next;
                                                                                            CoroutineScope coroutineScope11 = coroutineScope2;
                                                                                            InvestmentsViewModel investmentsViewModel17 = investmentsViewModel2;
                                                                                            List sortedWith2 = CollectionsKt.sortedWith(accountEntity11.getPortfolioPreviews(), new Comparator() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$addPortfolios$handleAccounts$lambda$61$$inlined$sortedBy$1
                                                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                                                @Override // java.util.Comparator
                                                                                                public final int compare(T t, T t2) {
                                                                                                    return ComparisonsKt.compareValues(((AccountEntity.PortfolioPreview) t).getName(), ((AccountEntity.PortfolioPreview) t2).getName());
                                                                                                }
                                                                                            });
                                                                                            Iterator it28 = sortedWith2.iterator();
                                                                                            coroutineScope822 = coroutineScope11;
                                                                                            obj3922 = next;
                                                                                            accountEntity722 = accountEntity11;
                                                                                            it2 = it;
                                                                                            i4022 = i2;
                                                                                            obj3822 = obj;
                                                                                            investmentsViewModel$addPortfolios$handleAccounts$13 = investmentsViewModel$addPortfolios$handleAccounts$12;
                                                                                            list8 = list6;
                                                                                            list63222 = list272;
                                                                                            list9 = list5;
                                                                                            map5 = map4;
                                                                                            map6 = map3;
                                                                                            userEntity3 = userEntity2;
                                                                                            investmentsViewModel14222 = investmentsViewModel17;
                                                                                            obj4022 = sortedWith2;
                                                                                            list10 = list7;
                                                                                            i51222 = 0;
                                                                                            it3 = it28;
                                                                                            i3922 = 0;
                                                                                            if (it3.hasNext()) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    i46 = i4;
                                                                                    portfolioPreview14 = portfolioPreview;
                                                                                }
                                                                                number12 = null;
                                                                                Iterator it1622 = it4;
                                                                                if (portfolioDefinition instanceof PortfolioEntity) {
                                                                                }
                                                                                list8.add(portfolioErrorRow222);
                                                                                int i39222 = i472;
                                                                                CoroutineScope coroutineScope8222 = coroutineScope3;
                                                                                coroutine_suspended = obj6;
                                                                                Object obj38222 = obj482;
                                                                                Object obj39222 = obj5;
                                                                                list10 = list52;
                                                                                int i40222 = i46;
                                                                                Object obj40222 = obj2;
                                                                                AccountEntity accountEntity7222 = accountEntity9;
                                                                                if (it3.hasNext()) {
                                                                                }
                                                                            }
                                                                        }
                                                                        number10 = null;
                                                                        if (performanceType != null) {
                                                                        }
                                                                        if (i57 == 1) {
                                                                        }
                                                                        if (number11 == null) {
                                                                        }
                                                                        number12 = null;
                                                                        Iterator it16222 = it4;
                                                                        if (portfolioDefinition instanceof PortfolioEntity) {
                                                                        }
                                                                        list8.add(portfolioErrorRow222);
                                                                        int i392222 = i472;
                                                                        CoroutineScope coroutineScope82222 = coroutineScope3;
                                                                        coroutine_suspended = obj6;
                                                                        Object obj382222 = obj482;
                                                                        Object obj392222 = obj5;
                                                                        list10 = list52;
                                                                        int i402222 = i46;
                                                                        Object obj402222 = obj2;
                                                                        AccountEntity accountEntity72222 = accountEntity9;
                                                                        if (it3.hasNext()) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    number6 = number5;
                                                                }
                                                                number7 = null;
                                                                if (performanceType == null) {
                                                                }
                                                                number8 = number7;
                                                                if (i56 == 1) {
                                                                }
                                                                if (number9 != null) {
                                                                }
                                                                number10 = null;
                                                                if (performanceType != null) {
                                                                }
                                                                if (i57 == 1) {
                                                                }
                                                                if (number11 == null) {
                                                                }
                                                                number12 = null;
                                                                Iterator it162222 = it4;
                                                                if (portfolioDefinition instanceof PortfolioEntity) {
                                                                }
                                                                list8.add(portfolioErrorRow222);
                                                                int i3922222 = i472;
                                                                CoroutineScope coroutineScope822222 = coroutineScope3;
                                                                coroutine_suspended = obj6;
                                                                Object obj3822222 = obj482;
                                                                Object obj3922222 = obj5;
                                                                list10 = list52;
                                                                int i4022222 = i46;
                                                                Object obj4022222 = obj2;
                                                                AccountEntity accountEntity722222 = accountEntity9;
                                                                if (it3.hasNext()) {
                                                                }
                                                            }
                                                        } else {
                                                            number4 = number3;
                                                        }
                                                        number5 = null;
                                                        list17 = (List) either.getOrNull();
                                                        if (list17 == null) {
                                                        }
                                                        number7 = null;
                                                        if (performanceType == null) {
                                                        }
                                                        number8 = number7;
                                                        if (i56 == 1) {
                                                        }
                                                        if (number9 != null) {
                                                        }
                                                        number10 = null;
                                                        if (performanceType != null) {
                                                        }
                                                        if (i57 == 1) {
                                                        }
                                                        if (number11 == null) {
                                                        }
                                                        number12 = null;
                                                        Iterator it1622222 = it4;
                                                        if (portfolioDefinition instanceof PortfolioEntity) {
                                                        }
                                                        list8.add(portfolioErrorRow222);
                                                        int i39222222 = i472;
                                                        CoroutineScope coroutineScope8222222 = coroutineScope3;
                                                        coroutine_suspended = obj6;
                                                        Object obj38222222 = obj482;
                                                        Object obj39222222 = obj5;
                                                        list10 = list52;
                                                        int i40222222 = i46;
                                                        Object obj40222222 = obj2;
                                                        AccountEntity accountEntity7222222 = accountEntity9;
                                                        if (it3.hasNext()) {
                                                        }
                                                    }
                                                } else {
                                                    number2 = number;
                                                }
                                                number3 = null;
                                                list16 = (List) either.getOrNull();
                                                if (list16 != null) {
                                                }
                                                number5 = null;
                                                list17 = (List) either.getOrNull();
                                                if (list17 == null) {
                                                }
                                                number7 = null;
                                                if (performanceType == null) {
                                                }
                                                number8 = number7;
                                                if (i56 == 1) {
                                                }
                                                if (number9 != null) {
                                                }
                                                number10 = null;
                                                if (performanceType != null) {
                                                }
                                                if (i57 == 1) {
                                                }
                                                if (number11 == null) {
                                                }
                                                number12 = null;
                                                Iterator it16222222 = it4;
                                                if (portfolioDefinition instanceof PortfolioEntity) {
                                                }
                                                list8.add(portfolioErrorRow222);
                                                int i392222222 = i472;
                                                CoroutineScope coroutineScope82222222 = coroutineScope3;
                                                coroutine_suspended = obj6;
                                                Object obj382222222 = obj482;
                                                Object obj392222222 = obj5;
                                                list10 = list52;
                                                int i402222222 = i46;
                                                Object obj402222222 = obj2;
                                                AccountEntity accountEntity72222222 = accountEntity9;
                                                if (it3.hasNext()) {
                                                }
                                            }
                                        } else {
                                            i7 = i6;
                                            i8 = i5;
                                        }
                                        number = null;
                                        list15 = (List) either.getOrNull();
                                        if (list15 == null) {
                                        }
                                        number3 = null;
                                        list16 = (List) either.getOrNull();
                                        if (list16 != null) {
                                        }
                                        number5 = null;
                                        list17 = (List) either.getOrNull();
                                        if (list17 == null) {
                                        }
                                        number7 = null;
                                        if (performanceType == null) {
                                        }
                                        number8 = number7;
                                        if (i56 == 1) {
                                        }
                                        if (number9 != null) {
                                        }
                                        number10 = null;
                                        if (performanceType != null) {
                                        }
                                        if (i57 == 1) {
                                        }
                                        if (number11 == null) {
                                        }
                                        number12 = null;
                                        Iterator it162222222 = it4;
                                        if (portfolioDefinition instanceof PortfolioEntity) {
                                        }
                                        list8.add(portfolioErrorRow222);
                                        int i3922222222 = i472;
                                        CoroutineScope coroutineScope822222222 = coroutineScope3;
                                        coroutine_suspended = obj6;
                                        Object obj3822222222 = obj482;
                                        Object obj3922222222 = obj5;
                                        list10 = list52;
                                        int i4022222222 = i46;
                                        Object obj4022222222 = obj2;
                                        AccountEntity accountEntity722222222 = accountEntity9;
                                        if (it3.hasNext()) {
                                        }
                                    }
                                } else {
                                    Iterator it29 = it6;
                                    list11 = list23;
                                    productEntity = productEntity3;
                                    list13 = list9;
                                    map7 = map5;
                                    accountEntity = accountEntity2;
                                    list12 = list24;
                                    i6 = i14;
                                    i4 = i13;
                                    it4 = it29;
                                    portfolioPromotionInterestsEntity = null;
                                    portfolioPreview = portfolioPreview4;
                                    portfolioDefinition = portfolioDefinition3;
                                    i5 = i15;
                                    investmentsViewModel3 = investmentsViewModel5;
                                    i3 = i9;
                                    obj6 = obj15;
                                    either = either22;
                                    list14 = (List) either.getOrNull();
                                    if (list14 != null) {
                                    }
                                    number = null;
                                    list15 = (List) either.getOrNull();
                                    if (list15 == null) {
                                    }
                                    number3 = null;
                                    list16 = (List) either.getOrNull();
                                    if (list16 != null) {
                                    }
                                    number5 = null;
                                    list17 = (List) either.getOrNull();
                                    if (list17 == null) {
                                    }
                                    number7 = null;
                                    if (performanceType == null) {
                                    }
                                    number8 = number7;
                                    if (i56 == 1) {
                                    }
                                    if (number9 != null) {
                                    }
                                    number10 = null;
                                    if (performanceType != null) {
                                    }
                                    if (i57 == 1) {
                                    }
                                    if (number11 == null) {
                                    }
                                    number12 = null;
                                    Iterator it1622222222 = it4;
                                    if (portfolioDefinition instanceof PortfolioEntity) {
                                    }
                                    list8.add(portfolioErrorRow222);
                                    int i39222222222 = i472;
                                    CoroutineScope coroutineScope8222222222 = coroutineScope3;
                                    coroutine_suspended = obj6;
                                    Object obj38222222222 = obj482;
                                    Object obj39222222222 = obj5;
                                    list10 = list52;
                                    int i40222222222 = i46;
                                    Object obj40222222222 = obj2;
                                    AccountEntity accountEntity7222222222 = accountEntity9;
                                    if (it3.hasNext()) {
                                    }
                                }
                            }
                            return obj12;
                        }
                    }
                }
            }
        }
        investmentsViewModel$addPortfolios$handleAccounts$1 = new InvestmentsViewModel$addPortfolios$handleAccounts$1(continuation);
        Object obj242 = investmentsViewModel$addPortfolios$handleAccounts$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = investmentsViewModel$addPortfolios$handleAccounts$1.label;
        if (i != 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$51(InvestmentsViewModel investmentsViewModel, PortfolioDefinition portfolioDefinition) {
        PortfolioEntity portfolioEntity = (PortfolioEntity) portfolioDefinition;
        investmentsViewModel.fetchPortfolioAddFundsStatus(portfolioEntity.getId(), portfolioEntity.getPortfolioType());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$52(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$53(InvestmentsViewModel investmentsViewModel, PortfolioDefinition portfolioDefinition, AccountEntity accountEntity) {
        investmentsViewModel.getPortfolioAdditionalInfo(((PortfolioEntity) portfolioDefinition).getId(), accountEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$55(InvestmentsViewModel investmentsViewModel, PortfolioDefinition portfolioDefinition, AccountEntity accountEntity, View it) {
        AppRoute.RouteToDiscoverXOPortfolio routeToDiscoverXOPortfolio;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveEvent<AppRoute.RouteTo> mAppRouterNavigationLiveEvent = investmentsViewModel.getMAppRouterNavigationLiveEvent();
        XoPortfolioEntity xoPortfolioEntity = (XoPortfolioEntity) portfolioDefinition;
        if (xoPortfolioEntity.getMarketValue().doubleValue() <= 0.0d) {
            routeToDiscoverXOPortfolio = new AppRoute.RouteToAddMoneyCallback("?destination=" + xoPortfolioEntity.getId() + "&redirect=discoverStocks");
        } else {
            investmentsViewModel.trackers.trackEvent(new TrackableEvent.ShareInvestingSelectDiscoverInstruments());
            routeToDiscoverXOPortfolio = new AppRoute.RouteToDiscoverXOPortfolio(accountEntity.getProduct().getId(), xoPortfolioEntity.getId(), null, 4, null);
        }
        mAppRouterNavigationLiveEvent.postValue(routeToDiscoverXOPortfolio);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$56(InvestmentsViewModel investmentsViewModel, PortfolioDefinition portfolioDefinition, AccountEntity accountEntity) {
        investmentsViewModel.getPortfolioAdditionalInfo(((XoPortfolioEntity) portfolioDefinition).getId(), accountEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPortfolios$handleAccounts$lambda$61$lambda$60$lambda$58(InvestmentsViewModel investmentsViewModel) {
        investmentsViewModel.fetchDashboardCards();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object addPortfolios$addSection(List<AccountEntity> list, List<AbsDashboardViewHolderModel> list2, CoroutineScope coroutineScope, InvestmentsViewModel investmentsViewModel, List<Function0<Unit>> list3, Map<String, String> map, UserEntity userEntity, List<PaymentEntity> list4, Map<PortfolioProductType, PortfolioConstraintCreation[]> map2, boolean z, String str, Continuation<? super Unit> continuation) {
        List<AbsDashboardViewHolderModel> list5;
        if (!isNotAttached.hasPortfolios(list)) {
            return Unit.INSTANCE;
        }
        if (z) {
            list5 = list2;
            list5.add(new SubSectionTitleRow(MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0]), null, null, null, 14, null));
        } else {
            list5 = list2;
        }
        Object addPortfolios$handleAccounts = addPortfolios$handleAccounts(coroutineScope, investmentsViewModel, list3, map, userEntity, list4, map2, list5, list, continuation);
        return addPortfolios$handleAccounts == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? addPortfolios$handleAccounts : Unit.INSTANCE;
    }

    private final UiModelLinkSimpleCta getDeleteCta(final String applicationId, final String portfolioName) {
        return new UiModelLinkSimpleCta(LinkStyle.Small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14924getPortfolioActionsDeletePortfolioJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("delete-02"), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda52
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.getDeleteCta$lambda$66(applicationId, portfolioName, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDeleteCta$lambda$66(final String str, final String str2, final InvestmentsViewModel investmentsViewModel, View view) {
        final String str3 = str == null ? "" : str;
        final List emptyList = CollectionsKt.emptyList();
        PortfolioApplicationOptionsDialog portfolioApplicationOptionsDialog = new PortfolioApplicationOptionsDialog(str2, str3, emptyList) { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$getDeleteCta$1$1
            @Override // com.moneyfarm.dialogs.PortfolioApplicationOptionsDialog
            public void onDelete() {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(investmentsViewModel), null, null, new InvestmentsViewModel$getDeleteCta$1$1$onDelete$1(investmentsViewModel, str, null), 3, null);
            }
        };
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        portfolioApplicationOptionsDialog.delete(context);
    }

    private final List<Function0<Unit>> addPortfolioApplications(List<AbsDashboardViewHolderModel> viewHoldersList, UserEntity user, List<PortfolioApplicationEntity> applications) {
        ViewHolderState viewHolderState;
        List<PortfolioApplicationRow.Breadcrumb> emptyList;
        UiModelLinkSimpleCta deleteCta;
        ArrayList arrayList = new ArrayList();
        List<PortfolioApplicationEntity> sortedWith = CollectionsKt.sortedWith(applications, new Comparator() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$addPortfolioApplications$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((PortfolioApplicationEntity) t2).getCreatedAt(), ((PortfolioApplicationEntity) t).getCreatedAt());
            }
        });
        if (!sortedWith.isEmpty()) {
            viewHoldersList.add(new SectionTitleRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13323getDashboardApplicationsTitleJxLJQgU(), new MfSParam[0]), null, null, null, 14, null));
        }
        for (final PortfolioApplicationEntity portfolioApplicationEntity : sortedWith) {
            int i = WhenMappings.$EnumSwitchMapping$2[portfolioApplicationEntity.getProduct().getType().ordinal()];
            if (i == 2 || i == 3) {
                arrayList.add(new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit addPortfolioApplications$lambda$77$lambda$70;
                        addPortfolioApplications$lambda$77$lambda$70 = InvestmentsViewModel.addPortfolioApplications$lambda$77$lambda$70(PortfolioApplicationEntity.this, this);
                        return addPortfolioApplications$lambda$77$lambda$70;
                    }
                });
                viewHolderState = ViewHolderState.LOADING;
                emptyList = CollectionsKt.emptyList();
            } else if (i == 4) {
                arrayList.add(new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit addPortfolioApplications$lambda$77$lambda$72;
                        addPortfolioApplications$lambda$77$lambda$72 = InvestmentsViewModel.addPortfolioApplications$lambda$77$lambda$72(PortfolioApplicationEntity.this, this);
                        return addPortfolioApplications$lambda$77$lambda$72;
                    }
                });
                viewHolderState = ViewHolderState.LOADING;
                emptyList = CollectionsKt.emptyList();
            } else if (i == 5 || i == 6) {
                viewHolderState = ViewHolderState.READY;
                emptyList = PortfolioApplicationUtils.INSTANCE.getOnBoardingHardCodedBreadCrumbs(user, true, new InvestmentsViewModel$addPortfolioApplications$3$3(this), new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit addPortfolioApplications$lambda$77$lambda$73;
                        addPortfolioApplications$lambda$77$lambda$73 = InvestmentsViewModel.addPortfolioApplications$lambda$77$lambda$73(InvestmentsViewModel.this, portfolioApplicationEntity);
                        return addPortfolioApplications$lambda$77$lambda$73;
                    }
                });
            } else {
                viewHolderState = ViewHolderState.READY;
                emptyList = PortfolioApplicationUtils.INSTANCE.getOnBoardingHardCodedBreadCrumbs(user, true, new InvestmentsViewModel$addPortfolioApplications$3$5(this), new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit addPortfolioApplications$lambda$77$lambda$74;
                        addPortfolioApplications$lambda$77$lambda$74 = InvestmentsViewModel.addPortfolioApplications$lambda$77$lambda$74(InvestmentsViewModel.this, portfolioApplicationEntity);
                        return addPortfolioApplications$lambda$77$lambda$74;
                    }
                });
            }
            ViewHolderState viewHolderState2 = viewHolderState;
            PortfolioApplicationUtils portfolioApplicationUtils = PortfolioApplicationUtils.INSTANCE;
            InvestmentsAction.ApplicationPrimary applicationPrimary = new InvestmentsAction.ApplicationPrimary(portfolioApplicationEntity.getProduct().getType(), portfolioApplicationEntity.getApplicationId());
            int i2 = WhenMappings.$EnumSwitchMapping$2[portfolioApplicationEntity.getProduct().getType().ordinal()];
            Function1<? super View, Unit> function1 = null;
            InvestmentsAction.ApplicationSecondary applicationSecondary = (i2 == 2 || i2 == 3 || i2 == 7) ? new InvestmentsAction.ApplicationSecondary(portfolioApplicationEntity.getProduct().getType()) : null;
            switch (WhenMappings.$EnumSwitchMapping$2[portfolioApplicationEntity.getProduct().getType().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 7:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                    deleteCta = getDeleteCta(portfolioApplicationEntity.getApplicationId(), portfolioApplicationEntity.getPortfolioName());
                    break;
                case 4:
                case 8:
                    deleteCta = null;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (portfolioApplicationEntity.getProduct().getType() != ProductEntity.LifeInsuranceDiscretionary) {
                function1 = new Function1() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit addPortfolioApplications$lambda$77$lambda$75;
                        addPortfolioApplications$lambda$77$lambda$75 = InvestmentsViewModel.addPortfolioApplications$lambda$77$lambda$75(PortfolioApplicationEntity.this, (View) obj);
                        return addPortfolioApplications$lambda$77$lambda$75;
                    }
                };
            }
            viewHoldersList.add(portfolioApplicationUtils.getApplicationRow(portfolioApplicationEntity, emptyList, new Function1() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit addPortfolioApplications$lambda$77$lambda$76;
                    addPortfolioApplications$lambda$77$lambda$76 = InvestmentsViewModel.addPortfolioApplications$lambda$77$lambda$76(InvestmentsViewModel.this, portfolioApplicationEntity, ((Boolean) obj).booleanValue());
                    return addPortfolioApplications$lambda$77$lambda$76;
                }
            }, viewHolderState2, applicationPrimary, applicationSecondary, function1, deleteCta));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPortfolioApplications$lambda$77$lambda$70(PortfolioApplicationEntity portfolioApplicationEntity, InvestmentsViewModel investmentsViewModel) {
        String applicationId = portfolioApplicationEntity.getApplicationId();
        if (applicationId != null) {
            investmentsViewModel.fetchApplicationStatus(applicationId, portfolioApplicationEntity.getProduct().getType());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPortfolioApplications$lambda$77$lambda$72(PortfolioApplicationEntity portfolioApplicationEntity, InvestmentsViewModel investmentsViewModel) {
        String applicationId = portfolioApplicationEntity.getApplicationId();
        if (applicationId != null) {
            investmentsViewModel.fetchLifeInsuranceStatus(applicationId, portfolioApplicationEntity.getPortfolioName(), portfolioApplicationEntity.getProduct().getLifeInsuranceId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPortfolioApplications$lambda$77$lambda$73(InvestmentsViewModel investmentsViewModel, PortfolioApplicationEntity portfolioApplicationEntity) {
        investmentsViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToCreateSipp("?applicationId=" + portfolioApplicationEntity.getApplicationId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPortfolioApplications$lambda$77$lambda$74(InvestmentsViewModel investmentsViewModel, PortfolioApplicationEntity portfolioApplicationEntity) {
        investmentsViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToOnBoardingCallback("?applicationId=" + portfolioApplicationEntity.getApplicationId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPortfolioApplications$lambda$77$lambda$76(InvestmentsViewModel investmentsViewModel, PortfolioApplicationEntity portfolioApplicationEntity, boolean z) {
        String applicationId = portfolioApplicationEntity.getApplicationId();
        if (applicationId == null) {
            applicationId = "";
        }
        investmentsViewModel.updateApplicationRowExpandedState(applicationId, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPortfolioApplications$lambda$77$lambda$75(PortfolioApplicationEntity portfolioApplicationEntity, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PortfolioApplicationDetailActivity.Companion companion = PortfolioApplicationDetailActivity.INSTANCE;
        Context context = it.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String applicationId = portfolioApplicationEntity.getApplicationId();
        if (applicationId == null) {
            applicationId = "";
        }
        companion.launch(context, applicationId, null, portfolioApplicationEntity.getPortfolioName(), portfolioApplicationEntity.getProduct().getType());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchActivities(Continuation<? super List<? extends Entry>> continuation) {
        InvestmentsViewModel$fetchActivities$1 investmentsViewModel$fetchActivities$1;
        int i;
        Either either;
        if (continuation instanceof InvestmentsViewModel$fetchActivities$1) {
            investmentsViewModel$fetchActivities$1 = (InvestmentsViewModel$fetchActivities$1) continuation;
            if ((investmentsViewModel$fetchActivities$1.label & Integer.MIN_VALUE) != 0) {
                investmentsViewModel$fetchActivities$1.label -= Integer.MIN_VALUE;
                InvestmentsViewModel$fetchActivities$1 investmentsViewModel$fetchActivities$12 = investmentsViewModel$fetchActivities$1;
                Object obj = investmentsViewModel$fetchActivities$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = investmentsViewModel$fetchActivities$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    GetActivitiesUseCase getActivitiesUseCase = this.getActivitiesUseCase;
                    Set of = SetsKt.setOf((Object[]) new Activities.Entry.Metadata.Type[]{Activities.Entry.Metadata.Type.Deposit, Activities.Entry.Metadata.Type.Disinvestment, Activities.Entry.Metadata.Type.Investment, Activities.Entry.Metadata.Type.Withdrawal});
                    investmentsViewModel$fetchActivities$12.label = 1;
                    obj = GetActivitiesUseCase.invoke$default(getActivitiesUseCase, 0, 0, null, of, null, null, investmentsViewModel$fetchActivities$12, 55, null);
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
                if (!(either instanceof Either.Left)) {
                    return CollectionsKt.emptyList();
                }
                if (either instanceof Either.Right) {
                    return ((Either.Right) either).getValue();
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        investmentsViewModel$fetchActivities$1 = new InvestmentsViewModel$fetchActivities$1(this, continuation);
        InvestmentsViewModel$fetchActivities$1 investmentsViewModel$fetchActivities$122 = investmentsViewModel$fetchActivities$1;
        Object obj2 = investmentsViewModel$fetchActivities$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = investmentsViewModel$fetchActivities$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Left)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addActivities(List<AbsDashboardViewHolderModel> viewHoldersList, List<? extends Entry> activities) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : activities) {
            if (obj instanceof Entry.EntriesGroup) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        List subList = arrayList2.subList(0, Math.min(3, arrayList2.size()));
        List list = subList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Entry.EntriesGroup entriesGroup = (Entry.EntriesGroup) obj2;
            boolean z = true;
            boolean z2 = i == 0;
            if (i != CollectionsKt.getLastIndex(subList)) {
                z = false;
            }
            arrayList3.add(new ActivityRow(entriesGroup, z2, z));
            i = i2;
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList4.isEmpty()) {
            viewHoldersList.add(new SectionTitleRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13459getDashboardRecentTransactionsHeaderJxLJQgU(), new MfSParam[0]), null, null, null, 14, null));
            viewHoldersList.add(new EmptySectionRow(new EmptySectionRow.RoundedIcon(HugeIcons.INSTANCE.getIcon("arrow-data-transfer-horizontal"), com.moneyfarm.designSystem.R.color.InterfaceNeutralStrong, com.moneyfarm.designSystem.R.color.InterfaceNeutralLightest), MfSSmithersKey.INSTANCE.m13329getDashboardEmptyStateActivityCardTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13328getDashboardEmptyStateActivityCardDescriptionJxLJQgU(), null));
        } else {
            viewHoldersList.add(new SectionTitleRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13459getDashboardRecentTransactionsHeaderJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("information-circle"), new Function1() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    Unit addActivities$lambda$83;
                    addActivities$lambda$83 = InvestmentsViewModel.addActivities$lambda$83(InvestmentsViewModel.this, (View) obj3);
                    return addActivities$lambda$83;
                }
            }, 2, null));
            viewHoldersList.addAll(arrayList4);
            viewHoldersList.add(new SectionCtaRow(new UiModelLinkSimpleCta(LinkStyle.Normal, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13458getDashboardRecentTransactionsCtaJxLJQgU(), new MfSParam[0]), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InvestmentsViewModel.addActivities$lambda$84(InvestmentsViewModel.this, view);
                }
            }, 4, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addActivities$lambda$83(final InvestmentsViewModel investmentsViewModel, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        investmentsViewModel.showBottomSheet(new MfViewModel.BottomSheetUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13462getDashboardRecentTransactionsInfoTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13461getDashboardRecentTransactionsInfoTextJxLJQgU(), new MfSParam[0]), new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13460getDashboardRecentTransactionsInfoCtaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.addActivities$lambda$83$lambda$82(InvestmentsViewModel.this, view);
            }
        }, ButtonSimple.Style.Secondary.INSTANCE), null, 0, HugeIcons.INSTANCE.getIcon("book-open-01"), BottomSheetContent.Style.Info, null, 136, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addActivities$lambda$83$lambda$82(InvestmentsViewModel investmentsViewModel, View view) {
        investmentsViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToActivities(null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addActivities$lambda$84(InvestmentsViewModel investmentsViewModel, View view) {
        investmentsViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToActivities(null, 1, null));
    }

    public final ScrollableBanner.TaxCountdownBanner getISACountdownBanner(UserEntity user, final List<AccountEntity> accounts, String expireDate) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(expireDate, "expireDate");
        Date dateWithServerTimeStamp = MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(expireDate);
        if (dateWithServerTimeStamp == null || user.getPlatform() != PlatformEntity.GB || this.preferencesManager.isISABannerDismissed() || dateWithServerTimeStamp.getTime() <= Calendar.getInstance().getTimeInMillis() || !FeatureProviders.INSTANCE.isEnabled(new Feature.DashboardISABanner())) {
            return null;
        }
        return new ScrollableBanner.TaxCountdownBanner(MfTimeUtil.getCountDownValues$default(MfTimeUtil.INSTANCE, dateWithServerTimeStamp, null, 2, null).getDays(), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda34
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.this.tapOnISABanner(accounts);
            }
        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda35
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.this.onDismissISABanner();
            }
        });
    }

    public final void tapOnISABanner(List<AccountEntity> accounts) {
        AppRoute.RouteToAddMoneyTopUp routeToAddMoneyTopUp;
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        this.trackers.trackEvent(new TrackableEvent.DashboardTaxYearCountDownClicked());
        int countFor = isNotAttached.countFor(accounts, PortfolioTypeEntity.ISA);
        int countFor2 = isNotAttached.countFor(accounts, PortfolioTypeEntity.JISA);
        LiveEvent<AppRoute.RouteTo> mAppRouterNavigationLiveEvent = getMAppRouterNavigationLiveEvent();
        if (countFor == 0 && countFor2 == 0) {
            routeToAddMoneyTopUp = new AppRoute.RouteToDiscoverISA();
        } else if (countFor == 1 && countFor2 == 0) {
            routeToAddMoneyTopUp = new AppRoute.RouteToAddMoneyTopUp(tapOnISABanner$destination(accounts, PortfolioTypeEntity.ISA), null, null, null, null, null, 62, null);
        } else if (countFor == 0 && countFor2 == 1) {
            routeToAddMoneyTopUp = new AppRoute.RouteToAddMoneyTopUp(tapOnISABanner$destination(accounts, PortfolioTypeEntity.JISA), null, null, null, null, null, 62, null);
        } else {
            routeToAddMoneyTopUp = new AppRoute.RouteToAddMoneyTopUp(null, null, null, null, null, null, 63, null);
        }
        mAppRouterNavigationLiveEvent.postValue(routeToAddMoneyTopUp);
    }

    private static final String tapOnISABanner$destination(List<AccountEntity> list, PortfolioTypeEntity portfolioTypeEntity) {
        List<AccountEntity.PortfolioPreview> portfolioPreviews;
        AccountEntity.PortfolioPreview portfolioPreview;
        AccountEntity firstOrNull = isNotAttached.firstOrNull(list, portfolioTypeEntity, new Function1() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean tapOnISABanner$destination$lambda$88;
                tapOnISABanner$destination$lambda$88 = InvestmentsViewModel.tapOnISABanner$destination$lambda$88((AccountEntity) obj);
                return Boolean.valueOf(tapOnISABanner$destination$lambda$88);
            }
        });
        if (firstOrNull == null || (portfolioPreviews = firstOrNull.getPortfolioPreviews()) == null || (portfolioPreview = (AccountEntity.PortfolioPreview) CollectionsKt.first((List) portfolioPreviews)) == null) {
            return null;
        }
        return portfolioPreview.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean tapOnISABanner$destination$lambda$88(AccountEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return isNotAttached.hasPortfolios(it);
    }

    public final void onDismissISABanner() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        int indexOf;
        Trackers.INSTANCE.trackEvent(new TrackableEvent.DashboardTaxYearCountDownDismissed());
        this.preferencesManager.setISABannerDismissed();
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (list = (List) success2.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ScrollableBannerComponent) {
                        arrayList.add(obj);
                    }
                }
                ScrollableBannerComponent scrollableBannerComponent = (ScrollableBannerComponent) CollectionsKt.firstOrNull((List) arrayList);
                if (scrollableBannerComponent != null && (indexOf = list.indexOf(scrollableBannerComponent)) != -1) {
                    List<ScrollableBanner> scrollableBanners = scrollableBannerComponent.getScrollableBanners();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : scrollableBanners) {
                        if (!(((ScrollableBanner) obj2) instanceof ScrollableBanner.TaxCountdownBanner)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.remove(scrollableBannerComponent);
                    if (!arrayList3.isEmpty()) {
                        mutableList.add(indexOf, scrollableBannerComponent.copy(arrayList3));
                    }
                    success = new LiveDataResult.Success(mutableList);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    private final boolean showGSProductInterest(UserEntity user, List<AccountEntity> accounts) {
        if (user.getPlatform() != PlatformEntity.IT || this.preferencesManager.isAdviceAndExecutionBannerDismissed()) {
            return false;
        }
        List<AccountEntity> list = accounts;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (AccountEntity accountEntity : list) {
            if (accountEntity.getProduct().getInvestmentStrategy() == InvestmentStrategyEntity.AdviceAndExecution && accountEntity.getProduct().getInvestmentType() == PortfolioTypeEntity.GIA) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addScrollableComponentBanner(List<AbsDashboardViewHolderModel> viewHoldersList, boolean hasAvailableCash, final UserEntity user, List<PortfolioApplicationEntity> applications, List<AccountEntity> accounts, List<InvestmentOrdersEntity.InvestmentOrder> investmentOrders, List<InAppCuratedContent> curatedContents) {
        Object obj;
        final AppRoute.ModalRouteShareInvestingStories.Action shareInvestingStoriesAction;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = ScrollableBannersOrder.getEntries().iterator();
        while (it.hasNext()) {
            switch (WhenMappings.$EnumSwitchMapping$5[((ScrollableBannersOrder) it.next()).ordinal()]) {
                case 1:
                    if (showGSProductInterest(user, accounts) && FeatureProviders.INSTANCE.isEnabled(new Feature.XOProducts())) {
                        Iterator<T> it2 = applications.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj = it2.next();
                                if (((PortfolioApplicationEntity) obj).getProduct().getType() == ProductEntity.GiaAdviceAndExecution) {
                                }
                            } else {
                                obj = null;
                            }
                        }
                        final PortfolioApplicationEntity portfolioApplicationEntity = (PortfolioApplicationEntity) obj;
                        arrayList.add(new ScrollableBanner.AdviceAndExecutionBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda9
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.openAdviceAndExecutionStory(portfolioApplicationEntity);
                            }
                        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda18
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.dismissAdviceAndExecutionBanner();
                            }
                        }));
                        break;
                    }
                    break;
                case 2:
                    if (curatedContents == null) {
                        break;
                    } else {
                        Iterator<T> it3 = curatedContents.iterator();
                        while (it3.hasNext()) {
                            CuratedContentEntity mapFrom = this.curatedContentMapper.mapFrom((InAppCuratedContent) it3.next());
                            if (mapFrom != null) {
                                String title = mapFrom.getTitle();
                                if (title == null) {
                                    title = "";
                                }
                                arrayList.add(new ScrollableBanner.CuratedContentBanner(title, mapFrom, new Function1() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda19
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        Unit addScrollableComponentBanner$lambda$114$lambda$95$lambda$94$lambda$93;
                                        addScrollableComponentBanner$lambda$114$lambda$95$lambda$94$lambda$93 = InvestmentsViewModel.addScrollableComponentBanner$lambda$114$lambda$95$lambda$94$lambda$93(InvestmentsViewModel.this, (CuratedContentEntity) obj2);
                                        return addScrollableComponentBanner$lambda$114$lambda$95$lambda$94$lambda$93;
                                    }
                                }));
                            }
                        }
                        break;
                    }
                case 3:
                    if (FeatureProviders.INSTANCE.isEnabled(new Feature.EsgDashboardFeature()) && !this.preferencesManager.isESGBannerCardDismissed()) {
                        arrayList.add(new ScrollableBanner.ESGBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda20
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.openESGStory();
                            }
                        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda21
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.removeESGCard();
                            }
                        }));
                        break;
                    }
                    break;
                case 4:
                    ScrollableBanner.IsaCashBanner isaCashBanner = getIsaCashBanner(user);
                    if (isaCashBanner == null) {
                        break;
                    } else {
                        arrayList.add(isaCashBanner);
                        break;
                    }
                case 5:
                    if (FeatureProviders.INSTANCE.isEnabled(new Feature.JisaEnabled()) && user.getPlatform() == PlatformEntity.GB && !this.preferencesManager.isJisaBannerDismissed()) {
                        arrayList.add(new ScrollableBanner.JISAStoryBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda23
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.openJISAStory();
                            }
                        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda24
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.removeJISABanner();
                            }
                        }));
                        break;
                    }
                    break;
                case 6:
                    if (FeatureProviders.INSTANCE.isEnabled(new Feature.LiquidityPlusBanner()) && !this.preferencesManager.isLiquidityPlusBannerDismissed()) {
                        arrayList.add(new ScrollableBanner.LiquidityPlusBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda25
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.addScrollableComponentBanner$lambda$114$lambda$101(InvestmentsViewModel.this, user, view);
                            }
                        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda26
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.removeLiquidityPlusBanner();
                            }
                        }));
                        break;
                    }
                    break;
                case 7:
                    if (hasAvailableCash && !this.preferencesManager.isRecurringInvestmentCardDismissed()) {
                        List<AccountEntity> list = accounts;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it4 = list.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    AccountEntity accountEntity = (AccountEntity) it4.next();
                                    if (CollectionsKt.listOf((Object[]) new PortfolioTypeEntity[]{PortfolioTypeEntity.GIA, PortfolioTypeEntity.ISA}).contains(accountEntity.getProduct().getInvestmentType()) && isNotAttached.hasPortfolios(accountEntity)) {
                                        if (user.getFinancialInfo().getAvailableCash().doubleValue() > 500.0d && investmentOrders.isEmpty()) {
                                            arrayList.add(new ScrollableBanner.RecurringInvestmentBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda27
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    InvestmentsViewModel.this.openRecurringInvestmentStory();
                                                }
                                            }, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda10
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    InvestmentsViewModel.this.dismissRecurringInvestmentBanner();
                                                }
                                            }));
                                            break;
                                        }
                                    }
                                }
                            }
                        } else {
                            break;
                        }
                    }
                    break;
                case 8:
                    if (!this.preferencesManager.isShareInvestingBannerDismissed() && FeatureProviders.INSTANCE.isEnabled(new Feature.XOProducts()) && (shareInvestingStoriesAction = DashboardViewModelCommon.INSTANCE.getShareInvestingStoriesAction(user, accounts)) != null) {
                        arrayList.add(new ScrollableBanner.ShareInvestingBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda12
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.openShareInvestingStory(shareInvestingStoriesAction);
                            }
                        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda13
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.dismissShareInvestingBanner();
                            }
                        }));
                        break;
                    }
                    break;
                case 9:
                    ScrollableBanner.TaxCountdownBanner iSACountdownBanner = getISACountdownBanner(user, accounts, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17354getTaxYearEndDateJxLJQgU(), new MfSParam[0]));
                    if (iSACountdownBanner == null) {
                        break;
                    } else {
                        arrayList.add(iSACountdownBanner);
                        break;
                    }
                case 10:
                    if (FeatureProviders.INSTANCE.isEnabled(new Feature.ThematicInvesting()) && !this.preferencesManager.isThematicInvestingBannerDismissed()) {
                        arrayList.add(new ScrollableBanner.ThematicInvestingBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda14
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.openThematicInvestingStory();
                            }
                        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda15
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.removeThematicInvestmentBanner();
                            }
                        }));
                        break;
                    }
                    break;
                case 11:
                    if (user.getPlatform() == PlatformEntity.IT && !this.preferencesManager.isLifeInsuranceBannerDismissed()) {
                        arrayList.add(new ScrollableBanner.LifeInsuranceBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda16
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.openLifeInsuranceStory();
                            }
                        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda17
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InvestmentsViewModel.this.removeLifeInsuranceBanner();
                            }
                        }));
                        break;
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        viewHoldersList.add(new ScrollableBannerComponent(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addScrollableComponentBanner$lambda$114$lambda$95$lambda$94$lambda$93(InvestmentsViewModel investmentsViewModel, CuratedContentEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        investmentsViewModel.removeCuratedContentBanner();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addScrollableComponentBanner$lambda$114$lambda$101(InvestmentsViewModel investmentsViewModel, UserEntity userEntity, View view) {
        investmentsViewModel.openLiquidityPlusStory(userEntity.getPlatform());
    }

    /* renamed from: getDashboardStatus, reason: from getter */
    public final DashboardStatus getMDashboardStatus() {
        return this.mDashboardStatus;
    }

    public final void changePrivateModeStatus() {
        boolean privateModeEnabled = this.preferencesManager.getPrivateModeEnabled();
        this.preferencesManager.setPrivateModeEnabled(!privateModeEnabled);
        this.trackers.trackEvent(new TrackableEvent.DashboardPrivateModeSelected(!privateModeEnabled ? TrackableEvent.DashboardPrivateModeSelected.Mode.ON : TrackableEvent.DashboardPrivateModeSelected.Mode.OFF));
    }

    public final void openRecurringInvestmentStory() {
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteRecurringInvestmentStories(false, 1, null));
        this.trackers.trackEvent(new TrackableEvent.DashboardRecurringInvestmentCardSelected());
    }

    public final void dismissRecurringInvestmentBanner() {
        this.trackers.trackEvent(new TrackableEvent.DashboardRecurringInvestmentCardDismissed());
        removeRecurringInvestmentCard();
    }

    public final void removeRecurringInvestmentCard() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        int indexOf;
        this.preferencesManager.setRecurringInvestmentCardDismissed(true);
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (list = (List) success2.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ScrollableBannerComponent) {
                        arrayList.add(obj);
                    }
                }
                ScrollableBannerComponent scrollableBannerComponent = (ScrollableBannerComponent) CollectionsKt.firstOrNull((List) arrayList);
                if (scrollableBannerComponent != null && (indexOf = list.indexOf(scrollableBannerComponent)) != -1) {
                    List<ScrollableBanner> scrollableBanners = scrollableBannerComponent.getScrollableBanners();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : scrollableBanners) {
                        if (!(((ScrollableBanner) obj2) instanceof ScrollableBanner.RecurringInvestmentBanner)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.remove(scrollableBannerComponent);
                    if (!arrayList3.isEmpty()) {
                        mutableList.add(indexOf, scrollableBannerComponent.copy(arrayList3));
                    }
                    success = new LiveDataResult.Success(mutableList);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openAdviceAndExecutionStory(PortfolioApplicationEntity portfolioApplication) {
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteNewStories(false, StoriesContentType.AdviceAndExecution.m20893boximpl(StoriesContentType.AdviceAndExecution.m20894constructorimpl(portfolioApplication != null ? portfolioApplication.getApplicationId() : null)), 1, null));
        this.trackers.trackEvent(new TrackableEvent.DashboardAdviceAndExecutionBannerSelected());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissAdviceAndExecutionBanner() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        int indexOf;
        this.trackers.trackEvent(new TrackableEvent.DashboardAdviceAndExecutionBannerDismissed());
        this.preferencesManager.setAdviceAndExecutionBannerDismissed();
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (list = (List) success2.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ScrollableBannerComponent) {
                        arrayList.add(obj);
                    }
                }
                ScrollableBannerComponent scrollableBannerComponent = (ScrollableBannerComponent) CollectionsKt.firstOrNull((List) arrayList);
                if (scrollableBannerComponent != null && (indexOf = list.indexOf(scrollableBannerComponent)) != -1) {
                    List<ScrollableBanner> scrollableBanners = scrollableBannerComponent.getScrollableBanners();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : scrollableBanners) {
                        if (!(((ScrollableBanner) obj2) instanceof ScrollableBanner.AdviceAndExecutionBanner)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.remove(scrollableBannerComponent);
                    if (!arrayList3.isEmpty()) {
                        mutableList.add(indexOf, scrollableBannerComponent.copy(arrayList3));
                    }
                    success = new LiveDataResult.Success(mutableList);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openShareInvestingStory(AppRoute.ModalRouteShareInvestingStories.Action action) {
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteShareInvestingStories(false, action, 1, null));
        this.trackers.trackEvent(new TrackableEvent.DashboardShareInvestingBannerSelected());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissShareInvestingBanner() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        int indexOf;
        this.trackers.trackEvent(new TrackableEvent.DashboardShareInvestingBannerDismissed());
        this.preferencesManager.setShareInvestingBannerDismissed();
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (list = (List) success2.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ScrollableBannerComponent) {
                        arrayList.add(obj);
                    }
                }
                ScrollableBannerComponent scrollableBannerComponent = (ScrollableBannerComponent) CollectionsKt.firstOrNull((List) arrayList);
                if (scrollableBannerComponent != null && (indexOf = list.indexOf(scrollableBannerComponent)) != -1) {
                    List<ScrollableBanner> scrollableBanners = scrollableBannerComponent.getScrollableBanners();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : scrollableBanners) {
                        if (!(((ScrollableBanner) obj2) instanceof ScrollableBanner.ShareInvestingBanner)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.remove(scrollableBannerComponent);
                    if (!arrayList3.isEmpty()) {
                        mutableList.add(indexOf, scrollableBannerComponent.copy(arrayList3));
                    }
                    success = new LiveDataResult.Success(mutableList);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    public final ScrollableBanner.IsaCashBanner getIsaCashBanner(UserEntity user) {
        Intrinsics.checkNotNullParameter(user, "user");
        ScrollableBanner.IsaCashBanner isaCashBanner = new ScrollableBanner.IsaCashBanner(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.this.openIsaCashStory();
            }
        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.this.removeIsaCashBanner();
            }
        });
        if (user.getPlatform() != PlatformEntity.GB || this.preferencesManager.isIsaCashBannerDismissed()) {
            return null;
        }
        return isaCashBanner;
    }

    public final void openIsaCashStory() {
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteNewStories(false, StoriesContentType.IsaCash.INSTANCE, 1, null));
        this.trackers.trackEvent(new TrackableEvent.DashboardIsaCashBannerSelected());
    }

    public final void removeIsaCashBanner() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        int indexOf;
        this.trackers.trackEvent(new TrackableEvent.DashboardIsaCashBannerDismissed());
        this.preferencesManager.setIsaCashBannerDismissed();
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (list = (List) success2.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ScrollableBannerComponent) {
                        arrayList.add(obj);
                    }
                }
                ScrollableBannerComponent scrollableBannerComponent = (ScrollableBannerComponent) CollectionsKt.firstOrNull((List) arrayList);
                if (scrollableBannerComponent != null && (indexOf = list.indexOf(scrollableBannerComponent)) != -1) {
                    List<ScrollableBanner> scrollableBanners = scrollableBannerComponent.getScrollableBanners();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : scrollableBanners) {
                        if (!(((ScrollableBanner) obj2) instanceof ScrollableBanner.IsaCashBanner)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.remove(scrollableBannerComponent);
                    if (!arrayList3.isEmpty()) {
                        mutableList.add(indexOf, scrollableBannerComponent.copy(arrayList3));
                    }
                    success = new LiveDataResult.Success(mutableList);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    public final void openJISAStory() {
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteJisaStories(false, 1, null));
        this.trackers.trackEvent(new TrackableEvent.DashboardJisaBannerSelected());
    }

    public final void removeJISABanner() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        int indexOf;
        this.trackers.trackEvent(new TrackableEvent.DashboardJisaBannerDismissed());
        this.preferencesManager.setJisaBannerDismissed();
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (list = (List) success2.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ScrollableBannerComponent) {
                        arrayList.add(obj);
                    }
                }
                ScrollableBannerComponent scrollableBannerComponent = (ScrollableBannerComponent) CollectionsKt.firstOrNull((List) arrayList);
                if (scrollableBannerComponent != null && (indexOf = list.indexOf(scrollableBannerComponent)) != -1) {
                    List<ScrollableBanner> scrollableBanners = scrollableBannerComponent.getScrollableBanners();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : scrollableBanners) {
                        if (!(((ScrollableBanner) obj2) instanceof ScrollableBanner.JISAStoryBanner)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.remove(scrollableBannerComponent);
                    if (!arrayList3.isEmpty()) {
                        mutableList.add(indexOf, scrollableBannerComponent.copy(arrayList3));
                    }
                    success = new LiveDataResult.Success(mutableList);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    public final void openLiquidityPlusStory(PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.trackers.trackEvent(new TrackableEvent.DashboardLiquidityPlusBannerSelected());
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteLiquidityPlusStories(platform, null, false, 6, null));
    }

    public final void removeLiquidityPlusBanner() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        int indexOf;
        this.trackers.trackEvent(new TrackableEvent.DashboardLiquidityPlusBannerDismissed());
        this.preferencesManager.setLiquidityPlusBannerDismissed();
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (list = (List) success2.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ScrollableBannerComponent) {
                        arrayList.add(obj);
                    }
                }
                ScrollableBannerComponent scrollableBannerComponent = (ScrollableBannerComponent) CollectionsKt.firstOrNull((List) arrayList);
                if (scrollableBannerComponent != null && (indexOf = list.indexOf(scrollableBannerComponent)) != -1) {
                    List<ScrollableBanner> scrollableBanners = scrollableBannerComponent.getScrollableBanners();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : scrollableBanners) {
                        if (!(((ScrollableBanner) obj2) instanceof ScrollableBanner.LiquidityPlusBanner)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.remove(scrollableBannerComponent);
                    if (!arrayList3.isEmpty()) {
                        mutableList.add(indexOf, scrollableBannerComponent.copy(arrayList3));
                    }
                    success = new LiveDataResult.Success(mutableList);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    public final void openESGStory() {
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteEsgStories(false, 1, null));
        this.trackers.trackEvent(new TrackableEvent.DashboardEsgPropositionCardSelected());
    }

    public final void removeESGCard() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        int indexOf;
        this.trackers.trackEvent(new TrackableEvent.DashboardEsgPropositionCardDismissed());
        this.preferencesManager.setESGBannerCardDismissed();
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (list = (List) success2.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ScrollableBannerComponent) {
                        arrayList.add(obj);
                    }
                }
                ScrollableBannerComponent scrollableBannerComponent = (ScrollableBannerComponent) CollectionsKt.firstOrNull((List) arrayList);
                if (scrollableBannerComponent != null && (indexOf = list.indexOf(scrollableBannerComponent)) != -1) {
                    List<ScrollableBanner> scrollableBanners = scrollableBannerComponent.getScrollableBanners();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : scrollableBanners) {
                        if (!(((ScrollableBanner) obj2) instanceof ScrollableBanner.ESGBanner)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.remove(scrollableBannerComponent);
                    if (!arrayList3.isEmpty()) {
                        mutableList.add(indexOf, scrollableBannerComponent.copy(arrayList3));
                    }
                    success = new LiveDataResult.Success(mutableList);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    public final void openThematicInvestingStory() {
        AppRoute.RouteToThematicFlow routeToThematicFlow;
        PortfolioConstraintAmountRange portfolioConstraintAmountRange = this.thematicInvestmentThreshold;
        if (portfolioConstraintAmountRange != null) {
            routeToThematicFlow = new AppRoute.ModalRouteThematicStory(portfolioConstraintAmountRange, true, false, 4, null);
        } else {
            routeToThematicFlow = new AppRoute.RouteToThematicFlow(null, null, 3, null);
        }
        getMAppRouterNavigationLiveEvent().postValue(routeToThematicFlow);
        this.trackers.trackEvent(new TrackableEvent.DashboardThematicInvestingBannerSelected());
    }

    public final void removeThematicInvestmentBanner() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        int indexOf;
        this.trackers.trackEvent(new TrackableEvent.DashboardThematicInvestingBannerDismissed());
        this.preferencesManager.setThematicInvestingBannerDismissed();
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (list = (List) success2.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ScrollableBannerComponent) {
                        arrayList.add(obj);
                    }
                }
                ScrollableBannerComponent scrollableBannerComponent = (ScrollableBannerComponent) CollectionsKt.firstOrNull((List) arrayList);
                if (scrollableBannerComponent != null && (indexOf = list.indexOf(scrollableBannerComponent)) != -1) {
                    List<ScrollableBanner> scrollableBanners = scrollableBannerComponent.getScrollableBanners();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : scrollableBanners) {
                        if (!(((ScrollableBanner) obj2) instanceof ScrollableBanner.ThematicInvestingBanner)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.remove(scrollableBannerComponent);
                    if (!arrayList3.isEmpty()) {
                        mutableList.add(indexOf, scrollableBannerComponent.copy(arrayList3));
                    }
                    success = new LiveDataResult.Success(mutableList);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    public final void openLifeInsuranceStory() {
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteLifeInsuranceStories(false, true, 1, null));
        this.trackers.trackEvent(new TrackableEvent.DashboardInsuranceBannerSelected());
    }

    public final void removeLifeInsuranceBanner() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        int indexOf;
        this.trackers.trackEvent(new TrackableEvent.DashboardInsuranceBannerDismissed());
        this.preferencesManager.setLifeInsuranceBannerDismissed();
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (list = (List) success2.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ScrollableBannerComponent) {
                        arrayList.add(obj);
                    }
                }
                ScrollableBannerComponent scrollableBannerComponent = (ScrollableBannerComponent) CollectionsKt.firstOrNull((List) arrayList);
                if (scrollableBannerComponent != null && (indexOf = list.indexOf(scrollableBannerComponent)) != -1) {
                    List<ScrollableBanner> scrollableBanners = scrollableBannerComponent.getScrollableBanners();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : scrollableBanners) {
                        if (!(((ScrollableBanner) obj2) instanceof ScrollableBanner.LifeInsuranceBanner)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.remove(scrollableBannerComponent);
                    if (!arrayList3.isEmpty()) {
                        mutableList.add(indexOf, scrollableBannerComponent.copy(arrayList3));
                    }
                    success = new LiveDataResult.Success(mutableList);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    private final /* synthetic */ <T> void removeScrollableBannerItem() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            Unit unit = null;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (list = (List) success2.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (T t : list) {
                    if (t instanceof ScrollableBannerComponent) {
                        arrayList.add(t);
                    }
                }
                ScrollableBannerComponent scrollableBannerComponent = (ScrollableBannerComponent) CollectionsKt.firstOrNull((List) arrayList);
                if (scrollableBannerComponent != null) {
                    int indexOf = list.indexOf(scrollableBannerComponent);
                    if (indexOf == -1) {
                        unit = Unit.INSTANCE;
                    } else {
                        List<ScrollableBanner> scrollableBanners = scrollableBannerComponent.getScrollableBanners();
                        ArrayList arrayList2 = new ArrayList();
                        for (T t2 : scrollableBanners) {
                            Intrinsics.reifiedOperationMarker(3, ExifInterface.GPS_DIRECTION_TRUE);
                            if (!(((ScrollableBanner) t2) instanceof Object)) {
                                arrayList2.add(t2);
                            }
                        }
                        ArrayList arrayList3 = arrayList2;
                        List mutableList = CollectionsKt.toMutableList((Collection) list);
                        mutableList.remove(scrollableBannerComponent);
                        if (!arrayList3.isEmpty()) {
                            mutableList.add(indexOf, scrollableBannerComponent.copy(arrayList3));
                        }
                        success = new LiveDataResult.Success(mutableList);
                    }
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    public final void onRefresh(Function1<? super Boolean, Unit> onEnd) {
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InvestmentsViewModel$onRefresh$1(this, onEnd, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTopUp(String portfolioId) {
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToAddMoneyTopUp(portfolioId, null, null, null, null, null, 62, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onReviewRecommendation(String portfolioId) {
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToRecommendationReview(portfolioId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCancelDisinvestment(String portfolioId, PortfolioDisinvestmentRequestEntity disinvestmentRequest) {
        cancelDisinvestment(portfolioId, disinvestmentRequest);
    }

    public final boolean shouldShowPerformanceAlert(PortfolioDefinition portfolio, ProductEntity product, List<? extends AbsDashboardViewHolderModel> viewHoldersList) {
        Object obj;
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(viewHoldersList, "viewHoldersList");
        if (!performanceAlertDisabledProducts.contains(product) && !this.preferencesManager.isPerformanceFeatureAlertDismissed() && FeatureProviders.INSTANCE.isEnabled(new Feature.DashboardPerformanceAlert()) && shouldShowPerformanceAlert$checkPortfolio(this, portfolio)) {
            Iterator<T> it = viewHoldersList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                AbsDashboardViewHolderModel absDashboardViewHolderModel = (AbsDashboardViewHolderModel) obj;
                if ((absDashboardViewHolderModel instanceof PortfolioRow) && shouldShowPerformanceAlert$checkPortfolio(this, ((PortfolioRow) absDashboardViewHolderModel).getPortfolio())) {
                    break;
                }
            }
            AbsDashboardViewHolderModel absDashboardViewHolderModel2 = (AbsDashboardViewHolderModel) obj;
            if (absDashboardViewHolderModel2 == null || Intrinsics.areEqual(((PortfolioRow) absDashboardViewHolderModel2).getPortfolio().getId(), portfolio.getId())) {
                return true;
            }
        }
        return false;
    }

    private static final boolean shouldShowPerformanceAlert$checkPortfolio(InvestmentsViewModel investmentsViewModel, PortfolioDefinition portfolioDefinition) {
        Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(portfolioDefinition.getFirstInvestmentOn());
        Integer valueOf = parseServerDate != null ? Integer.valueOf(MfTimeUtil.INSTANCE.getMonthsBetween(parseServerDate, Calendar.getInstance().getTime())) : null;
        return (valueOf != null ? valueOf.intValue() : 0) > 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToPortfolioDetail(PortfolioDefinition portfolio, PaymentEntity.Status paymentStatus) {
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToPortfolioDetail(portfolio.getId(), portfolio.getName(), paymentStatus));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDismissPerformanceAlert(PortfolioDefinition portfolio, PaymentEntity.Status paymentStatus) {
        this.preferencesManager.setPerformanceFeatureAlertDismissed(true);
        this.trackers.trackEvent(new TrackableEvent.DashboardPerformanceAlertSelected());
        navigateToPortfolioDetail(portfolio, paymentStatus);
    }

    private final UiModelCta getDiscoverProductCta(String productId, String portfolioId, InvestmentStrategyEntity investmentStrategy) {
        String m13389getDashboardPortfolioCardDiscoverStocksLinkJxLJQgU;
        int i = WhenMappings.$EnumSwitchMapping$4[investmentStrategy.ordinal()];
        if (i == 1) {
            m13389getDashboardPortfolioCardDiscoverStocksLinkJxLJQgU = MfSSmithersKey.INSTANCE.m13389getDashboardPortfolioCardDiscoverStocksLinkJxLJQgU();
        } else {
            if (i == 2 || i == 3) {
                return null;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            m13389getDashboardPortfolioCardDiscoverStocksLinkJxLJQgU = MfSSmithersKey.INSTANCE.m13388getDashboardPortfolioCardDiscoverProductsLinkJxLJQgU();
        }
        return new UiModelCta(ButtonSimple.Style.SecondarySmall.INSTANCE, isNotAttached.m4toTextrcJrKQc(m13389getDashboardPortfolioCardDiscoverStocksLinkJxLJQgU, new MfSParam[0]), new InvestmentsAction.DiscoverXOPortfolio(productId, portfolioId));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchThematicInvestmentThreshold(Continuation<? super Unit> continuation) {
        InvestmentsViewModel$fetchThematicInvestmentThreshold$1 investmentsViewModel$fetchThematicInvestmentThreshold$1;
        int i;
        Either either;
        if (continuation instanceof InvestmentsViewModel$fetchThematicInvestmentThreshold$1) {
            investmentsViewModel$fetchThematicInvestmentThreshold$1 = (InvestmentsViewModel$fetchThematicInvestmentThreshold$1) continuation;
            if ((investmentsViewModel$fetchThematicInvestmentThreshold$1.label & Integer.MIN_VALUE) != 0) {
                investmentsViewModel$fetchThematicInvestmentThreshold$1.label -= Integer.MIN_VALUE;
                Object obj = investmentsViewModel$fetchThematicInvestmentThreshold$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = investmentsViewModel$fetchThematicInvestmentThreshold$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ThematicThresholdUseCase thematicThresholdUseCase = this.thematicThresholdUseCase;
                    investmentsViewModel$fetchThematicInvestmentThreshold$1.label = 1;
                    obj = thematicThresholdUseCase.invoke(investmentsViewModel$fetchThematicInvestmentThreshold$1);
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
                    this.thematicInvestmentThreshold = (PortfolioConstraintAmountRange) ((Either.Right) either).getValue();
                }
                return Unit.INSTANCE;
            }
        }
        investmentsViewModel$fetchThematicInvestmentThreshold$1 = new InvestmentsViewModel$fetchThematicInvestmentThreshold$1(this, continuation);
        Object obj2 = investmentsViewModel$fetchThematicInvestmentThreshold$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = investmentsViewModel$fetchThematicInvestmentThreshold$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return Unit.INSTANCE;
    }

    public final void checkMfaDeviceEnroll(Activity activity, ActivityResultLauncher<String> requestPermissionLauncher) {
        Intrinsics.checkNotNullParameter(requestPermissionLauncher, "requestPermissionLauncher");
        Application application = activity != null ? activity.getApplication() : null;
        MfApplication mfApplication = application instanceof MfApplication ? (MfApplication) application : null;
        if (mfApplication != null && mfApplication.getIsFirstDashboardLaunch() && this.preferencesManager.canAskForMfaDeviceEnroll()) {
            mfApplication.setFirstDashboardLaunch(false);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InvestmentsViewModel$checkMfaDeviceEnroll$1(this, activity, requestPermissionLauncher, null), 3, null);
        }
    }

    private static final void onMfaDeviceEnroll$enroll(Activity activity) {
        MFAActivity.Companion.launch$default(MFAActivity.INSTANCE, activity, MFAMode.RegisterDevicePushOnly, null, null, null, null, null, null, 252, null);
    }

    public final void onMfaDeviceEnroll(Activity activity, ActivityResultLauncher<String> requestPermissionLauncher) {
        Intrinsics.checkNotNullParameter(requestPermissionLauncher, "requestPermissionLauncher");
        if (activity == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (PermissionUtils.INSTANCE.canPostNotifications(activity)) {
                onMfaDeviceEnroll$enroll(activity);
                return;
            } else {
                PermissionUtils.INSTANCE.requestPermissionPostNotifications(activity, requestPermissionLauncher);
                return;
            }
        }
        onMfaDeviceEnroll$enroll(activity);
    }

    public final void onAction(UiModelCta.Action action) {
        AppRoute.RouteToWizardShareInvesting routeToWizardShareInvesting;
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof InvestmentsAction)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        InvestmentsAction investmentsAction = (InvestmentsAction) action;
        AppRoute.RouteTo routeTo = null;
        if (investmentsAction instanceof InvestmentsAction.ApplicationPrimary) {
            InvestmentsAction.ApplicationPrimary applicationPrimary = (InvestmentsAction.ApplicationPrimary) action;
            int i = WhenMappings.$EnumSwitchMapping$2[applicationPrimary.getProduct().ordinal()];
            if (i == 2 || i == 3) {
                routeToWizardShareInvesting = new AppRoute.RouteToWizardShareInvesting("?applicationId=" + applicationPrimary.getApplicationId());
            } else if (i == 4) {
                String applicationId = applicationPrimary.getApplicationId();
                if (applicationId != null) {
                    this.trackers.trackEvent(new TrackableEvent.InsuranceApplicationSelected());
                    routeTo = new AppRoute.RouteToLifeInsurancePortfolioApplication(applicationId);
                }
                routeToWizardShareInvesting = routeTo;
            } else if (i == 5 || i == 6) {
                if (applicationPrimary.getApplicationId() != null) {
                    routeTo = new AppRoute.RouteToCreateSipp("?applicationId=" + applicationPrimary.getApplicationId());
                }
                routeToWizardShareInvesting = routeTo;
            } else {
                routeToWizardShareInvesting = new AppRoute.RouteToOnBoardingCallback("?applicationId=" + applicationPrimary.getApplicationId());
            }
            if (routeToWizardShareInvesting != null) {
                getMAppRouterNavigationLiveEvent().postValue(routeToWizardShareInvesting);
                return;
            }
            return;
        }
        if (investmentsAction instanceof InvestmentsAction.ApplicationSecondary) {
            int i2 = WhenMappings.$EnumSwitchMapping$2[((InvestmentsAction.ApplicationSecondary) action).getProduct().ordinal()];
            if (i2 == 2) {
                routeTo = new AppRoute.RouteToDiscoverXOProduct(XOProductEntity.Gia, null, null, 6, null);
            } else if (i2 == 3) {
                routeTo = new AppRoute.RouteToDiscoverXOProduct(XOProductEntity.Isa, null, null, 6, null);
            } else if (i2 == 7) {
                routeTo = new AppRoute.RouteToDiscoverGSProduct(null, 1, null);
            }
            if (routeTo != null) {
                getMAppRouterNavigationLiveEvent().postValue(routeTo);
                return;
            }
            return;
        }
        if (investmentsAction instanceof InvestmentsAction.DiscoverXOPortfolio) {
            this.trackers.trackEvent(new TrackableEvent.ShareInvestingSelectDiscoverInstruments());
            InvestmentsAction.DiscoverXOPortfolio discoverXOPortfolio = (InvestmentsAction.DiscoverXOPortfolio) action;
            getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToDiscoverXOPortfolio(discoverXOPortfolio.getProductId(), discoverXOPortfolio.getPortfolioId(), null, 4, null));
        } else {
            if (!(investmentsAction instanceof InvestmentsAction.NavigateToExplore)) {
                throw new NoWhenBranchMatchedException();
            }
            getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToExplore(false, 1, null));
        }
    }

    public final void onDashboardVariant(AppRoute.RouteToDashboard.VariantType variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        if (WhenMappings.$EnumSwitchMapping$6[variant.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        showBottomSheet(new MfViewModel.BottomSheetUI(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13367getDashboardInviteSheetTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13366getDashboardInviteSheetMarkdownJxLJQgU(), new MfSParam[0]), new MfViewModel.BottomSheetCtaUI(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13365getDashboardInviteSheetCtaPositiveJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.onDashboardVariant$lambda$135(InvestmentsViewModel.this, view);
            }
        }, null, 4, null), new MfViewModel.BottomSheetCtaUI(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13364getDashboardInviteSheetCtaNegativeJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$$ExternalSyntheticLambda29
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvestmentsViewModel.onDashboardVariant$lambda$136(view);
            }
        }, ButtonSimple.Style.Secondary.INSTANCE), 0, HugeIcons.INSTANCE.getIcon("gift"), null, null, 192, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDashboardVariant$lambda$135(InvestmentsViewModel investmentsViewModel, View view) {
        investmentsViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToInvite());
    }

    /* compiled from: InvestmentsViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "ApplicationPrimary", "ApplicationSecondary", "DiscoverXOPortfolio", "NavigateToExplore", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction$ApplicationPrimary;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction$ApplicationSecondary;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction$DiscoverXOPortfolio;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction$NavigateToExplore;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface InvestmentsAction extends UiModelCta.Action {

        /* compiled from: InvestmentsViewModel.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction$ApplicationPrimary;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction;", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "applicationId", "", "<init>", "(Lcom/moneyfarm/domain/entities/product/ProductEntity;Ljava/lang/String;)V", "getProduct", "()Lcom/moneyfarm/domain/entities/product/ProductEntity;", "getApplicationId", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ApplicationPrimary implements InvestmentsAction {
            public static final int $stable = 0;
            public static final Parcelable.Creator<ApplicationPrimary> CREATOR = new Creator();
            private final String applicationId;
            private final ProductEntity product;

            /* compiled from: InvestmentsViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<ApplicationPrimary> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ApplicationPrimary createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new ApplicationPrimary(ProductEntity.valueOf(parcel.readString()), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ApplicationPrimary[] newArray(int i) {
                    return new ApplicationPrimary[i];
                }
            }

            public static /* synthetic */ ApplicationPrimary copy$default(ApplicationPrimary applicationPrimary, ProductEntity productEntity, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    productEntity = applicationPrimary.product;
                }
                if ((i & 2) != 0) {
                    str = applicationPrimary.applicationId;
                }
                return applicationPrimary.copy(productEntity, str);
            }

            /* renamed from: component1, reason: from getter */
            public final ProductEntity getProduct() {
                return this.product;
            }

            /* renamed from: component2, reason: from getter */
            public final String getApplicationId() {
                return this.applicationId;
            }

            public final ApplicationPrimary copy(ProductEntity product, String applicationId) {
                Intrinsics.checkNotNullParameter(product, "product");
                return new ApplicationPrimary(product, applicationId);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ApplicationPrimary)) {
                    return false;
                }
                ApplicationPrimary applicationPrimary = (ApplicationPrimary) other;
                return this.product == applicationPrimary.product && Intrinsics.areEqual(this.applicationId, applicationPrimary.applicationId);
            }

            public int hashCode() {
                int hashCode = this.product.hashCode() * 31;
                String str = this.applicationId;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "ApplicationPrimary(product=" + this.product + ", applicationId=" + this.applicationId + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.product.name());
                dest.writeString(this.applicationId);
            }

            public ApplicationPrimary(ProductEntity product, String str) {
                Intrinsics.checkNotNullParameter(product, "product");
                this.product = product;
                this.applicationId = str;
            }

            public final String getApplicationId() {
                return this.applicationId;
            }

            public final ProductEntity getProduct() {
                return this.product;
            }
        }

        /* compiled from: InvestmentsViewModel.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction$ApplicationSecondary;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction;", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/product/ProductEntity;)V", "getProduct", "()Lcom/moneyfarm/domain/entities/product/ProductEntity;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ApplicationSecondary implements InvestmentsAction {
            public static final int $stable = 0;
            public static final Parcelable.Creator<ApplicationSecondary> CREATOR = new Creator();
            private final ProductEntity product;

            /* compiled from: InvestmentsViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<ApplicationSecondary> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ApplicationSecondary createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new ApplicationSecondary(ProductEntity.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ApplicationSecondary[] newArray(int i) {
                    return new ApplicationSecondary[i];
                }
            }

            public static /* synthetic */ ApplicationSecondary copy$default(ApplicationSecondary applicationSecondary, ProductEntity productEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    productEntity = applicationSecondary.product;
                }
                return applicationSecondary.copy(productEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final ProductEntity getProduct() {
                return this.product;
            }

            public final ApplicationSecondary copy(ProductEntity product) {
                Intrinsics.checkNotNullParameter(product, "product");
                return new ApplicationSecondary(product);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ApplicationSecondary) && this.product == ((ApplicationSecondary) other).product;
            }

            public int hashCode() {
                return this.product.hashCode();
            }

            public String toString() {
                return "ApplicationSecondary(product=" + this.product + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.product.name());
            }

            public ApplicationSecondary(ProductEntity product) {
                Intrinsics.checkNotNullParameter(product, "product");
                this.product = product;
            }

            public final ProductEntity getProduct() {
                return this.product;
            }
        }

        /* compiled from: InvestmentsViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction$DiscoverXOPortfolio;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction;", "productId", "", "portfolioId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getPortfolioId", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class DiscoverXOPortfolio implements InvestmentsAction {
            public static final int $stable = 0;
            public static final Parcelable.Creator<DiscoverXOPortfolio> CREATOR = new Creator();
            private final String portfolioId;
            private final String productId;

            /* compiled from: InvestmentsViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<DiscoverXOPortfolio> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final DiscoverXOPortfolio createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new DiscoverXOPortfolio(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final DiscoverXOPortfolio[] newArray(int i) {
                    return new DiscoverXOPortfolio[i];
                }
            }

            public static /* synthetic */ DiscoverXOPortfolio copy$default(DiscoverXOPortfolio discoverXOPortfolio, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = discoverXOPortfolio.productId;
                }
                if ((i & 2) != 0) {
                    str2 = discoverXOPortfolio.portfolioId;
                }
                return discoverXOPortfolio.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            /* renamed from: component2, reason: from getter */
            public final String getPortfolioId() {
                return this.portfolioId;
            }

            public final DiscoverXOPortfolio copy(String productId, String portfolioId) {
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                return new DiscoverXOPortfolio(productId, portfolioId);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DiscoverXOPortfolio)) {
                    return false;
                }
                DiscoverXOPortfolio discoverXOPortfolio = (DiscoverXOPortfolio) other;
                return Intrinsics.areEqual(this.productId, discoverXOPortfolio.productId) && Intrinsics.areEqual(this.portfolioId, discoverXOPortfolio.portfolioId);
            }

            public int hashCode() {
                return (this.productId.hashCode() * 31) + this.portfolioId.hashCode();
            }

            public String toString() {
                return "DiscoverXOPortfolio(productId=" + this.productId + ", portfolioId=" + this.portfolioId + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.productId);
                dest.writeString(this.portfolioId);
            }

            public DiscoverXOPortfolio(String productId, String portfolioId) {
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                this.productId = productId;
                this.portfolioId = portfolioId;
            }

            public final String getPortfolioId() {
                return this.portfolioId;
            }

            public final String getProductId() {
                return this.productId;
            }
        }

        /* compiled from: InvestmentsViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction$NavigateToExplore;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel$InvestmentsAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NavigateToExplore implements InvestmentsAction {
            public static final int $stable = 0;
            public static final NavigateToExplore INSTANCE = new NavigateToExplore();
            public static final Parcelable.Creator<NavigateToExplore> CREATOR = new Creator();

            /* compiled from: InvestmentsViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<NavigateToExplore> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToExplore createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return NavigateToExplore.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToExplore[] newArray(int i) {
                    return new NavigateToExplore[i];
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
                if (!(other instanceof NavigateToExplore)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1126313160;
            }

            public String toString() {
                return "NavigateToExplore";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private NavigateToExplore() {
            }
        }
    }

    public final void removeCuratedContentBanner() {
        LiveDataResult<List<AbsDashboardViewHolderModel>> value;
        LiveDataResult.Success success;
        List list;
        int indexOf;
        MutableStateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> mutableStateFlow = this.mDashboardCardsFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (list = (List) success2.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ScrollableBannerComponent) {
                        arrayList.add(obj);
                    }
                }
                ScrollableBannerComponent scrollableBannerComponent = (ScrollableBannerComponent) CollectionsKt.firstOrNull((List) arrayList);
                if (scrollableBannerComponent != null && (indexOf = list.indexOf(scrollableBannerComponent)) != -1) {
                    List<ScrollableBanner> scrollableBanners = scrollableBannerComponent.getScrollableBanners();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : scrollableBanners) {
                        if (!(((ScrollableBanner) obj2) instanceof ScrollableBanner.CuratedContentBanner)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    mutableList.remove(scrollableBannerComponent);
                    if (!arrayList3.isEmpty()) {
                        mutableList.add(indexOf, scrollableBannerComponent.copy(arrayList3));
                    }
                    success = new LiveDataResult.Success(mutableList);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }
}
