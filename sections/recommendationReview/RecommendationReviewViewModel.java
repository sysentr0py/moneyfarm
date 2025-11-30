package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.portfolio.PortfolioSuitabilityReportPdfUseCase;
import com.moneyfarm.core.interactors.thematics.ThematicThresholdUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.portfolio.PortfolioSuitabilityTypeEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.entities.recommendations.RecommendationReviewPortfolioModelEntity;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.portfolioUnlock.UnlockPortfolioCtaAction;
import com.moneyfarm.sections.recommendationReview.interactors.GetPortfolioModelUseCase;
import com.moneyfarm.sections.recommendationReview.interactors.GetRecommendationReviewStateUseCase;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportPdfState;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState;
import com.moneyfarm.sections.recommendationReview.models.ThemeModel;
import com.moneyfarm.sections.thematics.flow.mappers.UIThemeMapper;
import com.moneyfarm.sections.thematics.models.ClickedTheme;
import com.moneyfarm.sections.thematics.models.Theme;
import com.moneyfarm.ui.ThemeSelector;
import com.rudderstack.android.sdk.core.ReportManager;
import com.salesforce.marketingcloud.push.g;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.CombineKt;

/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\u0080\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 À\u00012\u00020\u00012\u00020\u0002:\u0004¿\u0001À\u0001BU\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\\\u001a\u0002062\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020`H\u0016J8\u0010c\u001a\u0002Hd\"\u0004\b\u0000\u0010d2\"\u0010e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020H\u0012\n\u0012\b\u0012\u0004\u0012\u0002Hd0g\u0012\u0006\u0012\u0004\u0018\u00010h0fH\u0082@¢\u0006\u0002\u0010iJ\u0016\u0010j\u001a\u0002062\u0006\u0010k\u001a\u00020lH\u0082@¢\u0006\u0002\u0010mJ\u000e\u0010n\u001a\u000206H\u0082@¢\u0006\u0002\u0010oJ\u000e\u0010p\u001a\u000206H\u0082@¢\u0006\u0002\u0010oJ\u0010\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020HH\u0007J\u000e\u0010t\u001a\u000206H\u0082@¢\u0006\u0002\u0010oJ\u000e\u0010u\u001a\u000206H\u0082@¢\u0006\u0002\u0010oJ\u001a\u0010v\u001a\u0002062\n\b\u0002\u0010w\u001a\u0004\u0018\u00010xH\u0082@¢\u0006\u0002\u0010yJ\u000e\u0010z\u001a\u000206H\u0082@¢\u0006\u0002\u0010oJ\u0012\u0010{\u001a\u00020`2\b\u0010s\u001a\u0004\u0018\u00010HH\u0002J\u0012\u0010|\u001a\u00020`2\b\u0010s\u001a\u0004\u0018\u00010HH\u0007J\u0012\u0010}\u001a\u00020`2\b\u0010s\u001a\u0004\u0018\u00010HH\u0007J\u0010\u0010~\u001a\u0002062\u0006\u0010\u007f\u001a\u00020^H\u0002J$\u0010\u0080\u0001\u001a\u0002062\u0013\u0010\u007f\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020^0\u0081\u0001\"\u00020^H\u0002¢\u0006\u0003\u0010\u0082\u0001J \u0010\u0083\u0001\u001a\u0002062\r\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020^002\b\b\u0002\u0010n\u001a\u00020`J.\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020^2\u0007\u0010\u0088\u0001\u001a\u00020`2\u0010\b\u0002\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u0002060\u008a\u0001H\u0002J\u001a\u0010\u008b\u0001\u001a\u0002062\u0006\u0010\u007f\u001a\u00020^2\u0007\u0010\u0088\u0001\u001a\u00020`H\u0002J\u0013\u0010\u008c\u0001\u001a\u0002062\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0016J\u0013\u0010\u008f\u0001\u001a\u0002062\b\u0010\u0090\u0001\u001a\u00030\u0091\u0001H\u0016J\t\u0010\u0092\u0001\u001a\u000206H\u0016J\"\u0010\u0093\u0001\u001a\u0002062\u0006\u0010s\u001a\u00020H2\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0082@¢\u0006\u0003\u0010\u0096\u0001J\u0013\u0010\u0097\u0001\u001a\u0002062\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0016J\u000f\u0010\u0098\u0001\u001a\u000206H\u0082@¢\u0006\u0002\u0010oJ\u0012\u0010\u0099\u0001\u001a\u00030\u0095\u00012\u0006\u0010s\u001a\u00020HH\u0002J\u0012\u0010\u009a\u0001\u001a\u0002062\u0007\u0010\u009b\u0001\u001a\u00020`H\u0002J\u0007\u0010\u009c\u0001\u001a\u00020`J\u000f\u0010\u009d\u0001\u001a\u000206H\u0082@¢\u0006\u0002\u0010oJ\u0017\u0010\u009e\u0001\u001a\u0002062\u0006\u0010w\u001a\u00020xH\u0082@¢\u0006\u0002\u0010yJ\u000f\u0010\u009f\u0001\u001a\u000206H\u0082@¢\u0006\u0002\u0010oJ\u000f\u0010 \u0001\u001a\u000206H\u0082@¢\u0006\u0002\u0010oJ\"\u0010¡\u0001\u001a\u0002062\u0006\u0010s\u001a\u00020H2\b\u0010¢\u0001\u001a\u00030£\u0001H\u0087@¢\u0006\u0003\u0010¤\u0001J\u0012\u0010¥\u0001\u001a\u0002062\u0007\u0010¦\u0001\u001a\u00020`H\u0016J\t\u0010§\u0001\u001a\u000206H\u0016J\t\u0010¨\u0001\u001a\u000206H\u0016J6\u0010©\u0001\u001a\u00020'2\u0010\b\u0002\u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030«\u0001002\n\b\u0002\u0010¬\u0001\u001a\u00030\u0095\u00012\u0006\u0010w\u001a\u00020xH\u0087@¢\u0006\u0003\u0010\u00ad\u0001J\u0012\u0010®\u0001\u001a\u00030\u008e\u00012\u0006\u0010s\u001a\u00020HH\u0007J\u000f\u0010¯\u0001\u001a\u0002062\u0006\u0010]\u001a\u00020^J\u0007\u0010°\u0001\u001a\u000206J\u0010\u0010±\u0001\u001a\u0002062\u0007\u0010²\u0001\u001a\u00020^J\u0007\u0010³\u0001\u001a\u000206J\u000e\u0010´\u0001\u001a\u00020^*\u00030£\u0001H\u0002J\u000e\u0010´\u0001\u001a\u00020^*\u00030\u0091\u0001H\u0002J\u000e\u0010´\u0001\u001a\u00020^*\u00030\u008e\u0001H\u0002J\u0013\u0010µ\u0001\u001a\u00020^2\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0002J\u001d\u0010µ\u0001\u001a\u00020^2\b\u0010\u0094\u0001\u001a\u00030\u0095\u00012\b\u0010¶\u0001\u001a\u00030\u0095\u0001H\u0002J\u0012\u0010·\u0001\u001a\u00020^2\u0007\u0010\u0087\u0001\u001a\u00020^H\u0002J\u0011\u0010¸\u0001\u001a\n\u0012\u0004\u0012\u00020^\u0018\u00010\u0019H\u0002J\u001d\u0010¹\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030»\u0001\u0012\u0004\u0012\u00020^0º\u000100H\u0002J\u0019\u0010¼\u0001\u001a\u00030«\u0001*\u00030½\u00012\b\u0010¾\u0001\u001a\u00030£\u0001H\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000201000/¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u001a\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000206050\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000206050/¢\u0006\b\n\u0000\u001a\u0004\b8\u00103R\u001a\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000206050:X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000206050<8F¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0016\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0/8F¢\u0006\u0006\u001a\u0004\bB\u00103R\u0016\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0/8F¢\u0006\u0006\u001a\u0004\bF\u00103R&\u0010G\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00020Q0PX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010R\u001a\u0012\u0012\u0004\u0012\u00020T0Sj\b\u0012\u0004\u0012\u00020T`UX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010V\u001a\b\u0012\u0004\u0012\u00020W0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020W0<8F¢\u0006\u0006\u001a\u0004\bY\u0010>R\u0010\u0010Z\u001a\u0004\u0018\u00010[X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010a\u001a\u00020`8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b¨\u0006Á\u0001²\u0006\u0012\u0010Â\u0001\u001a\t\u0012\u0005\u0012\u00030½\u000100X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/RecommendationReviewViewModel;", "Lcom/moneyfarm/MfViewModel;", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationDelegate;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute;", "getPortfolioRecommendationUseCase", "Lcom/moneyfarm/sections/recommendationReview/interactors/GetRecommendationReviewStateUseCase;", "getPortfolioLevelUseCase", "Lcom/moneyfarm/sections/recommendationReview/interactors/GetPortfolioModelUseCase;", "portfolioSuitabilityReportPdfUseCase", "Lcom/moneyfarm/core/interactors/portfolio/PortfolioSuitabilityReportPdfUseCase;", "thematicThresholdUseCase", "Lcom/moneyfarm/core/interactors/thematics/ThematicThresholdUseCase;", "recommendationRepository", "Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/sections/recommendationReview/interactors/GetRecommendationReviewStateUseCase;Lcom/moneyfarm/sections/recommendationReview/interactors/GetPortfolioModelUseCase;Lcom/moneyfarm/core/interactors/portfolio/PortfolioSuitabilityReportPdfUseCase;Lcom/moneyfarm/core/interactors/thematics/ThematicThresholdUseCase;Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "suitableStates", "", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState$PortfolioSuitabilityType;", "suggestedRiskLevels", "Lcom/moneyfarm/sections/recommendationReview/RecommendationReviewViewModel$StubPortfolioModel$Appearance;", "uiStateCurrentPortfolioSettingsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings;", "uiStateTimeHorizonFlow", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$TimeHorizon;", "uiStateInvestmentStyleFlow", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$InvestmentStyle;", "uiStateInvestmentAllocationFlow", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$InvestmentAllocation;", "uiStateRiskLevelFlow", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel;", "uiStateThemesFlow", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$Themes;", "uiStateUnsuitableRecommendationsFlow", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$UnsuitableRecommendations;", "uiStateCtaFlow", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CallToAction;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiStateLoadingFlow", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "uiStateLoadingFlow", "getUiStateLoadingFlow", "mReviewSubmitLiveData", "Landroidx/lifecycle/MutableLiveData;", "reviewSubmitLiveData", "Landroidx/lifecycle/LiveData;", "getReviewSubmitLiveData", "()Landroidx/lifecycle/LiveData;", "mSuitabilityReportFlow", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState;", "suitabilityReportFlow", "getSuitabilityReportFlow", "mSuitabilityReportPdfFlow", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportPdfState;", "suitabilityReportPdfFlow", "getSuitabilityReportPdfFlow", "mRecommendationsReviewState", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;", "getMRecommendationsReviewState$annotations", "()V", "getMRecommendationsReviewState", "()Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;", "setMRecommendationsReviewState", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;)V", "themeCarouselItems", "", "Lcom/moneyfarm/sections/recommendationReview/models/ThemeModel;", "availableThemes", "Ljava/util/ArrayList;", "Lcom/moneyfarm/sections/thematics/models/Theme;", "Lkotlin/collections/ArrayList;", "mClickedThemeLiveData", "Lcom/moneyfarm/sections/thematics/models/ClickedTheme;", "clickedThemeLiveData", "getClickedThemeLiveData", "thematicInvestmentThreshold", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "getPortfolioReviewRecommendations", "portfolioId", "", "forced", "", "isInvestmentAllocationEnabled", "()Z", "onRecommendationReviewState", "R", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateInvestmentAllocation", "productEntity", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "(Lcom/moneyfarm/domain/entities/product/ProductEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchRecommendations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePortfolioHeader", "getPortfolioDataForUnlock", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState;", "state", "updateInvestmentStyle", "updateTimeHorizon", "updateRiskLevel", "portfolioLevelEntity", "Lcom/moneyfarm/domain/entities/recommendations/RecommendationReviewPortfolioModelEntity;", "(Lcom/moneyfarm/domain/entities/recommendations/RecommendationReviewPortfolioModelEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePortfolioCustomizationThemes", "isThematicComponentVisible", "themesAvailableForPortfolio", "isPortfolioEligibleForThemes", "onAddTheme", "id", "onRemoveTheme", "", "([Ljava/lang/String;)V", "selectThemes", "ids", "getThemeCta", "Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "themeId", "isSelected", "afterCtaClick", "Lkotlin/Function0;", "changeThemeSelectionStatus", "selectPortfolioTimeHorizon", "timeHorizon", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "selectInvestmentStyle", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "selectSatellites", "selectPortfolioLevelSync", "level", "", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectPortfolioLevel", "checkIfThemesAreSuitable", "getSuitableLevel", "updateConfirmButtonStatus", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "isReportEnabled", "updateAsUnsuitableRecommendation", "updatePortfolioDetailRow", "fetchModelPortfolio", "fetchThematicInvestmentThreshold", "confirmInvestmentAllocation", "investmentAllocationEntity", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onChangeActivityManaged", "checked", "onShowChangesSummary", "submitReview", "getRiskLevelViewHolderModel", "portfolioModels", "Lcom/moneyfarm/sections/recommendationReview/RecommendationReviewViewModel$StubPortfolioModel;", "selectedRiskLevel", "(Ljava/util/List;ILcom/moneyfarm/domain/entities/recommendations/RecommendationReviewPortfolioModelEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSelectedTimeHorizon", "onSuccess", "generateSuitabilityReport", "getSuitabilityReportPdf", "documentId", "resetSuitabilityReportPdfState", "label", "riskLevelLabel", "maxLevel", "themeLabel", "deprecatedSatellites", "themesAlerts", "Lkotlin/Pair;", "Lcom/moneyfarm/ds/composables/AlertStyle;", "toStubModel", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity$AvailablePortfolio;", "investmentAllocation", "StubPortfolioModel", "Companion", "app_playStoreRelease", "availablePortfolioModels"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel extends MfViewModel implements ReviewRecommendationDelegate {
    public static final int UNSUITABLE_LEVEL = -1;
    public static final int YEARS_20 = 20;
    private final MutableStateFlow<LiveDataResult<Unit>> _uiStateLoadingFlow;
    private final ArrayList<Theme> availableThemes;
    private final Datamanager datamanager;
    private final GetPortfolioModelUseCase getPortfolioLevelUseCase;
    private final GetRecommendationReviewStateUseCase getPortfolioRecommendationUseCase;
    private final MutableLiveData<ClickedTheme> mClickedThemeLiveData;
    private RecommendationReviewState mRecommendationsReviewState;
    private final MutableLiveData<LiveDataResult<Unit>> mReviewSubmitLiveData;
    private final MutableStateFlow<SuitabilityReportState> mSuitabilityReportFlow;
    private final MutableStateFlow<SuitabilityReportPdfState> mSuitabilityReportPdfFlow;
    private final NavigationFlow<ReviewRecommendationRoute> navigationFlow;
    private final PortfolioSuitabilityReportPdfUseCase portfolioSuitabilityReportPdfUseCase;
    private final PortfolioRecommendationRepository recommendationRepository;
    private final Set<StubPortfolioModel.Appearance> suggestedRiskLevels;
    private final Set<RecommendationReviewState.PortfolioSuitabilityType> suitableStates;
    private PortfolioConstraintAmountRange thematicInvestmentThreshold;
    private final ThematicThresholdUseCase thematicThresholdUseCase;
    private final List<ThemeModel> themeCarouselItems;
    private final Trackers trackers;
    private final MutableStateFlow<RecommendationReviewUiState.CallToAction> uiStateCtaFlow;
    private final MutableStateFlow<RecommendationReviewUiState.CurrentPortfolioSettings> uiStateCurrentPortfolioSettingsFlow;
    private final StateFlow<List<RecommendationReviewUiState>> uiStateFlow;
    private final MutableStateFlow<RecommendationReviewUiState.InvestmentAllocation> uiStateInvestmentAllocationFlow;
    private final MutableStateFlow<RecommendationReviewUiState.InvestmentStyle> uiStateInvestmentStyleFlow;
    private final StateFlow<LiveDataResult<Unit>> uiStateLoadingFlow;
    private final MutableStateFlow<RecommendationReviewUiState.RiskLevel> uiStateRiskLevelFlow;
    private final MutableStateFlow<RecommendationReviewUiState.Themes> uiStateThemesFlow;
    private final MutableStateFlow<RecommendationReviewUiState.TimeHorizon> uiStateTimeHorizonFlow;
    private final MutableStateFlow<RecommendationReviewUiState.UnsuitableRecommendations> uiStateUnsuitableRecommendationsFlow;
    private final UserDataSource userDataSource;
    public static final int $stable = 8;

    /* compiled from: RecommendationReviewViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[ProductEntity.values().length];
            try {
                iArr[ProductEntity.GiaDiscretionary.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductEntity.IsaDiscretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductEntity.JisaDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductEntity.LifeInsuranceDiscretionary.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProductEntity.PipDiscretionary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionaryV2FAD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionary.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProductEntity.GiaAdviceAndExecution.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProductEntity.GiaAdvisory.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProductEntity.GiaExecutionOnly.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ProductEntity.IsaCash.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ProductEntity.IsaExecutionOnly.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ProductEntity.Unknown.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InvestmentAllocationEntity.values().length];
            try {
                iArr2[InvestmentAllocationEntity.Fixed.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[InvestmentAllocationEntity.Managed.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[InvestmentAllocationEntity.ManagedComponents.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[InvestmentAllocationEntity.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InvestmentStyleEntity.values().length];
            try {
                iArr3[InvestmentStyleEntity.Cash.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[InvestmentStyleEntity.Classic.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[InvestmentStyleEntity.ESG.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[InvestmentStyleEntity.CustomBlend.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[InvestmentStyleEntity.Thematic.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[InvestmentStyleEntity.Undefined.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[PortfolioSuitabilityTypeEntity.values().length];
            try {
                iArr4[PortfolioSuitabilityTypeEntity.SuitableConservative.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr4[PortfolioSuitabilityTypeEntity.SuitableLowerRisk.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr4[PortfolioSuitabilityTypeEntity.SuitableRecommendedRisk.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr4[PortfolioSuitabilityTypeEntity.SuitableHigherRisk.ordinal()] = 4;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr4[PortfolioSuitabilityTypeEntity.SuitableAggressive.ordinal()] = 5;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr4[PortfolioSuitabilityTypeEntity.UnsuitableAggressive.ordinal()] = 6;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr4[PortfolioSuitabilityTypeEntity.UnsuitableConservative.ordinal()] = 7;
            } catch (NoSuchFieldError unused31) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public static /* synthetic */ void getMRecommendationsReviewState$annotations() {
    }

    public RecommendationReviewViewModel(NavigationFlow<ReviewRecommendationRoute> navigationFlow, GetRecommendationReviewStateUseCase getPortfolioRecommendationUseCase, GetPortfolioModelUseCase getPortfolioLevelUseCase, PortfolioSuitabilityReportPdfUseCase portfolioSuitabilityReportPdfUseCase, ThematicThresholdUseCase thematicThresholdUseCase, PortfolioRecommendationRepository recommendationRepository, UserDataSource userDataSource, Datamanager datamanager, Trackers trackers) {
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(getPortfolioRecommendationUseCase, "getPortfolioRecommendationUseCase");
        Intrinsics.checkNotNullParameter(getPortfolioLevelUseCase, "getPortfolioLevelUseCase");
        Intrinsics.checkNotNullParameter(portfolioSuitabilityReportPdfUseCase, "portfolioSuitabilityReportPdfUseCase");
        Intrinsics.checkNotNullParameter(thematicThresholdUseCase, "thematicThresholdUseCase");
        Intrinsics.checkNotNullParameter(recommendationRepository, "recommendationRepository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.navigationFlow = navigationFlow;
        this.getPortfolioRecommendationUseCase = getPortfolioRecommendationUseCase;
        this.getPortfolioLevelUseCase = getPortfolioLevelUseCase;
        this.portfolioSuitabilityReportPdfUseCase = portfolioSuitabilityReportPdfUseCase;
        this.thematicThresholdUseCase = thematicThresholdUseCase;
        this.recommendationRepository = recommendationRepository;
        this.userDataSource = userDataSource;
        this.datamanager = datamanager;
        this.trackers = trackers;
        this.suitableStates = SetsKt.setOf((Object[]) new RecommendationReviewState.PortfolioSuitabilityType[]{RecommendationReviewState.PortfolioSuitabilityType.SuitableConservative, RecommendationReviewState.PortfolioSuitabilityType.Suitable, RecommendationReviewState.PortfolioSuitabilityType.SuitableAggressive});
        this.suggestedRiskLevels = SetsKt.setOf((Object[]) new StubPortfolioModel.Appearance[]{StubPortfolioModel.Appearance.Recommended, StubPortfolioModel.Appearance.LowRisk, StubPortfolioModel.Appearance.HighRisk});
        MutableStateFlow<RecommendationReviewUiState.CurrentPortfolioSettings> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.uiStateCurrentPortfolioSettingsFlow = MutableStateFlow;
        MutableStateFlow<RecommendationReviewUiState.TimeHorizon> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.uiStateTimeHorizonFlow = MutableStateFlow2;
        MutableStateFlow<RecommendationReviewUiState.InvestmentStyle> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this.uiStateInvestmentStyleFlow = MutableStateFlow3;
        MutableStateFlow<RecommendationReviewUiState.InvestmentAllocation> MutableStateFlow4 = StateFlowKt.MutableStateFlow(null);
        this.uiStateInvestmentAllocationFlow = MutableStateFlow4;
        MutableStateFlow<RecommendationReviewUiState.RiskLevel> MutableStateFlow5 = StateFlowKt.MutableStateFlow(null);
        this.uiStateRiskLevelFlow = MutableStateFlow5;
        MutableStateFlow<RecommendationReviewUiState.Themes> MutableStateFlow6 = StateFlowKt.MutableStateFlow(null);
        this.uiStateThemesFlow = MutableStateFlow6;
        MutableStateFlow<RecommendationReviewUiState.UnsuitableRecommendations> MutableStateFlow7 = StateFlowKt.MutableStateFlow(null);
        this.uiStateUnsuitableRecommendationsFlow = MutableStateFlow7;
        MutableStateFlow<RecommendationReviewUiState.CallToAction> MutableStateFlow8 = StateFlowKt.MutableStateFlow(null);
        this.uiStateCtaFlow = MutableStateFlow8;
        final Flow[] flowArr = {MutableStateFlow, MutableStateFlow2, MutableStateFlow3, MutableStateFlow4, MutableStateFlow5, MutableStateFlow6, MutableStateFlow7, MutableStateFlow8};
        this.uiStateFlow = FlowKt.stateIn(new Flow<List<? extends RecommendationReviewUiState>>() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$special$$inlined$combine$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends RecommendationReviewUiState>> flowCollector, Continuation continuation) {
                Flow[] flowArr2 = flowArr;
                final Flow[] flowArr3 = flowArr;
                Object combineInternal = CombineKt.combineInternal(flowCollector, flowArr2, new Function0<RecommendationReviewUiState[]>() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$special$$inlined$combine$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final RecommendationReviewUiState[] invoke() {
                        return new RecommendationReviewUiState[flowArr3.length];
                    }
                }, new AnonymousClass3(null), continuation);
                return combineInternal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? combineInternal : Unit.INSTANCE;
            }

            /* compiled from: Zip.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", g.h, "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$special$$inlined$combine$1$3", f = "RecommendationReviewViewModel.kt", i = {0, 0}, l = {234}, m = "invokeSuspend", n = {"$this$combineInternal", g.h}, s = {"L$0", "L$1"})
            /* renamed from: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$special$$inlined$combine$1$3, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends RecommendationReviewUiState>>, RecommendationReviewUiState[], Continuation<? super Unit>, Object> {
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                public AnonymousClass3(Continuation continuation) {
                    super(3, continuation);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(FlowCollector<? super List<? extends RecommendationReviewUiState>> flowCollector, RecommendationReviewUiState[] recommendationReviewUiStateArr, Continuation<? super Unit> continuation) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                    anonymousClass3.L$0 = flowCollector;
                    anonymousClass3.L$1 = recommendationReviewUiStateArr;
                    return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowCollector flowCollector = (FlowCollector) this.L$0;
                        Object[] objArr = (Object[]) this.L$1;
                        List sortedWith = CollectionsKt.sortedWith(ArraysKt.filterNotNull((RecommendationReviewUiState[]) objArr), 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x003d: INVOKE (r4v4 'sortedWith' java.util.List) = 
                              (wrap:java.util.List:0x0030: INVOKE 
                              (wrap:com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState[]:0x002e: CHECK_CAST (com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState[]) (r1v2 'objArr' java.lang.Object[]))
                             STATIC call: kotlin.collections.ArraysKt.filterNotNull(java.lang.Object[]):java.util.List A[MD:<T>:(T[]):java.util.List<T> (m), WRAPPED] (LINE:235))
                              (wrap:java.util.Comparator:0x0038: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:236) call: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$uiStateFlow$lambda$1$$inlined$sortedBy$1.<init>():void type: CONSTRUCTOR)
                             STATIC call: kotlin.collections.CollectionsKt.sortedWith(java.lang.Iterable, java.util.Comparator):java.util.List A[DECLARE_VAR, MD:<T>:(java.lang.Iterable<? extends T>, java.util.Comparator<? super T>):java.util.List<T> (m)] (LINE:236) in method: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$special$$inlined$combine$1.3.invokeSuspend(java.lang.Object):java.lang.Object, file: classes10.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$uiStateFlow$lambda$1$$inlined$sortedBy$1, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:781)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1117)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:884)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 21 more
                            */
                        /*
                            this = this;
                            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r1 = r6.label
                            r2 = 1
                            if (r1 == 0) goto L1f
                            if (r1 != r2) goto L17
                            java.lang.Object r0 = r6.L$1
                            java.lang.Object[] r0 = (java.lang.Object[]) r0
                            java.lang.Object r0 = r6.L$0
                            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                            kotlin.ResultKt.throwOnFailure(r7)
                            goto L56
                        L17:
                            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r7.<init>(r0)
                            throw r7
                        L1f:
                            kotlin.ResultKt.throwOnFailure(r7)
                            java.lang.Object r7 = r6.L$0
                            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                            java.lang.Object r1 = r6.L$1
                            java.lang.Object[] r1 = (java.lang.Object[]) r1
                            r3 = r6
                            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                            r4 = r1
                            com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState[] r4 = (com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState[]) r4
                            java.util.List r4 = kotlin.collections.ArraysKt.filterNotNull(r4)
                            java.lang.Iterable r4 = (java.lang.Iterable) r4
                            com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$uiStateFlow$lambda$1$$inlined$sortedBy$1 r5 = new com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$uiStateFlow$lambda$1$$inlined$sortedBy$1
                            r5.<init>()
                            java.util.Comparator r5 = (java.util.Comparator) r5
                            java.util.List r4 = kotlin.collections.CollectionsKt.sortedWith(r4, r5)
                            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                            r6.L$0 = r5
                            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                            r6.L$1 = r1
                            r6.label = r2
                            java.lang.Object r7 = r7.emit(r4, r3)
                            if (r7 != r0) goto L56
                            return r0
                        L56:
                            kotlin.Unit r7 = kotlin.Unit.INSTANCE
                            return r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$special$$inlined$combine$1.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }
            }, ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getLazily(), CollectionsKt.emptyList());
            MutableStateFlow<LiveDataResult<Unit>> MutableStateFlow9 = StateFlowKt.MutableStateFlow(new LiveDataResult.Loading(false, null, 3, null));
            this._uiStateLoadingFlow = MutableStateFlow9;
            this.uiStateLoadingFlow = FlowKt.asStateFlow(MutableStateFlow9);
            this.mReviewSubmitLiveData = new MutableLiveData<>();
            this.mSuitabilityReportFlow = StateFlowKt.MutableStateFlow(null);
            this.mSuitabilityReportPdfFlow = StateFlowKt.MutableStateFlow(null);
            this.themeCarouselItems = new ArrayList();
            this.availableThemes = new ArrayList<>();
            this.mClickedThemeLiveData = new MutableLiveData<>();
        }

        /* compiled from: RecommendationReviewViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/RecommendationReviewViewModel$StubPortfolioModel;", "", "risk", "", "label", "", "appearance", "Lcom/moneyfarm/sections/recommendationReview/RecommendationReviewViewModel$StubPortfolioModel$Appearance;", "<init>", "(ILjava/lang/String;Lcom/moneyfarm/sections/recommendationReview/RecommendationReviewViewModel$StubPortfolioModel$Appearance;)V", "getRisk", "()I", "getLabel", "()Ljava/lang/String;", "getAppearance", "()Lcom/moneyfarm/sections/recommendationReview/RecommendationReviewViewModel$StubPortfolioModel$Appearance;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "Appearance", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class StubPortfolioModel {
            public static final int $stable = 0;
            private final Appearance appearance;
            private final String label;
            private final int risk;

            public static /* synthetic */ StubPortfolioModel copy$default(StubPortfolioModel stubPortfolioModel, int i, String str, Appearance appearance, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = stubPortfolioModel.risk;
                }
                if ((i2 & 2) != 0) {
                    str = stubPortfolioModel.label;
                }
                if ((i2 & 4) != 0) {
                    appearance = stubPortfolioModel.appearance;
                }
                return stubPortfolioModel.copy(i, str, appearance);
            }

            /* renamed from: component1, reason: from getter */
            public final int getRisk() {
                return this.risk;
            }

            /* renamed from: component2, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component3, reason: from getter */
            public final Appearance getAppearance() {
                return this.appearance;
            }

            public final StubPortfolioModel copy(int risk, String label, Appearance appearance) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(appearance, "appearance");
                return new StubPortfolioModel(risk, label, appearance);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof StubPortfolioModel)) {
                    return false;
                }
                StubPortfolioModel stubPortfolioModel = (StubPortfolioModel) other;
                return this.risk == stubPortfolioModel.risk && Intrinsics.areEqual(this.label, stubPortfolioModel.label) && this.appearance == stubPortfolioModel.appearance;
            }

            public int hashCode() {
                return (((Integer.hashCode(this.risk) * 31) + this.label.hashCode()) * 31) + this.appearance.hashCode();
            }

            public String toString() {
                return "StubPortfolioModel(risk=" + this.risk + ", label=" + this.label + ", appearance=" + this.appearance + ")";
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: RecommendationReviewViewModel.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/RecommendationReviewViewModel$StubPortfolioModel$Appearance;", "", "<init>", "(Ljava/lang/String;I)V", "NotRecommended", "LowRisk", "Recommended", "HighRisk", "Disabled", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Appearance {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ Appearance[] $VALUES;
                public static final Appearance NotRecommended = new Appearance("NotRecommended", 0);
                public static final Appearance LowRisk = new Appearance("LowRisk", 1);
                public static final Appearance Recommended = new Appearance("Recommended", 2);
                public static final Appearance HighRisk = new Appearance("HighRisk", 3);
                public static final Appearance Disabled = new Appearance("Disabled", 4);

                private static final /* synthetic */ Appearance[] $values() {
                    return new Appearance[]{NotRecommended, LowRisk, Recommended, HighRisk, Disabled};
                }

                public static EnumEntries<Appearance> getEntries() {
                    return $ENTRIES;
                }

                public static Appearance valueOf(String str) {
                    return (Appearance) Enum.valueOf(Appearance.class, str);
                }

                public static Appearance[] values() {
                    return (Appearance[]) $VALUES.clone();
                }

                private Appearance(String str, int i) {
                }

                static {
                    Appearance[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }
            }

            public StubPortfolioModel(int i, String label, Appearance appearance) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(appearance, "appearance");
                this.risk = i;
                this.label = label;
                this.appearance = appearance;
            }

            public final Appearance getAppearance() {
                return this.appearance;
            }

            public final String getLabel() {
                return this.label;
            }

            public final int getRisk() {
                return this.risk;
            }
        }

        public final StateFlow<List<RecommendationReviewUiState>> getUiStateFlow() {
            return this.uiStateFlow;
        }

        public final StateFlow<LiveDataResult<Unit>> getUiStateLoadingFlow() {
            return this.uiStateLoadingFlow;
        }

        public final LiveData<LiveDataResult<Unit>> getReviewSubmitLiveData() {
            return this.mReviewSubmitLiveData;
        }

        public final StateFlow<SuitabilityReportState> getSuitabilityReportFlow() {
            return FlowKt.asStateFlow(this.mSuitabilityReportFlow);
        }

        public final StateFlow<SuitabilityReportPdfState> getSuitabilityReportPdfFlow() {
            return FlowKt.asStateFlow(this.mSuitabilityReportPdfFlow);
        }

        public final RecommendationReviewState getMRecommendationsReviewState() {
            return this.mRecommendationsReviewState;
        }

        public final void setMRecommendationsReviewState(RecommendationReviewState recommendationReviewState) {
            this.mRecommendationsReviewState = recommendationReviewState;
        }

        public final LiveData<ClickedTheme> getClickedThemeLiveData() {
            return this.mClickedThemeLiveData;
        }

        @Override // com.moneyfarm.sections.recommendationReview.ReviewRecommendationDelegate
        public void getPortfolioReviewRecommendations(String portfolioId, boolean forced) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            if (forced || this.mRecommendationsReviewState == null) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$getPortfolioReviewRecommendations$1(this, portfolioId, null), 3, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isInvestmentAllocationEnabled() {
            return this.datamanager.getPlatformEntity() == PlatformEntity.GB;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:11:0x005d A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final <R> Object onRecommendationReviewState(Function2<? super RecommendationReviewState, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
            RecommendationReviewViewModel$onRecommendationReviewState$1 recommendationReviewViewModel$onRecommendationReviewState$1;
            Object obj;
            int i;
            if (continuation instanceof RecommendationReviewViewModel$onRecommendationReviewState$1) {
                recommendationReviewViewModel$onRecommendationReviewState$1 = (RecommendationReviewViewModel$onRecommendationReviewState$1) continuation;
                if ((recommendationReviewViewModel$onRecommendationReviewState$1.label & Integer.MIN_VALUE) != 0) {
                    recommendationReviewViewModel$onRecommendationReviewState$1.label -= Integer.MIN_VALUE;
                    obj = recommendationReviewViewModel$onRecommendationReviewState$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = recommendationReviewViewModel$onRecommendationReviewState$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        RecommendationReviewState recommendationReviewState = this.mRecommendationsReviewState;
                        if (recommendationReviewState != null) {
                            recommendationReviewViewModel$onRecommendationReviewState$1.L$0 = SpillingKt.nullOutSpilledVariable(function2);
                            recommendationReviewViewModel$onRecommendationReviewState$1.L$1 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                            recommendationReviewViewModel$onRecommendationReviewState$1.I$0 = 0;
                            recommendationReviewViewModel$onRecommendationReviewState$1.label = 1;
                            obj = function2.invoke(recommendationReviewState, recommendationReviewViewModel$onRecommendationReviewState$1);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        throw new IllegalStateException("Invalid state");
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = recommendationReviewViewModel$onRecommendationReviewState$1.I$0;
                    ResultKt.throwOnFailure(obj);
                    if (obj != null) {
                        return obj;
                    }
                    throw new IllegalStateException("Invalid state");
                }
            }
            recommendationReviewViewModel$onRecommendationReviewState$1 = new RecommendationReviewViewModel$onRecommendationReviewState$1(this, continuation);
            obj = recommendationReviewViewModel$onRecommendationReviewState$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = recommendationReviewViewModel$onRecommendationReviewState$1.label;
            if (i != 0) {
            }
            if (obj != null) {
            }
            throw new IllegalStateException("Invalid state");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object updateInvestmentAllocation(ProductEntity productEntity, Continuation<? super Unit> continuation) {
            if (isInvestmentAllocationEnabled() && productEntity != ProductEntity.SIPPDiscretionaryV2 && productEntity != ProductEntity.SIPPDiscretionaryV2FAD) {
                Object onRecommendationReviewState = onRecommendationReviewState(new RecommendationReviewViewModel$updateInvestmentAllocation$2(this, null), continuation);
                return onRecommendationReviewState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? onRecommendationReviewState : Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object fetchRecommendations(Continuation<? super Unit> continuation) {
            Object onRecommendationReviewState = onRecommendationReviewState(new RecommendationReviewViewModel$fetchRecommendations$2(this, null), continuation);
            return onRecommendationReviewState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? onRecommendationReviewState : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object updatePortfolioHeader(Continuation<? super Unit> continuation) {
            Object onRecommendationReviewState = onRecommendationReviewState(new RecommendationReviewViewModel$updatePortfolioHeader$2(this, null), continuation);
            return onRecommendationReviewState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? onRecommendationReviewState : Unit.INSTANCE;
        }

        public final RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState getPortfolioDataForUnlock(final RecommendationReviewState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (!themesAvailableForPortfolio(state) || !state.getRemotePortfolioProfile().getSelectedSatellites().isEmpty()) {
                return RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState.NotVisible.INSTANCE;
            }
            if (isPortfolioEligibleForThemes(state) && !CollectionsKt.listOf((Object[]) new RecommendationReviewState.PortfolioSuitabilityType[]{RecommendationReviewState.PortfolioSuitabilityType.UnsuitableAggressive, RecommendationReviewState.PortfolioSuitabilityType.UnsuitableConservative}).contains(state.getPortfolioSuitabilityType())) {
                return new RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState.ToThematicFlow(new Function0() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit portfolioDataForUnlock$lambda$3;
                        portfolioDataForUnlock$lambda$3 = RecommendationReviewViewModel.getPortfolioDataForUnlock$lambda$3(RecommendationReviewViewModel.this, state);
                        return portfolioDataForUnlock$lambda$3;
                    }
                });
            }
            return new RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState.ToUnlock(new Function0() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit portfolioDataForUnlock$lambda$4;
                    portfolioDataForUnlock$lambda$4 = RecommendationReviewViewModel.getPortfolioDataForUnlock$lambda$4(RecommendationReviewViewModel.this, state);
                    return portfolioDataForUnlock$lambda$4;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getPortfolioDataForUnlock$lambda$3(RecommendationReviewViewModel recommendationReviewViewModel, RecommendationReviewState recommendationReviewState) {
            recommendationReviewViewModel.trackers.trackEvent(new TrackableEvent.RecommendationReviewToThematicFlow());
            recommendationReviewViewModel.getMAppRouterNavigationLiveEvent().setValue(new AppRoute.RouteToThematicFlow(null, recommendationReviewState.getPortfolioId(), 1, null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0034, code lost:
        
            if (r12.isSuitable() == true) goto L10;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static final Unit getPortfolioDataForUnlock$lambda$4(RecommendationReviewViewModel recommendationReviewViewModel, RecommendationReviewState recommendationReviewState) {
            boolean z;
            LiveEvent<AppRoute.RouteTo> mAppRouterNavigationLiveEvent = recommendationReviewViewModel.getMAppRouterNavigationLiveEvent();
            String portfolioId = recommendationReviewState.getPortfolioId();
            double max = Math.max(recommendationReviewState.getMarketValue(), recommendationReviewState.getNetContribution());
            int selectedLevel = recommendationReviewState.getSelectedLevel();
            InvestmentAllocationEntity selectedInvestmentAllocation = recommendationReviewState.getSelectedInvestmentAllocation();
            TimeHorizonEntity selectedTimeHorizon = recommendationReviewState.getSelectedTimeHorizon();
            UnlockPortfolioCtaAction unlockPortfolioCtaAction = UnlockPortfolioCtaAction.CLOSE;
            PortfolioRecommendationsEntity.AvailablePortfolio selectedModelPortfolio = recommendationReviewState.getSelectedModelPortfolio();
            if (selectedModelPortfolio != null && (r12 = selectedModelPortfolio.getStatus()) != null) {
                z = true;
            }
            z = false;
            mAppRouterNavigationLiveEvent.setValue(new AppRoute.RouteToUnlockPortfolio(portfolioId, max, selectedLevel, z, selectedInvestmentAllocation, selectedTimeHorizon, unlockPortfolioCtaAction, recommendationReviewViewModel.thematicInvestmentThreshold));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object updateInvestmentStyle(Continuation<? super Unit> continuation) {
            Object onRecommendationReviewState = onRecommendationReviewState(new RecommendationReviewViewModel$updateInvestmentStyle$2(this, null), continuation);
            return onRecommendationReviewState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? onRecommendationReviewState : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object updateTimeHorizon(Continuation<? super Unit> continuation) {
            Object onRecommendationReviewState = onRecommendationReviewState(new RecommendationReviewViewModel$updateTimeHorizon$2(this, null), continuation);
            return onRecommendationReviewState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? onRecommendationReviewState : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ Object updateRiskLevel$default(RecommendationReviewViewModel recommendationReviewViewModel, RecommendationReviewPortfolioModelEntity recommendationReviewPortfolioModelEntity, Continuation continuation, int i, Object obj) {
            if ((i & 1) != 0) {
                recommendationReviewPortfolioModelEntity = null;
            }
            return recommendationReviewViewModel.updateRiskLevel(recommendationReviewPortfolioModelEntity, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object updateRiskLevel(RecommendationReviewPortfolioModelEntity recommendationReviewPortfolioModelEntity, Continuation<? super Unit> continuation) {
            Object onRecommendationReviewState = onRecommendationReviewState(new RecommendationReviewViewModel$updateRiskLevel$2(this, recommendationReviewPortfolioModelEntity, null), continuation);
            return onRecommendationReviewState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? onRecommendationReviewState : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object updatePortfolioCustomizationThemes(Continuation<? super Unit> continuation) {
            Object onRecommendationReviewState = onRecommendationReviewState(new RecommendationReviewViewModel$updatePortfolioCustomizationThemes$2(this, new UIThemeMapper(), null), continuation);
            return onRecommendationReviewState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? onRecommendationReviewState : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isThematicComponentVisible(RecommendationReviewState state) {
            return (state == null || !themesAvailableForPortfolio(state) || state.getRemotePortfolioProfile().getSelectedSatellites().isEmpty()) ? false : true;
        }

        public final boolean themesAvailableForPortfolio(RecommendationReviewState state) {
            return state != null && SetsKt.setOf((Object[]) new ProductEntity[]{ProductEntity.GiaDiscretionary, ProductEntity.IsaDiscretionary}).contains(state.getProduct()) && state.getSelectedInvestmentStyle() != InvestmentStyleEntity.Cash && FeatureProviders.INSTANCE.isEnabled(new Feature.ThematicInvesting());
        }

        public final boolean isPortfolioEligibleForThemes(RecommendationReviewState state) {
            return state != null && state.getRemotePortfolioProfile().getLevel() >= 3 && state.getRemotePortfolioProfile().getInvestmentAllocation() == InvestmentAllocationEntity.Managed && !(state.getSelectedTimeHorizon() instanceof TimeHorizonEntity.Short);
        }

        private final void onAddTheme(String id) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$onAddTheme$1(this, id, null), 3, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onRemoveTheme(String... id) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$onRemoveTheme$1(this, id, null), 3, null);
        }

        public static /* synthetic */ void selectThemes$default(RecommendationReviewViewModel recommendationReviewViewModel, List list, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            recommendationReviewViewModel.selectThemes(list, z);
        }

        public final void selectThemes(List<String> ids, boolean fetchRecommendations) {
            List<ThemeModel> themes;
            Intrinsics.checkNotNullParameter(ids, "ids");
            RecommendationReviewUiState.Themes value = this.uiStateThemesFlow.getValue();
            if (value != null && (themes = value.getThemes()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : themes) {
                    if (obj instanceof ThemeSelector.ThemeCard) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    onRemoveTheme(((ThemeSelector.ThemeCard) it.next()).getId());
                }
            }
            Iterator<T> it2 = ids.iterator();
            while (it2.hasNext()) {
                onAddTheme((String) it2.next());
            }
            if (fetchRecommendations) {
                selectSatellites();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ ButtonSimpleModel getThemeCta$default(RecommendationReviewViewModel recommendationReviewViewModel, String str, boolean z, Function0 function0, int i, Object obj) {
            if ((i & 4) != 0) {
                function0 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
            }
            return recommendationReviewViewModel.getThemeCta(str, z, function0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ButtonSimpleModel getThemeCta(final String themeId, boolean isSelected, final Function0<Unit> afterCtaClick) {
            if (isSelected) {
                return new ButtonSimpleModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17359getThematicsActionsRemoveShortJxLJQgU(), new MfSParam[0]), false, false, null, ButtonSimpleSize.Small.INSTANCE, ButtonSimpleStyle.Secondary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit themeCta$lambda$9;
                        themeCta$lambda$9 = RecommendationReviewViewModel.getThemeCta$lambda$9(RecommendationReviewViewModel.this, themeId, afterCtaClick);
                        return themeCta$lambda$9;
                    }
                }, 14, null);
            }
            return new ButtonSimpleModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17356getThematicsActionsAddShortJxLJQgU(), new MfSParam[0]), false, false, null, ButtonSimpleSize.Small.INSTANCE, ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit themeCta$lambda$10;
                    themeCta$lambda$10 = RecommendationReviewViewModel.getThemeCta$lambda$10(RecommendationReviewViewModel.this, themeId, afterCtaClick);
                    return themeCta$lambda$10;
                }
            }, 14, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getThemeCta$lambda$9(RecommendationReviewViewModel recommendationReviewViewModel, String str, Function0 function0) {
            recommendationReviewViewModel.onRemoveTheme(str);
            function0.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getThemeCta$lambda$10(RecommendationReviewViewModel recommendationReviewViewModel, String str, Function0 function0) {
            recommendationReviewViewModel.onAddTheme(str);
            function0.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void changeThemeSelectionStatus(String id, boolean isSelected) {
            List<ThemeModel> emptyList;
            boolean z;
            String str;
            RecommendationReviewUiState.Themes value = this.uiStateThemesFlow.getValue();
            if (value == null || (emptyList = value.getThemes()) == null) {
                emptyList = CollectionsKt.emptyList();
            }
            List<ThemeModel> list = emptyList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ThemeModel themeModel : list) {
                if (Intrinsics.areEqual(themeModel.getId(), id)) {
                    String str2 = id;
                    boolean z2 = isSelected;
                    str = str2;
                    z = z2;
                    themeModel = ThemeModel.copy$default(themeModel, null, null, 0, null, false, getThemeCta$default(this, str2, z2, null, 4, null), null, 95, null);
                } else {
                    z = isSelected;
                    str = id;
                }
                arrayList.add(themeModel);
                id = str;
                isSelected = z;
            }
            this.uiStateThemesFlow.tryEmit(new RecommendationReviewUiState.Themes(arrayList, themesAlerts()));
        }

        @Override // com.moneyfarm.sections.recommendationReview.ReviewRecommendationDelegate
        public void selectPortfolioTimeHorizon(TimeHorizonEntity timeHorizon) {
            Intrinsics.checkNotNullParameter(timeHorizon, "timeHorizon");
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$selectPortfolioTimeHorizon$1(this, timeHorizon, null), 3, null);
        }

        @Override // com.moneyfarm.sections.recommendationReview.ReviewRecommendationDelegate
        public void selectInvestmentStyle(InvestmentStyleEntity investmentStyle) {
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$selectInvestmentStyle$1(this, investmentStyle, null), 3, null);
        }

        @Override // com.moneyfarm.sections.recommendationReview.ReviewRecommendationDelegate
        public void selectSatellites() {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$selectSatellites$1(this, null), 3, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x006a, code lost:
        
            if (fetchModelPortfolio(r0) != r1) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x006c, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
        
            if (checkIfThemesAreSuitable(r0) == r1) goto L21;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object selectPortfolioLevelSync(RecommendationReviewState recommendationReviewState, int i, Continuation<? super Unit> continuation) {
            RecommendationReviewViewModel$selectPortfolioLevelSync$1 recommendationReviewViewModel$selectPortfolioLevelSync$1;
            int i2;
            if (continuation instanceof RecommendationReviewViewModel$selectPortfolioLevelSync$1) {
                recommendationReviewViewModel$selectPortfolioLevelSync$1 = (RecommendationReviewViewModel$selectPortfolioLevelSync$1) continuation;
                if ((recommendationReviewViewModel$selectPortfolioLevelSync$1.label & Integer.MIN_VALUE) != 0) {
                    recommendationReviewViewModel$selectPortfolioLevelSync$1.label -= Integer.MIN_VALUE;
                    Object obj = recommendationReviewViewModel$selectPortfolioLevelSync$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i2 = recommendationReviewViewModel$selectPortfolioLevelSync$1.label;
                    if (i2 != 0) {
                        ResultKt.throwOnFailure(obj);
                        recommendationReviewState.changeSelectedPortfolioLevel(i);
                        recommendationReviewViewModel$selectPortfolioLevelSync$1.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                        recommendationReviewViewModel$selectPortfolioLevelSync$1.I$0 = i;
                        recommendationReviewViewModel$selectPortfolioLevelSync$1.label = 1;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = recommendationReviewViewModel$selectPortfolioLevelSync$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        i = recommendationReviewViewModel$selectPortfolioLevelSync$1.I$0;
                        recommendationReviewState = (RecommendationReviewState) recommendationReviewViewModel$selectPortfolioLevelSync$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    recommendationReviewViewModel$selectPortfolioLevelSync$1.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                    recommendationReviewViewModel$selectPortfolioLevelSync$1.I$0 = i;
                    recommendationReviewViewModel$selectPortfolioLevelSync$1.label = 2;
                }
            }
            recommendationReviewViewModel$selectPortfolioLevelSync$1 = new RecommendationReviewViewModel$selectPortfolioLevelSync$1(this, continuation);
            Object obj2 = recommendationReviewViewModel$selectPortfolioLevelSync$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i2 = recommendationReviewViewModel$selectPortfolioLevelSync$1.label;
            if (i2 != 0) {
            }
            recommendationReviewViewModel$selectPortfolioLevelSync$1.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
            recommendationReviewViewModel$selectPortfolioLevelSync$1.I$0 = i;
            recommendationReviewViewModel$selectPortfolioLevelSync$1.label = 2;
        }

        @Override // com.moneyfarm.sections.recommendationReview.ReviewRecommendationDelegate
        public void selectPortfolioLevel(int level) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$selectPortfolioLevel$1(this, level, null), 3, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object checkIfThemesAreSuitable(Continuation<? super Unit> continuation) {
            Object onRecommendationReviewState = onRecommendationReviewState(new RecommendationReviewViewModel$checkIfThemesAreSuitable$2(this, null), continuation);
            return onRecommendationReviewState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? onRecommendationReviewState : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getSuitableLevel(RecommendationReviewState state) {
            Object obj;
            Object obj2;
            List<PortfolioRecommendationsEntity.AvailablePortfolio> availablePortfolios = state.getPortfolioRecommendations().getAvailablePortfolios();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : availablePortfolios) {
                if (((PortfolioRecommendationsEntity.AvailablePortfolio) obj3).getRiskLevel() == state.getSelectedLevel()) {
                    arrayList.add(obj3);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj4 : arrayList) {
                if (CollectionsKt.listOf((Object[]) new PortfolioSuitabilityTypeEntity[]{PortfolioSuitabilityTypeEntity.SuitableHigherRisk, PortfolioSuitabilityTypeEntity.SuitableRecommendedRisk, PortfolioSuitabilityTypeEntity.SuitableLowerRisk, PortfolioSuitabilityTypeEntity.SuitableConservative}).contains(((PortfolioRecommendationsEntity.AvailablePortfolio) obj4).getStatus())) {
                    arrayList2.add(obj4);
                }
            }
            ArrayList arrayList3 = arrayList2;
            if (arrayList3.isEmpty()) {
                Iterator<T> it = availablePortfolios.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (((PortfolioRecommendationsEntity.AvailablePortfolio) obj2).getStatus() == PortfolioSuitabilityTypeEntity.SuitableRecommendedRisk) {
                        break;
                    }
                }
                PortfolioRecommendationsEntity.AvailablePortfolio availablePortfolio = (PortfolioRecommendationsEntity.AvailablePortfolio) obj2;
                if (availablePortfolio == null) {
                    Iterator<T> it2 = availablePortfolios.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (!CollectionsKt.listOf((Object[]) new PortfolioSuitabilityTypeEntity[]{PortfolioSuitabilityTypeEntity.UnsuitableConservative, PortfolioSuitabilityTypeEntity.UnsuitableAggressive, PortfolioSuitabilityTypeEntity.SuitableAggressive}).contains(((PortfolioRecommendationsEntity.AvailablePortfolio) next).getStatus())) {
                            obj = next;
                            break;
                        }
                    }
                    availablePortfolio = (PortfolioRecommendationsEntity.AvailablePortfolio) obj;
                }
                arrayList3 = CollectionsKt.listOfNotNull(availablePortfolio);
            }
            PortfolioRecommendationsEntity.AvailablePortfolio availablePortfolio2 = (PortfolioRecommendationsEntity.AvailablePortfolio) CollectionsKt.firstOrNull(arrayList3);
            if (availablePortfolio2 != null) {
                return availablePortfolio2.getRiskLevel();
            }
            return -1;
        }

        private final void updateConfirmButtonStatus(boolean enabled) {
            this.uiStateCtaFlow.tryEmit(new RecommendationReviewUiState.CallToAction(enabled));
        }

        public final boolean isReportEnabled() {
            RecommendationReviewState recommendationReviewState = this.mRecommendationsReviewState;
            ProductEntity product = recommendationReviewState != null ? recommendationReviewState.getProduct() : null;
            switch (product == null ? -1 : WhenMappings.$EnumSwitchMapping$0[product.ordinal()]) {
                case -1:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                    return false;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
        
            if (r6.emit(r2, r0) != r1) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
        
            if (updateRiskLevel$default(r5, null, r0, 1, null) == r1) goto L21;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object updateAsUnsuitableRecommendation(Continuation<? super Unit> continuation) {
            RecommendationReviewViewModel$updateAsUnsuitableRecommendation$1 recommendationReviewViewModel$updateAsUnsuitableRecommendation$1;
            int i;
            if (continuation instanceof RecommendationReviewViewModel$updateAsUnsuitableRecommendation$1) {
                recommendationReviewViewModel$updateAsUnsuitableRecommendation$1 = (RecommendationReviewViewModel$updateAsUnsuitableRecommendation$1) continuation;
                if ((recommendationReviewViewModel$updateAsUnsuitableRecommendation$1.label & Integer.MIN_VALUE) != 0) {
                    recommendationReviewViewModel$updateAsUnsuitableRecommendation$1.label -= Integer.MIN_VALUE;
                    Object obj = recommendationReviewViewModel$updateAsUnsuitableRecommendation$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = recommendationReviewViewModel$updateAsUnsuitableRecommendation$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        recommendationReviewViewModel$updateAsUnsuitableRecommendation$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    updateConfirmButtonStatus(false);
                    MutableStateFlow<RecommendationReviewUiState.UnsuitableRecommendations> mutableStateFlow = this.uiStateUnsuitableRecommendationsFlow;
                    RecommendationReviewUiState.UnsuitableRecommendations unsuitableRecommendations = RecommendationReviewUiState.UnsuitableRecommendations.INSTANCE;
                    recommendationReviewViewModel$updateAsUnsuitableRecommendation$1.label = 2;
                }
            }
            recommendationReviewViewModel$updateAsUnsuitableRecommendation$1 = new RecommendationReviewViewModel$updateAsUnsuitableRecommendation$1(this, continuation);
            Object obj2 = recommendationReviewViewModel$updateAsUnsuitableRecommendation$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = recommendationReviewViewModel$updateAsUnsuitableRecommendation$1.label;
            if (i != 0) {
            }
            updateConfirmButtonStatus(false);
            MutableStateFlow<RecommendationReviewUiState.UnsuitableRecommendations> mutableStateFlow2 = this.uiStateUnsuitableRecommendationsFlow;
            RecommendationReviewUiState.UnsuitableRecommendations unsuitableRecommendations2 = RecommendationReviewUiState.UnsuitableRecommendations.INSTANCE;
            recommendationReviewViewModel$updateAsUnsuitableRecommendation$1.label = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0089, code lost:
        
            if (r8.emit(null, r0) == r1) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
        
            if (updatePortfolioCustomizationThemes(r0) != r1) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005b, code lost:
        
            if (updateRiskLevel(r7, r0) == r1) goto L30;
         */
        /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object updatePortfolioDetailRow(RecommendationReviewPortfolioModelEntity recommendationReviewPortfolioModelEntity, Continuation<? super Unit> continuation) {
            RecommendationReviewViewModel$updatePortfolioDetailRow$1 recommendationReviewViewModel$updatePortfolioDetailRow$1;
            int i;
            if (continuation instanceof RecommendationReviewViewModel$updatePortfolioDetailRow$1) {
                recommendationReviewViewModel$updatePortfolioDetailRow$1 = (RecommendationReviewViewModel$updatePortfolioDetailRow$1) continuation;
                if ((recommendationReviewViewModel$updatePortfolioDetailRow$1.label & Integer.MIN_VALUE) != 0) {
                    recommendationReviewViewModel$updatePortfolioDetailRow$1.label -= Integer.MIN_VALUE;
                    Object obj = recommendationReviewViewModel$updatePortfolioDetailRow$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = recommendationReviewViewModel$updatePortfolioDetailRow$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        recommendationReviewViewModel$updatePortfolioDetailRow$1.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewPortfolioModelEntity);
                        recommendationReviewViewModel$updatePortfolioDetailRow$1.label = 1;
                    } else if (i == 1) {
                        recommendationReviewPortfolioModelEntity = (RecommendationReviewPortfolioModelEntity) recommendationReviewViewModel$updatePortfolioDetailRow$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        recommendationReviewPortfolioModelEntity = (RecommendationReviewPortfolioModelEntity) recommendationReviewViewModel$updatePortfolioDetailRow$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        RecommendationReviewState recommendationReviewState = this.mRecommendationsReviewState;
                        updateConfirmButtonStatus(recommendationReviewState != null ? recommendationReviewState.hasChanges() : false);
                        MutableStateFlow<RecommendationReviewUiState.UnsuitableRecommendations> mutableStateFlow = this.uiStateUnsuitableRecommendationsFlow;
                        recommendationReviewViewModel$updatePortfolioDetailRow$1.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewPortfolioModelEntity);
                        recommendationReviewViewModel$updatePortfolioDetailRow$1.label = 3;
                    }
                    recommendationReviewViewModel$updatePortfolioDetailRow$1.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewPortfolioModelEntity);
                    recommendationReviewViewModel$updatePortfolioDetailRow$1.label = 2;
                }
            }
            recommendationReviewViewModel$updatePortfolioDetailRow$1 = new RecommendationReviewViewModel$updatePortfolioDetailRow$1(this, continuation);
            Object obj2 = recommendationReviewViewModel$updatePortfolioDetailRow$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = recommendationReviewViewModel$updatePortfolioDetailRow$1.label;
            if (i != 0) {
            }
            recommendationReviewViewModel$updatePortfolioDetailRow$1.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewPortfolioModelEntity);
            recommendationReviewViewModel$updatePortfolioDetailRow$1.label = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object fetchModelPortfolio(Continuation<? super Unit> continuation) {
            Object onRecommendationReviewState = onRecommendationReviewState(new RecommendationReviewViewModel$fetchModelPortfolio$2(this, null), continuation);
            return onRecommendationReviewState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? onRecommendationReviewState : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object fetchThematicInvestmentThreshold(Continuation<? super Unit> continuation) {
            RecommendationReviewViewModel$fetchThematicInvestmentThreshold$1 recommendationReviewViewModel$fetchThematicInvestmentThreshold$1;
            int i;
            Either either;
            if (continuation instanceof RecommendationReviewViewModel$fetchThematicInvestmentThreshold$1) {
                recommendationReviewViewModel$fetchThematicInvestmentThreshold$1 = (RecommendationReviewViewModel$fetchThematicInvestmentThreshold$1) continuation;
                if ((recommendationReviewViewModel$fetchThematicInvestmentThreshold$1.label & Integer.MIN_VALUE) != 0) {
                    recommendationReviewViewModel$fetchThematicInvestmentThreshold$1.label -= Integer.MIN_VALUE;
                    Object obj = recommendationReviewViewModel$fetchThematicInvestmentThreshold$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = recommendationReviewViewModel$fetchThematicInvestmentThreshold$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ThematicThresholdUseCase thematicThresholdUseCase = this.thematicThresholdUseCase;
                        recommendationReviewViewModel$fetchThematicInvestmentThreshold$1.label = 1;
                        obj = thematicThresholdUseCase.invoke(recommendationReviewViewModel$fetchThematicInvestmentThreshold$1);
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
            recommendationReviewViewModel$fetchThematicInvestmentThreshold$1 = new RecommendationReviewViewModel$fetchThematicInvestmentThreshold$1(this, continuation);
            Object obj2 = recommendationReviewViewModel$fetchThematicInvestmentThreshold$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = recommendationReviewViewModel$fetchThematicInvestmentThreshold$1.label;
            if (i != 0) {
            }
            either = (Either) obj2;
            if (either.isRight()) {
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00e0, code lost:
        
            if (fetchRecommendations(r2) != r3) goto L41;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object confirmInvestmentAllocation(RecommendationReviewState recommendationReviewState, InvestmentAllocationEntity investmentAllocationEntity, Continuation<? super Unit> continuation) {
            RecommendationReviewViewModel$confirmInvestmentAllocation$1 recommendationReviewViewModel$confirmInvestmentAllocation$1;
            Object coroutine_suspended;
            int i;
            InvestmentAllocationEntity investmentAllocationEntity2;
            RecommendationReviewState recommendationReviewState2;
            ProductEntity product;
            RecommendationReviewState recommendationReviewState3;
            InvestmentAllocationEntity investmentAllocationEntity3;
            RecommendationReviewState recommendationReviewState4;
            if (continuation instanceof RecommendationReviewViewModel$confirmInvestmentAllocation$1) {
                recommendationReviewViewModel$confirmInvestmentAllocation$1 = (RecommendationReviewViewModel$confirmInvestmentAllocation$1) continuation;
                if ((recommendationReviewViewModel$confirmInvestmentAllocation$1.label & Integer.MIN_VALUE) != 0) {
                    recommendationReviewViewModel$confirmInvestmentAllocation$1.label -= Integer.MIN_VALUE;
                    Object obj = recommendationReviewViewModel$confirmInvestmentAllocation$1.result;
                    coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = recommendationReviewViewModel$confirmInvestmentAllocation$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        investmentAllocationEntity2 = investmentAllocationEntity;
                        RecommendationReviewState.changePortfolioProfile$default(recommendationReviewState, getSelectedTimeHorizon(recommendationReviewState), null, null, investmentAllocationEntity2, null, 22, null);
                        recommendationReviewViewModel$confirmInvestmentAllocation$1.L$0 = recommendationReviewState;
                        recommendationReviewViewModel$confirmInvestmentAllocation$1.L$1 = investmentAllocationEntity2;
                        recommendationReviewViewModel$confirmInvestmentAllocation$1.label = 1;
                        if (updatePortfolioCustomizationThemes(recommendationReviewViewModel$confirmInvestmentAllocation$1) != coroutine_suspended) {
                            recommendationReviewState2 = recommendationReviewState;
                        }
                        return coroutine_suspended;
                    }
                    if (i == 1) {
                        InvestmentAllocationEntity investmentAllocationEntity4 = (InvestmentAllocationEntity) recommendationReviewViewModel$confirmInvestmentAllocation$1.L$1;
                        recommendationReviewState2 = (RecommendationReviewState) recommendationReviewViewModel$confirmInvestmentAllocation$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        investmentAllocationEntity2 = investmentAllocationEntity4;
                    } else {
                        if (i == 2) {
                            investmentAllocationEntity3 = (InvestmentAllocationEntity) recommendationReviewViewModel$confirmInvestmentAllocation$1.L$1;
                            recommendationReviewState3 = (RecommendationReviewState) recommendationReviewViewModel$confirmInvestmentAllocation$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            if (recommendationReviewState3.getSelectedInvestmentStyle() != InvestmentStyleEntity.Cash && investmentAllocationEntity3 == InvestmentAllocationEntity.Fixed) {
                                selectInvestmentStyle(InvestmentStyleEntity.Classic);
                                return Unit.INSTANCE;
                            }
                            recommendationReviewViewModel$confirmInvestmentAllocation$1.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState3);
                            recommendationReviewViewModel$confirmInvestmentAllocation$1.L$1 = SpillingKt.nullOutSpilledVariable(investmentAllocationEntity3);
                            recommendationReviewViewModel$confirmInvestmentAllocation$1.label = 3;
                            if (updateInvestmentStyle(recommendationReviewViewModel$confirmInvestmentAllocation$1) != coroutine_suspended) {
                                recommendationReviewState4 = recommendationReviewState3;
                                recommendationReviewViewModel$confirmInvestmentAllocation$1.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState4);
                                recommendationReviewViewModel$confirmInvestmentAllocation$1.L$1 = SpillingKt.nullOutSpilledVariable(investmentAllocationEntity3);
                                recommendationReviewViewModel$confirmInvestmentAllocation$1.label = 4;
                            }
                            return coroutine_suspended;
                        }
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        investmentAllocationEntity3 = (InvestmentAllocationEntity) recommendationReviewViewModel$confirmInvestmentAllocation$1.L$1;
                        recommendationReviewState4 = (RecommendationReviewState) recommendationReviewViewModel$confirmInvestmentAllocation$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        recommendationReviewViewModel$confirmInvestmentAllocation$1.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState4);
                        recommendationReviewViewModel$confirmInvestmentAllocation$1.L$1 = SpillingKt.nullOutSpilledVariable(investmentAllocationEntity3);
                        recommendationReviewViewModel$confirmInvestmentAllocation$1.label = 4;
                    }
                    product = recommendationReviewState2.getProduct();
                    recommendationReviewViewModel$confirmInvestmentAllocation$1.L$0 = recommendationReviewState2;
                    recommendationReviewViewModel$confirmInvestmentAllocation$1.L$1 = investmentAllocationEntity2;
                    recommendationReviewViewModel$confirmInvestmentAllocation$1.label = 2;
                    if (updateInvestmentAllocation(product, recommendationReviewViewModel$confirmInvestmentAllocation$1) != coroutine_suspended) {
                        recommendationReviewState3 = recommendationReviewState2;
                        investmentAllocationEntity3 = investmentAllocationEntity2;
                        if (recommendationReviewState3.getSelectedInvestmentStyle() != InvestmentStyleEntity.Cash) {
                        }
                        recommendationReviewViewModel$confirmInvestmentAllocation$1.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState3);
                        recommendationReviewViewModel$confirmInvestmentAllocation$1.L$1 = SpillingKt.nullOutSpilledVariable(investmentAllocationEntity3);
                        recommendationReviewViewModel$confirmInvestmentAllocation$1.label = 3;
                        if (updateInvestmentStyle(recommendationReviewViewModel$confirmInvestmentAllocation$1) != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
            }
            recommendationReviewViewModel$confirmInvestmentAllocation$1 = new RecommendationReviewViewModel$confirmInvestmentAllocation$1(this, continuation);
            Object obj2 = recommendationReviewViewModel$confirmInvestmentAllocation$1.result;
            coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = recommendationReviewViewModel$confirmInvestmentAllocation$1.label;
            if (i != 0) {
            }
            product = recommendationReviewState2.getProduct();
            recommendationReviewViewModel$confirmInvestmentAllocation$1.L$0 = recommendationReviewState2;
            recommendationReviewViewModel$confirmInvestmentAllocation$1.L$1 = investmentAllocationEntity2;
            recommendationReviewViewModel$confirmInvestmentAllocation$1.label = 2;
            if (updateInvestmentAllocation(product, recommendationReviewViewModel$confirmInvestmentAllocation$1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }

        @Override // com.moneyfarm.sections.recommendationReview.ReviewRecommendationDelegate
        public void onChangeActivityManaged(boolean checked) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$onChangeActivityManaged$1(this, checked, null), 3, null);
        }

        @Override // com.moneyfarm.sections.recommendationReview.ReviewRecommendationDelegate
        public void onShowChangesSummary() {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$onShowChangesSummary$1(this, null), 3, null);
        }

        @Override // com.moneyfarm.sections.recommendationReview.ReviewRecommendationDelegate
        public void submitReview() {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$submitReview$1(this, null), 3, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object getRiskLevelViewHolderModel$default(RecommendationReviewViewModel recommendationReviewViewModel, List list, int i, RecommendationReviewPortfolioModelEntity recommendationReviewPortfolioModelEntity, Continuation continuation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = CollectionsKt.emptyList();
            }
            if ((i2 & 2) != 0) {
                i = -1;
            }
            return recommendationReviewViewModel.getRiskLevelViewHolderModel(list, i, recommendationReviewPortfolioModelEntity, continuation);
        }

        public final Object getRiskLevelViewHolderModel(List<StubPortfolioModel> list, int i, RecommendationReviewPortfolioModelEntity recommendationReviewPortfolioModelEntity, Continuation<? super RecommendationReviewUiState.RiskLevel> continuation) {
            return onRecommendationReviewState(new RecommendationReviewViewModel$getRiskLevelViewHolderModel$2(recommendationReviewPortfolioModelEntity, this, list, i, null), continuation);
        }

        public final TimeHorizonEntity getSelectedTimeHorizon(RecommendationReviewState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state.getProduct() == ProductEntity.SIPPDiscretionary) {
                return state.getSelectedTimeHorizon();
            }
            for (TimeHorizonEntity timeHorizonEntity : state.getSupportedTimeHorizonYears()) {
                IntRange yearRange = timeHorizonEntity.getYearRange();
                int first = yearRange.getFirst();
                int last = yearRange.getLast();
                int selectedTimeHorizonYears = state.getSelectedTimeHorizonYears();
                if (first <= selectedTimeHorizonYears && selectedTimeHorizonYears <= last) {
                    return timeHorizonEntity;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        public final void onSuccess(String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$onSuccess$1(this, portfolioId, null), 3, null);
        }

        public final void generateSuitabilityReport() {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$generateSuitabilityReport$1(this, null), 3, null);
        }

        public final void getSuitabilityReportPdf(String documentId) {
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecommendationReviewViewModel$getSuitabilityReportPdf$1(this, documentId, null), 3, null);
        }

        public final void resetSuitabilityReportPdfState() {
            this.mSuitabilityReportPdfFlow.setValue(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String label(InvestmentAllocationEntity investmentAllocationEntity) {
            String m15881x7bfbcd24;
            MfS.Companion companion = MfS.INSTANCE;
            int i = WhenMappings.$EnumSwitchMapping$1[investmentAllocationEntity.ordinal()];
            if (i == 1) {
                m15881x7bfbcd24 = MfSSmithersKey.INSTANCE.m15881x7bfbcd24();
            } else if (i == 2) {
                m15881x7bfbcd24 = MfSSmithersKey.INSTANCE.m15882x15829fcf();
            } else if (i == 3) {
                m15881x7bfbcd24 = MfSSmithersKey.INSTANCE.m15882x15829fcf();
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                m15881x7bfbcd24 = MfSSmithersKey.INSTANCE.m15882x15829fcf();
            }
            return companion.m12700smithersCeaDx_A(m15881x7bfbcd24, new MfSParam[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String label(InvestmentStyleEntity investmentStyleEntity) {
            String m15884getPortfolioRecommendationsInvestmentStyleValueCashJxLJQgU;
            MfS.Companion companion = MfS.INSTANCE;
            switch (WhenMappings.$EnumSwitchMapping$2[investmentStyleEntity.ordinal()]) {
                case 1:
                    m15884getPortfolioRecommendationsInvestmentStyleValueCashJxLJQgU = MfSSmithersKey.INSTANCE.m15884getPortfolioRecommendationsInvestmentStyleValueCashJxLJQgU();
                    break;
                case 2:
                    m15884getPortfolioRecommendationsInvestmentStyleValueCashJxLJQgU = MfSSmithersKey.INSTANCE.m15885getPortfolioRecommendationsInvestmentStyleValueClassicJxLJQgU();
                    break;
                case 3:
                    m15884getPortfolioRecommendationsInvestmentStyleValueCashJxLJQgU = MfSSmithersKey.INSTANCE.m15886getPortfolioRecommendationsInvestmentStyleValueEsgJxLJQgU();
                    break;
                case 4:
                    m15884getPortfolioRecommendationsInvestmentStyleValueCashJxLJQgU = MfSSmithersKey.INSTANCE.m15885getPortfolioRecommendationsInvestmentStyleValueClassicJxLJQgU();
                    break;
                case 5:
                    m15884getPortfolioRecommendationsInvestmentStyleValueCashJxLJQgU = MfSSmithersKey.INSTANCE.m15885getPortfolioRecommendationsInvestmentStyleValueClassicJxLJQgU();
                    break;
                case 6:
                    m15884getPortfolioRecommendationsInvestmentStyleValueCashJxLJQgU = MfSSmithersKey.INSTANCE.m15885getPortfolioRecommendationsInvestmentStyleValueClassicJxLJQgU();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return companion.m12700smithersCeaDx_A(m15884getPortfolioRecommendationsInvestmentStyleValueCashJxLJQgU, new MfSParam[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String label(TimeHorizonEntity timeHorizonEntity) {
            if (timeHorizonEntity instanceof TimeHorizonEntity.Short) {
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15958getPortfolioRecommendationsTimeHorizonValueShortJxLJQgU(), new MfSParam[0]);
            }
            if (timeHorizonEntity instanceof TimeHorizonEntity.Medium) {
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15957getPortfolioRecommendationsTimeHorizonValueMediumJxLJQgU(), new MfSParam[0]);
            }
            if (timeHorizonEntity instanceof TimeHorizonEntity.Long) {
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15956getPortfolioRecommendationsTimeHorizonValueLongJxLJQgU(), new MfSParam[0]);
            }
            if (timeHorizonEntity instanceof TimeHorizonEntity.VeryLong) {
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15959getPortfolioRecommendationsTimeHorizonValueVeryLongJxLJQgU(), new MfSParam[0]);
            }
            if (timeHorizonEntity instanceof TimeHorizonEntity.Undefined) {
                return "";
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String riskLevelLabel(int level) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15952getPortfolioRecommendationsRiskLevelValueJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Level.INSTANCE, level));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String riskLevelLabel(int level, int maxLevel) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15868getPortfolioRecommendationsCurrentRiskLevelValueJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Level.INSTANCE, level), new MfSParam((MfSParam.Key) MfSParam.Key.Total.INSTANCE, maxLevel));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String themeLabel(String themeId) {
            return MfS.INSTANCE.smithers("thematics.theme." + themeId + ".name", new MfSParam[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set<String> deprecatedSatellites() {
            Set<String> deprecatedSatellites;
            RecommendationReviewState recommendationReviewState = this.mRecommendationsReviewState;
            if (recommendationReviewState == null || (deprecatedSatellites = recommendationReviewState.getDeprecatedSatellites()) == null || deprecatedSatellites.isEmpty()) {
                return null;
            }
            return deprecatedSatellites;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<Pair<AlertStyle, String>> themesAlerts() {
            List createListBuilder = CollectionsKt.createListBuilder();
            RecommendationReviewState recommendationReviewState = this.mRecommendationsReviewState;
            if (recommendationReviewState != null) {
                if (!recommendationReviewState.isSelectedPortfolioSuitableForThematics()) {
                    createListBuilder.add(TuplesKt.to(AlertStyle.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15941getPortfolioRecommendationsReviewThemesInfoJxLJQgU(), new MfSParam[0])));
                } else {
                    Set<String> deprecatedSatellites = deprecatedSatellites();
                    if (deprecatedSatellites != null) {
                        createListBuilder.add(TuplesKt.to(AlertStyle.Warning.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15940getPortfolioRecommendationsReviewThemesDeprecationsJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.ThemesCount.INSTANCE, deprecatedSatellites.size()), new MfSParam(MfSParam.Key.ThemesLabel.INSTANCE, CollectionsKt.joinToString$default(deprecatedSatellites, null, null, null, 0, null, new Function1() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                CharSequence themesAlerts$lambda$24$lambda$23$lambda$22$lambda$21;
                                themesAlerts$lambda$24$lambda$23$lambda$22$lambda$21 = RecommendationReviewViewModel.themesAlerts$lambda$24$lambda$23$lambda$22$lambda$21(RecommendationReviewViewModel.this, (String) obj);
                                return themesAlerts$lambda$24$lambda$23$lambda$22$lambda$21;
                            }
                        }, 31, null)))));
                    }
                }
            }
            return CollectionsKt.build(createListBuilder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence themesAlerts$lambda$24$lambda$23$lambda$22$lambda$21(RecommendationReviewViewModel recommendationReviewViewModel, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return recommendationReviewViewModel.themeLabel(it);
        }

        public final StubPortfolioModel toStubModel(PortfolioRecommendationsEntity.AvailablePortfolio availablePortfolio, InvestmentAllocationEntity investmentAllocation) {
            String m12700smithersCeaDx_A;
            StubPortfolioModel.Appearance appearance;
            Intrinsics.checkNotNullParameter(availablePortfolio, "<this>");
            Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
            int riskLevel = availablePortfolio.getRiskLevel();
            int i = WhenMappings.$EnumSwitchMapping$1[investmentAllocation.ordinal()];
            if (i == 1) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15933getPortfolioRecommendationsReviewRiskLevelOptionFixedJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Level.INSTANCE, availablePortfolio.getRiskLevel()));
            } else if (i == 2) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15934getPortfolioRecommendationsReviewRiskLevelOptionManagedJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Level.INSTANCE, availablePortfolio.getRiskLevel()));
            } else if (i == 3) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15934getPortfolioRecommendationsReviewRiskLevelOptionManagedJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Level.INSTANCE, availablePortfolio.getRiskLevel()));
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15934getPortfolioRecommendationsReviewRiskLevelOptionManagedJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Level.INSTANCE, availablePortfolio.getRiskLevel()));
            }
            switch (WhenMappings.$EnumSwitchMapping$3[availablePortfolio.getStatus().ordinal()]) {
                case 1:
                    appearance = StubPortfolioModel.Appearance.NotRecommended;
                    break;
                case 2:
                    appearance = StubPortfolioModel.Appearance.LowRisk;
                    break;
                case 3:
                    appearance = StubPortfolioModel.Appearance.Recommended;
                    break;
                case 4:
                    appearance = StubPortfolioModel.Appearance.HighRisk;
                    break;
                case 5:
                    appearance = StubPortfolioModel.Appearance.Disabled;
                    break;
                case 6:
                    appearance = StubPortfolioModel.Appearance.Disabled;
                    break;
                case 7:
                    appearance = StubPortfolioModel.Appearance.Disabled;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return new StubPortfolioModel(riskLevel, m12700smithersCeaDx_A, appearance);
        }
    }
