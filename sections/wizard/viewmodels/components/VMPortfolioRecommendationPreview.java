package com.moneyfarm.sections.wizard.viewmodels.components;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.adjust.sdk.Constants;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.legacy.IbbotsonInfo;
import com.moneyfarm.data.legacy.PerformanceHistory;
import com.moneyfarm.data.legacy.WizardAction;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.mappers.portfolio.AssetClassPublicIdMapper;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.ProductMapper;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.p002enum.PortfolioManagementType;
import com.moneyfarm.data.p002enum.PortfolioRisk;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.data.publicApi.Portfolio;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.entities.packages.PackageEntity;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioAssetClassEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.domain.entities.portfolio.PortfolioComponentEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioInstrumentEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.ModelPortfolioComponentsEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsCostsAndChargesEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsSustainabilityEntity;
import com.moneyfarm.domain.repository.PackagesRepository;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.packages.PackagesViewModel;
import com.moneyfarm.sections.thematics.flow.mappers.UIThemeMapper;
import com.moneyfarm.sections.thematics.models.Theme;
import com.moneyfarm.sections.thematics.models.ThemeType;
import com.moneyfarm.sections.thematics.models.UITheme;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.components.portfolioPreview.models.CostsAndChargesUiState;
import com.moneyfarm.sections.wizard.components.portfolioPreview.utils.CostsAndChargesWrapperKt;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u009c\u00012\u00020\u0001:\b\u009c\u0001\u009d\u0001\u009e\u0001\u009f\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010]\u001a\u00020^2\b\u0010_\u001a\u0004\u0018\u00010`H\u0016J\b\u0010a\u001a\u00020^H\u0016J\n\u0010b\u001a\u0004\u0018\u00010cH\u0016J\n\u0010d\u001a\u0004\u0018\u00010`H\u0016J\f\u0010e\u001a\b\u0012\u0004\u0012\u00020f03J\b\u0010g\u001a\u0004\u0018\u00010\u0003J\b\u0010h\u001a\u00020^H\u0016J\n\u0010i\u001a\u0004\u0018\u00010\u0003H\u0007J\u0012\u0010j\u001a\u00020^2\b\u0010k\u001a\u0004\u0018\u00010\u0003H\u0007J\u001a\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030m2\u0006\u0010n\u001a\u00020fJ\u000f\u0010o\u001a\u0004\u0018\u00010pH\u0002¢\u0006\u0002\u0010qJ\n\u0010r\u001a\u0004\u0018\u00010sH\u0002J\f\u0010t\u001a\b\u0012\u0004\u0012\u00020u03J\b\u0010w\u001a\u00020\u0003H\u0002J\b\u0010x\u001a\u00020^H\u0002J\b\u0010y\u001a\u00020zH\u0007J\u0006\u0010{\u001a\u00020^J\b\u0010|\u001a\u00020^H\u0007J\b\u0010}\u001a\u00020^H\u0007J\u0014\u0010~\u001a\u0004\u0018\u00010\u00032\b\u0010\u007f\u001a\u0004\u0018\u00010<H\u0007J\t\u0010\u0080\u0001\u001a\u00020\u0003H\u0007J\u0007\u0010\u0081\u0001\u001a\u00020^J\u0007\u0010\u0082\u0001\u001a\u00020^J\u0007\u0010\u0083\u0001\u001a\u00020^J\u0011\u0010\u0084\u0001\u001a\u00020^2\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001J)\u0010\u0087\u0001\u001a\u0004\u0018\u00010O*\u00030\u0088\u00012\u0007\u0010\u0089\u0001\u001a\u00020\u00032\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020^0\u008b\u0001H\u0002JA\u0010\u008c\u0001\u001a\u0004\u0018\u00010`*\u0005\u0018\u00010\u008d\u00012\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\b\u0010\u0090\u0001\u001a\u00030\u0091\u00012\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u0094\u000103H\u0007J\f\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0096\u0001H\u0002J\u000e\u0010\u0097\u0001\u001a\u00030\u0098\u0001*\u00020sH\u0002J\u000e\u0010\u0099\u0001\u001a\u00030\u0098\u0001*\u00020sH\u0002J\u000e\u0010\u009a\u0001\u001a\u00030\u0098\u0001*\u00020sH\u0002J\u000e\u0010\u009b\u0001\u001a\u00030\u0098\u0001*\u00020sH\u0002R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\u00020/X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R,\u00102\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R,\u0010;\u001a\n\u0012\u0004\u0012\u00020<\u0018\u0001038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b=\u00106\u001a\u0004\b>\u00108\"\u0004\b?\u0010:R&\u0010@\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bB\u00106\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0K¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0016\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0K¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010MR\u0016\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0K¢\u0006\b\n\u0000\u001a\u0004\bU\u0010MR\u0014\u0010V\u001a\b\u0012\u0004\u0012\u00020X0WX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0Z¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u000e\u0010v\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 \u0001"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "investmentAllocationMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "recommendationRepository", "Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;", "packagesRepository", "Lcom/moneyfarm/domain/repository/PackagesRepository;", "getStaticFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "productMapper", "Lcom/moneyfarm/data/mappers/product/ProductMapper;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;Lcom/moneyfarm/domain/repository/PackagesRepository;Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/data/mappers/product/ProductMapper;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "getRecommendationRepository", "()Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;", "getPackagesRepository", "()Lcom/moneyfarm/domain/repository/PackagesRepository;", "getGetStaticFeesUseCase", "()Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "getProductMapper", "()Lcom/moneyfarm/data/mappers/product/ProductMapper;", "getTrackers", "()Lcom/moneyfarm/core/facilities/tracking/Trackers;", "mUIThemeMapper", "Lcom/moneyfarm/sections/thematics/flow/mappers/UIThemeMapper;", "scaleIbbotsonEntries", "", "getScaleIbbotsonEntries", "()Z", "sustainabilityStatuses", "", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsSustainabilityEntity;", "getSustainabilityStatuses$annotations", "()V", "getSustainabilityStatuses", "()Ljava/util/List;", "setSustainabilityStatuses", "(Ljava/util/List;)V", "costsAndCharges", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item;", "getCostsAndCharges$annotations", "getCostsAndCharges", "setCostsAndCharges", "staticFees", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "getStaticFees$annotations", "getStaticFees", "()Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "setStaticFees", "(Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;)V", "_costsAndChargesUiDataFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState;", "costsAndChargesUiDataFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getCostsAndChargesUiDataFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_packagesUiStateFlow", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$PackagesUiState;", "packagesUiStateFlow", "getPackagesUiStateFlow", "_supportStateFlow", "Lcom/moneyfarm/sections/dashboard/shared/models/ActionCardRow;", "supportStateFlow", "getSupportStateFlow", "appRouterNavigationChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/router/AppRoute;", "appRouterNavigationFlow", "Lkotlinx/coroutines/flow/Flow;", "getAppRouterNavigationFlow", "()Lkotlinx/coroutines/flow/Flow;", "selectState", "", "portfolioPreviewState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "setup", "getPortfolioType", "Lcom/moneyfarm/data/enum/PortfolioType;", "getPreselectedState", "getAlternativeProducts", "Lcom/moneyfarm/data/publicApi/Product;", "getChangeProductActionId", "onClearStorage", "getModelPortfolioId", "setModelPortfolioId", "modelId", "getProductLabels", "Lkotlin/Pair;", "product", "getRetirementYear", "", "()Ljava/lang/Integer;", "getIllustrationData", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData;", "getPortfolioModels", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$PortfolioModelParam;", "isThematicCreatePortfolioMpoEnabled", "getRecommendationId", "getRecommendations", "getSustainability", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$SustainabilityUiState;", "fetchCostsAndCharges", "emitCostsAndChargesError", "emitCostsAndCharges", "getMoreInfoOtherFees", "productTransactionCost", "getMoreInfoTotalFees", "selectCostsAndCharges", "trackCostsAndCharges", "fetchPackages", "fetchConsultant", "context", "Landroid/content/Context;", "toUiState", "Lcom/moneyfarm/domain/entities/packages/PackageEntity;", "sectionTitle", "onClick", "Lkotlin/Function0;", "map", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "portfolioRisk", "Lcom/moneyfarm/data/enum/PortfolioRisk;", "expectedPerformances", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;", "covipRiskComparison", "availableThemes", "Lcom/moneyfarm/sections/thematics/models/Theme;", "getSippIllustration", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState$SippIllustration;", "getRealContributionsToDate", "Ljava/math/BigDecimal;", "getPensionWorth", "getTaxFree", "getAnnuityIncomeWithPCLS", "Companion", "PackagesUiState", "PortfolioModelParam", "IllustrationData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMPortfolioRecommendationPreview extends VMPortfolioPreview {
    private static final String WIZARD_PARAM_ALTERNATIVE_PRODUCTS_KEY = "alternativeProducts";
    private static final String WIZARD_PARAM_CHANGE_PRODUCT_ACTION_ID_KEY = "changeProductActionId";
    private static final String WIZARD_PARAM_ILLUSTRATION_DATA_KEY = "illustrationData";
    private static final String WIZARD_PARAM_MODEL_PORTFOLIO_ID_KEY = "modelPortfolioId";
    private static final String WIZARD_PARAM_PORTFOLIO_MODELS_KEY = "portfolioModels";
    private static final String WIZARD_PARAM_RECOMMENDATION_ID_KEY = "recommendationId";
    private static final String WIZARD_PARAM_RETIREMENT_YEAR_KEY = "retirementYear";
    private final MutableStateFlow<CostsAndChargesUiState> _costsAndChargesUiDataFlow;
    private final MutableStateFlow<PackagesUiState> _packagesUiStateFlow;
    private final MutableStateFlow<ActionCardRow> _supportStateFlow;
    private final AppRouter appRouter;
    private final Channel<AppRoute> appRouterNavigationChannel;
    private final Flow<AppRoute> appRouterNavigationFlow;
    private List<PortfolioRecommendationsCostsAndChargesEntity.Item> costsAndCharges;
    private final StateFlow<CostsAndChargesUiState> costsAndChargesUiDataFlow;
    private final GetStaticFeesUseCase getStaticFeesUseCase;
    private final boolean isThematicCreatePortfolioMpoEnabled;
    private final UIThemeMapper mUIThemeMapper;
    private final PackagesRepository packagesRepository;
    private final StateFlow<PackagesUiState> packagesUiStateFlow;
    private final ProductMapper productMapper;
    private final PortfolioRecommendationRepository recommendationRepository;
    private final boolean scaleIbbotsonEntries;
    private StaticFeesEntity staticFees;
    private final StateFlow<ActionCardRow> supportStateFlow;
    private List<PortfolioRecommendationsSustainabilityEntity> sustainabilityStatuses;
    private final Trackers trackers;
    private final UserDataSource userDataSource;
    public static final int $stable = 8;
    private static final Set<Portfolio.Suitability> suitableStatuses = SetsKt.setOf((Object[]) new Portfolio.Suitability[]{Portfolio.Suitability.SuitableLowerRisk, Portfolio.Suitability.SuitableRecommendedRisk, Portfolio.Suitability.SuitableHigherRisk});

    /* compiled from: VMPortfolioRecommendationPreview.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[Product.values().length];
            try {
                iArr[Product.GiaAdvisory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Product.GiaDiscretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Product.GiaExecutionOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Product.IsaDiscretionary.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Product.IsaExecutionOnly.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Product.JisaDiscretionary.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Product.PipDiscretionary.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Product.SIPPDiscretionary.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Product.LifeInsuranceDiscretionary.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Product.SIPPDiscretionaryV2.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Product.SIPPDiscretionaryV2FAD.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Product.GiaAdviceAndExecution.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Product.IsaCash.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PortfolioRisk.values().length];
            try {
                iArr2[PortfolioRisk.Low.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[PortfolioRisk.Medium.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[PortfolioRisk.High.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InvestmentStyle.values().length];
            try {
                iArr3[InvestmentStyle.Classic.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[InvestmentStyle.ESG.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[PackageType.values().length];
            try {
                iArr4[PackageType.Core.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[PackageType.Premium.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[PackageType.Private.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[PackageType.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public static /* synthetic */ void getCostsAndCharges$annotations() {
    }

    public static /* synthetic */ void getStaticFees$annotations() {
    }

    public static /* synthetic */ void getSustainabilityStatuses$annotations() {
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    public final PortfolioRecommendationRepository getRecommendationRepository() {
        return this.recommendationRepository;
    }

    public final PackagesRepository getPackagesRepository() {
        return this.packagesRepository;
    }

    public final GetStaticFeesUseCase getGetStaticFeesUseCase() {
        return this.getStaticFeesUseCase;
    }

    public final AppRouter getAppRouter() {
        return this.appRouter;
    }

    public final ProductMapper getProductMapper() {
        return this.productMapper;
    }

    public final Trackers getTrackers() {
        return this.trackers;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioRecommendationPreview(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, Datamanager datamanager, InvestmentAllocationMapper investmentAllocationMapper, UserDataSource userDataSource, PortfolioRecommendationRepository recommendationRepository, PackagesRepository packagesRepository, GetStaticFeesUseCase getStaticFeesUseCase, AppRouter appRouter, ProductMapper productMapper, Trackers trackers) {
        super(keyPrefix, wizardFlowInfo, component, manager, datamanager, investmentAllocationMapper);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(investmentAllocationMapper, "investmentAllocationMapper");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(recommendationRepository, "recommendationRepository");
        Intrinsics.checkNotNullParameter(packagesRepository, "packagesRepository");
        Intrinsics.checkNotNullParameter(getStaticFeesUseCase, "getStaticFeesUseCase");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(productMapper, "productMapper");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.userDataSource = userDataSource;
        this.recommendationRepository = recommendationRepository;
        this.packagesRepository = packagesRepository;
        this.getStaticFeesUseCase = getStaticFeesUseCase;
        this.appRouter = appRouter;
        this.productMapper = productMapper;
        this.trackers = trackers;
        this.mUIThemeMapper = new UIThemeMapper();
        MutableStateFlow<CostsAndChargesUiState> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._costsAndChargesUiDataFlow = MutableStateFlow;
        this.costsAndChargesUiDataFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<PackagesUiState> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._packagesUiStateFlow = MutableStateFlow2;
        this.packagesUiStateFlow = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<ActionCardRow> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._supportStateFlow = MutableStateFlow3;
        this.supportStateFlow = FlowKt.asStateFlow(MutableStateFlow3);
        Channel<AppRoute> Channel$default = ChannelKt.Channel$default(0, null, null, 6, null);
        this.appRouterNavigationChannel = Channel$default;
        this.appRouterNavigationFlow = FlowKt.receiveAsFlow(Channel$default);
        this.isThematicCreatePortfolioMpoEnabled = FeatureProviders.INSTANCE.isEnabled(new Feature.ThematicCreatePortfolioMpo());
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview
    public boolean getScaleIbbotsonEntries() {
        return this.scaleIbbotsonEntries;
    }

    public final List<PortfolioRecommendationsSustainabilityEntity> getSustainabilityStatuses() {
        return this.sustainabilityStatuses;
    }

    public final void setSustainabilityStatuses(List<PortfolioRecommendationsSustainabilityEntity> list) {
        this.sustainabilityStatuses = list;
    }

    public final List<PortfolioRecommendationsCostsAndChargesEntity.Item> getCostsAndCharges() {
        return this.costsAndCharges;
    }

    public final void setCostsAndCharges(List<PortfolioRecommendationsCostsAndChargesEntity.Item> list) {
        this.costsAndCharges = list;
    }

    public final StaticFeesEntity getStaticFees() {
        return this.staticFees;
    }

    public final void setStaticFees(StaticFeesEntity staticFeesEntity) {
        this.staticFees = staticFeesEntity;
    }

    public final StateFlow<CostsAndChargesUiState> getCostsAndChargesUiDataFlow() {
        return this.costsAndChargesUiDataFlow;
    }

    public final StateFlow<PackagesUiState> getPackagesUiStateFlow() {
        return this.packagesUiStateFlow;
    }

    public final StateFlow<ActionCardRow> getSupportStateFlow() {
        return this.supportStateFlow;
    }

    public final Flow<AppRoute> getAppRouterNavigationFlow() {
        return this.appRouterNavigationFlow;
    }

    /* compiled from: VMPortfolioRecommendationPreview.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$PackagesUiState;", "", "sectionTitle", "", "title", "subtitle", "iconRes", "", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V", "getSectionTitle", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getIconRes", "()I", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class PackagesUiState {
        public static final int $stable = 0;
        private final int iconRes;
        private final Function0<Unit> onClick;
        private final String sectionTitle;
        private final String subtitle;
        private final String title;

        public static /* synthetic */ PackagesUiState copy$default(PackagesUiState packagesUiState, String str, String str2, String str3, int i, Function0 function0, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = packagesUiState.sectionTitle;
            }
            if ((i2 & 2) != 0) {
                str2 = packagesUiState.title;
            }
            if ((i2 & 4) != 0) {
                str3 = packagesUiState.subtitle;
            }
            if ((i2 & 8) != 0) {
                i = packagesUiState.iconRes;
            }
            if ((i2 & 16) != 0) {
                function0 = packagesUiState.onClick;
            }
            Function0 function02 = function0;
            String str4 = str3;
            return packagesUiState.copy(str, str2, str4, i, function02);
        }

        /* renamed from: component1, reason: from getter */
        public final String getSectionTitle() {
            return this.sectionTitle;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component4, reason: from getter */
        public final int getIconRes() {
            return this.iconRes;
        }

        public final Function0<Unit> component5() {
            return this.onClick;
        }

        public final PackagesUiState copy(String sectionTitle, String title, String subtitle, int iconRes, Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            return new PackagesUiState(sectionTitle, title, subtitle, iconRes, onClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackagesUiState)) {
                return false;
            }
            PackagesUiState packagesUiState = (PackagesUiState) other;
            return Intrinsics.areEqual(this.sectionTitle, packagesUiState.sectionTitle) && Intrinsics.areEqual(this.title, packagesUiState.title) && Intrinsics.areEqual(this.subtitle, packagesUiState.subtitle) && this.iconRes == packagesUiState.iconRes && Intrinsics.areEqual(this.onClick, packagesUiState.onClick);
        }

        public int hashCode() {
            return (((((((this.sectionTitle.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + Integer.hashCode(this.iconRes)) * 31) + this.onClick.hashCode();
        }

        public String toString() {
            return "PackagesUiState(sectionTitle=" + this.sectionTitle + ", title=" + this.title + ", subtitle=" + this.subtitle + ", iconRes=" + this.iconRes + ", onClick=" + this.onClick + ")";
        }

        public PackagesUiState(String sectionTitle, String title, String subtitle, int i, Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.sectionTitle = sectionTitle;
            this.title = title;
            this.subtitle = subtitle;
            this.iconRes = i;
            this.onClick = onClick;
        }

        public final int getIconRes() {
            return this.iconRes;
        }

        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }

        public final String getSectionTitle() {
            return this.sectionTitle;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: VMPortfolioRecommendationPreview.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\nHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$PortfolioModelParam;", "", VMPortfolioRecommendationPreview.WIZARD_PARAM_MODEL_PORTFOLIO_ID_KEY, "", "status", "Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;", "covipRiskComparison", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModelPortfolioId$annotations", "()V", "getModelPortfolioId", "()Ljava/lang/String;", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;", "getCovipRiskComparison$annotations", "getCovipRiskComparison", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes11.dex */
    public static final /* data */ class PortfolioModelParam {
        public static final int $stable = 0;

        @SerializedName("covipRiskComparison")
        private final String covipRiskComparison;

        @SerializedName(VMPortfolioRecommendationPreview.WIZARD_PARAM_MODEL_PORTFOLIO_ID_KEY)
        private final String modelPortfolioId;

        @SerializedName("status")
        private final Portfolio.Suitability status;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$PortfolioModelParam$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = VMPortfolioRecommendationPreview.PortfolioModelParam._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.Portfolio.Suitability", Portfolio.Suitability.values(), new String[]{"unsuitable-conservative", "suitable-conservative", "suitable-lower-risk", "suitable-recommended-risk", "suitable-higher-risk", "suitable-aggressive", "unsuitable-aggressive"}, new Annotation[][]{null, null, null, null, null, null, null}, null);
        }

        public static /* synthetic */ PortfolioModelParam copy$default(PortfolioModelParam portfolioModelParam, String str, Portfolio.Suitability suitability, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = portfolioModelParam.modelPortfolioId;
            }
            if ((i & 2) != 0) {
                suitability = portfolioModelParam.status;
            }
            if ((i & 4) != 0) {
                str2 = portfolioModelParam.covipRiskComparison;
            }
            return portfolioModelParam.copy(str, suitability, str2);
        }

        @SerialName("covipRiskComparison")
        public static /* synthetic */ void getCovipRiskComparison$annotations() {
        }

        @SerialName(VMPortfolioRecommendationPreview.WIZARD_PARAM_MODEL_PORTFOLIO_ID_KEY)
        public static /* synthetic */ void getModelPortfolioId$annotations() {
        }

        @SerialName("status")
        public static /* synthetic */ void getStatus$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final Portfolio.Suitability getStatus() {
            return this.status;
        }

        /* renamed from: component3, reason: from getter */
        public final String getCovipRiskComparison() {
            return this.covipRiskComparison;
        }

        public final PortfolioModelParam copy(String modelPortfolioId, Portfolio.Suitability status, String covipRiskComparison) {
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(status, "status");
            return new PortfolioModelParam(modelPortfolioId, status, covipRiskComparison);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PortfolioModelParam)) {
                return false;
            }
            PortfolioModelParam portfolioModelParam = (PortfolioModelParam) other;
            return Intrinsics.areEqual(this.modelPortfolioId, portfolioModelParam.modelPortfolioId) && this.status == portfolioModelParam.status && Intrinsics.areEqual(this.covipRiskComparison, portfolioModelParam.covipRiskComparison);
        }

        public int hashCode() {
            int hashCode = ((this.modelPortfolioId.hashCode() * 31) + this.status.hashCode()) * 31;
            String str = this.covipRiskComparison;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "PortfolioModelParam(modelPortfolioId=" + this.modelPortfolioId + ", status=" + this.status + ", covipRiskComparison=" + this.covipRiskComparison + ")";
        }

        /* compiled from: VMPortfolioRecommendationPreview.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$PortfolioModelParam$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$PortfolioModelParam;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<PortfolioModelParam> serializer() {
                return VMPortfolioRecommendationPreview$PortfolioModelParam$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ PortfolioModelParam(int i, String str, Portfolio.Suitability suitability, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, VMPortfolioRecommendationPreview$PortfolioModelParam$$serializer.INSTANCE.getDescriptor());
            }
            this.modelPortfolioId = str;
            this.status = suitability;
            this.covipRiskComparison = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(PortfolioModelParam self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.modelPortfolioId);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.status);
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.covipRiskComparison);
        }

        public PortfolioModelParam(String modelPortfolioId, Portfolio.Suitability status, String str) {
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(status, "status");
            this.modelPortfolioId = modelPortfolioId;
            this.status = status;
            this.covipRiskComparison = str;
        }

        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final Portfolio.Suitability getStatus() {
            return this.status;
        }

        public final String getCovipRiskComparison() {
            return this.covipRiskComparison;
        }
    }

    /* compiled from: VMPortfolioRecommendationPreview.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0004&'()B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J#\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\nHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData;", "", "annualOutcomesContributions", "", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$AnnualOutcomesContribution;", "mediumProjectedBenefitsAtRetirement", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement;", "<init>", "(Ljava/util/List;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAnnualOutcomesContributions$annotations", "()V", "getAnnualOutcomesContributions", "()Ljava/util/List;", "getMediumProjectedBenefitsAtRetirement$annotations", "getMediumProjectedBenefitsAtRetirement", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "AnnualOutcomesContribution", "MediumProjectedBenefitsAtRetirement", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes11.dex */
    public static final /* data */ class IllustrationData {

        @SerializedName("annualOutcomesContributions")
        private final List<AnnualOutcomesContribution> annualOutcomesContributions;

        @SerializedName("mediumProjectedBenefitsAtRetirement")
        private final MediumProjectedBenefitsAtRetirement mediumProjectedBenefitsAtRetirement;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$IllustrationData$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = VMPortfolioRecommendationPreview.IllustrationData._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(VMPortfolioRecommendationPreview$IllustrationData$AnnualOutcomesContribution$$serializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IllustrationData copy$default(IllustrationData illustrationData, List list, MediumProjectedBenefitsAtRetirement mediumProjectedBenefitsAtRetirement, int i, Object obj) {
            if ((i & 1) != 0) {
                list = illustrationData.annualOutcomesContributions;
            }
            if ((i & 2) != 0) {
                mediumProjectedBenefitsAtRetirement = illustrationData.mediumProjectedBenefitsAtRetirement;
            }
            return illustrationData.copy(list, mediumProjectedBenefitsAtRetirement);
        }

        @SerialName("annualOutcomesContributions")
        public static /* synthetic */ void getAnnualOutcomesContributions$annotations() {
        }

        @SerialName("mediumProjectedBenefitsAtRetirement")
        public static /* synthetic */ void getMediumProjectedBenefitsAtRetirement$annotations() {
        }

        public final List<AnnualOutcomesContribution> component1() {
            return this.annualOutcomesContributions;
        }

        /* renamed from: component2, reason: from getter */
        public final MediumProjectedBenefitsAtRetirement getMediumProjectedBenefitsAtRetirement() {
            return this.mediumProjectedBenefitsAtRetirement;
        }

        public final IllustrationData copy(List<AnnualOutcomesContribution> annualOutcomesContributions, MediumProjectedBenefitsAtRetirement mediumProjectedBenefitsAtRetirement) {
            Intrinsics.checkNotNullParameter(annualOutcomesContributions, "annualOutcomesContributions");
            Intrinsics.checkNotNullParameter(mediumProjectedBenefitsAtRetirement, "mediumProjectedBenefitsAtRetirement");
            return new IllustrationData(annualOutcomesContributions, mediumProjectedBenefitsAtRetirement);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IllustrationData)) {
                return false;
            }
            IllustrationData illustrationData = (IllustrationData) other;
            return Intrinsics.areEqual(this.annualOutcomesContributions, illustrationData.annualOutcomesContributions) && Intrinsics.areEqual(this.mediumProjectedBenefitsAtRetirement, illustrationData.mediumProjectedBenefitsAtRetirement);
        }

        public int hashCode() {
            return (this.annualOutcomesContributions.hashCode() * 31) + this.mediumProjectedBenefitsAtRetirement.hashCode();
        }

        public String toString() {
            return "IllustrationData(annualOutcomesContributions=" + this.annualOutcomesContributions + ", mediumProjectedBenefitsAtRetirement=" + this.mediumProjectedBenefitsAtRetirement + ")";
        }

        /* compiled from: VMPortfolioRecommendationPreview.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<IllustrationData> serializer() {
                return VMPortfolioRecommendationPreview$IllustrationData$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ IllustrationData(int i, List list, MediumProjectedBenefitsAtRetirement mediumProjectedBenefitsAtRetirement, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, VMPortfolioRecommendationPreview$IllustrationData$$serializer.INSTANCE.getDescriptor());
            }
            this.annualOutcomesContributions = list;
            this.mediumProjectedBenefitsAtRetirement = mediumProjectedBenefitsAtRetirement;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(IllustrationData self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.annualOutcomesContributions);
            output.encodeSerializableElement(serialDesc, 1, VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$serializer.INSTANCE, self.mediumProjectedBenefitsAtRetirement);
        }

        public IllustrationData(List<AnnualOutcomesContribution> annualOutcomesContributions, MediumProjectedBenefitsAtRetirement mediumProjectedBenefitsAtRetirement) {
            Intrinsics.checkNotNullParameter(annualOutcomesContributions, "annualOutcomesContributions");
            Intrinsics.checkNotNullParameter(mediumProjectedBenefitsAtRetirement, "mediumProjectedBenefitsAtRetirement");
            this.annualOutcomesContributions = annualOutcomesContributions;
            this.mediumProjectedBenefitsAtRetirement = mediumProjectedBenefitsAtRetirement;
        }

        public final List<AnnualOutcomesContribution> getAnnualOutcomesContributions() {
            return this.annualOutcomesContributions;
        }

        public final MediumProjectedBenefitsAtRetirement getMediumProjectedBenefitsAtRetirement() {
            return this.mediumProjectedBenefitsAtRetirement;
        }

        /* compiled from: VMPortfolioRecommendationPreview.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$AnnualOutcomesContribution;", "", "realContributionsToDate", "", "year", "", "<init>", "(Ljava/lang/Number;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Number;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRealContributionsToDate$annotations", "()V", "getRealContributionsToDate", "()Ljava/lang/Number;", "getYear$annotations", "getYear", "()I", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes11.dex */
        public static final /* data */ class AnnualOutcomesContribution {

            @SerializedName("realContributionsToDate")
            private final Number realContributionsToDate;

            @SerializedName("year")
            private final int year;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            public static final int $stable = 8;
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$IllustrationData$AnnualOutcomesContribution$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_;
                    _childSerializers$_anonymous_ = VMPortfolioRecommendationPreview.IllustrationData.AnnualOutcomesContribution._childSerializers$_anonymous_();
                    return _childSerializers$_anonymous_;
                }
            }), null};

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
            }

            public static /* synthetic */ AnnualOutcomesContribution copy$default(AnnualOutcomesContribution annualOutcomesContribution, Number number, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    number = annualOutcomesContribution.realContributionsToDate;
                }
                if ((i2 & 2) != 0) {
                    i = annualOutcomesContribution.year;
                }
                return annualOutcomesContribution.copy(number, i);
            }

            @SerialName("realContributionsToDate")
            public static /* synthetic */ void getRealContributionsToDate$annotations() {
            }

            @SerialName("year")
            public static /* synthetic */ void getYear$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final Number getRealContributionsToDate() {
                return this.realContributionsToDate;
            }

            /* renamed from: component2, reason: from getter */
            public final int getYear() {
                return this.year;
            }

            public final AnnualOutcomesContribution copy(Number realContributionsToDate, int year) {
                Intrinsics.checkNotNullParameter(realContributionsToDate, "realContributionsToDate");
                return new AnnualOutcomesContribution(realContributionsToDate, year);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AnnualOutcomesContribution)) {
                    return false;
                }
                AnnualOutcomesContribution annualOutcomesContribution = (AnnualOutcomesContribution) other;
                return Intrinsics.areEqual(this.realContributionsToDate, annualOutcomesContribution.realContributionsToDate) && this.year == annualOutcomesContribution.year;
            }

            public int hashCode() {
                return (this.realContributionsToDate.hashCode() * 31) + Integer.hashCode(this.year);
            }

            public String toString() {
                return "AnnualOutcomesContribution(realContributionsToDate=" + this.realContributionsToDate + ", year=" + this.year + ")";
            }

            /* compiled from: VMPortfolioRecommendationPreview.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$AnnualOutcomesContribution$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$AnnualOutcomesContribution;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<AnnualOutcomesContribution> serializer() {
                    return VMPortfolioRecommendationPreview$IllustrationData$AnnualOutcomesContribution$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ AnnualOutcomesContribution(int i, Number number, int i2, SerializationConstructorMarker serializationConstructorMarker) {
                if (3 != (i & 3)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 3, VMPortfolioRecommendationPreview$IllustrationData$AnnualOutcomesContribution$$serializer.INSTANCE.getDescriptor());
                }
                this.realContributionsToDate = number;
                this.year = i2;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_playStoreRelease(AnnualOutcomesContribution self, CompositeEncoder output, SerialDescriptor serialDesc) {
                output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.realContributionsToDate);
                output.encodeIntElement(serialDesc, 1, self.year);
            }

            public AnnualOutcomesContribution(Number realContributionsToDate, int i) {
                Intrinsics.checkNotNullParameter(realContributionsToDate, "realContributionsToDate");
                this.realContributionsToDate = realContributionsToDate;
                this.year = i;
            }

            public final Number getRealContributionsToDate() {
                return this.realContributionsToDate;
            }

            public final int getYear() {
                return this.year;
            }
        }

        /* compiled from: VMPortfolioRecommendationPreview.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\tHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement;", "", "annuityIncomeWithPensionCommencementLumpSum", "", "pensionCommencementLumpSum", "totalAmount", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAnnuityIncomeWithPensionCommencementLumpSum$annotations", "()V", "getAnnuityIncomeWithPensionCommencementLumpSum", "()Ljava/lang/Number;", "getPensionCommencementLumpSum$annotations", "getPensionCommencementLumpSum", "getTotalAmount$annotations", "getTotalAmount", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes11.dex */
        public static final /* data */ class MediumProjectedBenefitsAtRetirement {

            @SerializedName("annuityIncomeWithPensionCommencementLumpSum")
            private final Number annuityIncomeWithPensionCommencementLumpSum;

            @SerializedName("pensionCommencementLumpSum")
            private final Number pensionCommencementLumpSum;

            @SerializedName("totalAmount")
            private final Number totalAmount;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            public static final int $stable = 8;
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_;
                    _childSerializers$_anonymous_ = VMPortfolioRecommendationPreview.IllustrationData.MediumProjectedBenefitsAtRetirement._childSerializers$_anonymous_();
                    return _childSerializers$_anonymous_;
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$0;
                    _childSerializers$_anonymous_$0 = VMPortfolioRecommendationPreview.IllustrationData.MediumProjectedBenefitsAtRetirement._childSerializers$_anonymous_$0();
                    return _childSerializers$_anonymous_$0;
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$1;
                    _childSerializers$_anonymous_$1 = VMPortfolioRecommendationPreview.IllustrationData.MediumProjectedBenefitsAtRetirement._childSerializers$_anonymous_$1();
                    return _childSerializers$_anonymous_$1;
                }
            })};

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
            }

            public static /* synthetic */ MediumProjectedBenefitsAtRetirement copy$default(MediumProjectedBenefitsAtRetirement mediumProjectedBenefitsAtRetirement, Number number, Number number2, Number number3, int i, Object obj) {
                if ((i & 1) != 0) {
                    number = mediumProjectedBenefitsAtRetirement.annuityIncomeWithPensionCommencementLumpSum;
                }
                if ((i & 2) != 0) {
                    number2 = mediumProjectedBenefitsAtRetirement.pensionCommencementLumpSum;
                }
                if ((i & 4) != 0) {
                    number3 = mediumProjectedBenefitsAtRetirement.totalAmount;
                }
                return mediumProjectedBenefitsAtRetirement.copy(number, number2, number3);
            }

            @SerialName("annuityIncomeWithPensionCommencementLumpSum")
            public static /* synthetic */ void getAnnuityIncomeWithPensionCommencementLumpSum$annotations() {
            }

            @SerialName("pensionCommencementLumpSum")
            public static /* synthetic */ void getPensionCommencementLumpSum$annotations() {
            }

            @SerialName("totalAmount")
            public static /* synthetic */ void getTotalAmount$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final Number getAnnuityIncomeWithPensionCommencementLumpSum() {
                return this.annuityIncomeWithPensionCommencementLumpSum;
            }

            /* renamed from: component2, reason: from getter */
            public final Number getPensionCommencementLumpSum() {
                return this.pensionCommencementLumpSum;
            }

            /* renamed from: component3, reason: from getter */
            public final Number getTotalAmount() {
                return this.totalAmount;
            }

            public final MediumProjectedBenefitsAtRetirement copy(Number annuityIncomeWithPensionCommencementLumpSum, Number pensionCommencementLumpSum, Number totalAmount) {
                Intrinsics.checkNotNullParameter(annuityIncomeWithPensionCommencementLumpSum, "annuityIncomeWithPensionCommencementLumpSum");
                Intrinsics.checkNotNullParameter(pensionCommencementLumpSum, "pensionCommencementLumpSum");
                Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
                return new MediumProjectedBenefitsAtRetirement(annuityIncomeWithPensionCommencementLumpSum, pensionCommencementLumpSum, totalAmount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MediumProjectedBenefitsAtRetirement)) {
                    return false;
                }
                MediumProjectedBenefitsAtRetirement mediumProjectedBenefitsAtRetirement = (MediumProjectedBenefitsAtRetirement) other;
                return Intrinsics.areEqual(this.annuityIncomeWithPensionCommencementLumpSum, mediumProjectedBenefitsAtRetirement.annuityIncomeWithPensionCommencementLumpSum) && Intrinsics.areEqual(this.pensionCommencementLumpSum, mediumProjectedBenefitsAtRetirement.pensionCommencementLumpSum) && Intrinsics.areEqual(this.totalAmount, mediumProjectedBenefitsAtRetirement.totalAmount);
            }

            public int hashCode() {
                return (((this.annuityIncomeWithPensionCommencementLumpSum.hashCode() * 31) + this.pensionCommencementLumpSum.hashCode()) * 31) + this.totalAmount.hashCode();
            }

            public String toString() {
                return "MediumProjectedBenefitsAtRetirement(annuityIncomeWithPensionCommencementLumpSum=" + this.annuityIncomeWithPensionCommencementLumpSum + ", pensionCommencementLumpSum=" + this.pensionCommencementLumpSum + ", totalAmount=" + this.totalAmount + ")";
            }

            /* compiled from: VMPortfolioRecommendationPreview.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<MediumProjectedBenefitsAtRetirement> serializer() {
                    return VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ MediumProjectedBenefitsAtRetirement(int i, Number number, Number number2, Number number3, SerializationConstructorMarker serializationConstructorMarker) {
                if (7 != (i & 7)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 7, VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$serializer.INSTANCE.getDescriptor());
                }
                this.annuityIncomeWithPensionCommencementLumpSum = number;
                this.pensionCommencementLumpSum = number2;
                this.totalAmount = number3;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_playStoreRelease(MediumProjectedBenefitsAtRetirement self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
                output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.annuityIncomeWithPensionCommencementLumpSum);
                output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.pensionCommencementLumpSum);
                output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.totalAmount);
            }

            public MediumProjectedBenefitsAtRetirement(Number annuityIncomeWithPensionCommencementLumpSum, Number pensionCommencementLumpSum, Number totalAmount) {
                Intrinsics.checkNotNullParameter(annuityIncomeWithPensionCommencementLumpSum, "annuityIncomeWithPensionCommencementLumpSum");
                Intrinsics.checkNotNullParameter(pensionCommencementLumpSum, "pensionCommencementLumpSum");
                Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
                this.annuityIncomeWithPensionCommencementLumpSum = annuityIncomeWithPensionCommencementLumpSum;
                this.pensionCommencementLumpSum = pensionCommencementLumpSum;
                this.totalAmount = totalAmount;
            }

            public final Number getAnnuityIncomeWithPensionCommencementLumpSum() {
                return this.annuityIncomeWithPensionCommencementLumpSum;
            }

            public final Number getPensionCommencementLumpSum() {
                return this.pensionCommencementLumpSum;
            }

            public final Number getTotalAmount() {
                return this.totalAmount;
            }
        }
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview
    public void selectState(VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState) {
        super.selectState(portfolioPreviewState);
        setModelPortfolioId(portfolioPreviewState != null ? portfolioPreviewState.getProposalId() : null);
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview
    public void setup() {
        getRecommendations();
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview
    public PortfolioType getPortfolioType() {
        Product product = getProduct();
        switch (product == null ? -1 : WhenMappings.$EnumSwitchMapping$0[product.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return PortfolioType.GIA;
            case 4:
            case 5:
                return PortfolioType.ISA;
            case 6:
                return PortfolioType.JISA;
            case 7:
                return PortfolioType.PIP;
            case 8:
                return PortfolioType.SIPP;
            default:
                return null;
        }
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview
    public VMPortfolioPreview.PortfolioPreviewState getPreselectedState() {
        int i = WhenMappings.$EnumSwitchMapping$1[getCompatibleRiskLevel(PortfolioRisk.Medium).ordinal()];
        if (i == 1) {
            return getPortfolioPreviewStateRiskLow();
        }
        if (i == 2) {
            return getPortfolioPreviewStateRiskMedium();
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return getPortfolioPreviewStateRiskHigh();
    }

    public final List<Product> getAlternativeProducts() {
        Product product;
        Object param = getParam(WIZARD_PARAM_ALTERNATIVE_PRODUCTS_KEY);
        List list = param instanceof List ? (List) param : null;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = obj instanceof String ? (String) obj : null;
            Product[] values = Product.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    product = null;
                    break;
                }
                product = values[i];
                Product product2 = product;
                if (str != null && StringsKt.equals(str, product2.getKey(), true)) {
                    break;
                }
                i++;
            }
            Product product3 = product;
            if (product3 != null) {
                arrayList.add(product3);
            }
        }
        return arrayList;
    }

    public final String getChangeProductActionId() {
        Object param = getParam(WIZARD_PARAM_CHANGE_PRODUCT_ACTION_ID_KEY);
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview, com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        super.onClearStorage();
        getManager().setValue(getKey(WIZARD_PARAM_MODEL_PORTFOLIO_ID_KEY), null);
    }

    public final String getModelPortfolioId() {
        Object value = getManager().getValue(getKey(WIZARD_PARAM_MODEL_PORTFOLIO_ID_KEY));
        if (value instanceof String) {
            return (String) value;
        }
        return null;
    }

    public final void setModelPortfolioId(String modelId) {
        getManager().setValue(getKey(WIZARD_PARAM_MODEL_PORTFOLIO_ID_KEY), modelId);
    }

    public final Pair<String, String> getProductLabels(Product product) {
        Intrinsics.checkNotNullParameter(product, "product");
        return new Pair<>(MfS.INSTANCE.smithers("wizard.component.portfolioRecommendationPreview.product." + product.getKey(), new MfSParam[0]), MfS.INSTANCE.smithers("wizard.component.portfolioRecommendationPreview.product." + product.getKey() + ".benefits", new MfSParam[0]));
    }

    private final Integer getRetirementYear() {
        Object param = getParam(WIZARD_PARAM_RETIREMENT_YEAR_KEY);
        Number number = param instanceof Number ? (Number) param : null;
        if (number != null) {
            return Integer.valueOf(number.intValue());
        }
        return null;
    }

    private final IllustrationData getIllustrationData() {
        Object m22924constructorimpl;
        Object m22924constructorimpl2;
        Object param = getParam(WIZARD_PARAM_ILLUSTRATION_DATA_KEY);
        Map map = param instanceof Map ? (Map) param : null;
        if (map == null) {
            return null;
        }
        SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
        String simpleName = Reflection.getOrCreateKotlinClass(map.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = AbstractJsonLexerKt.NULL;
        }
        String str = simpleName;
        try {
            Result.Companion companion = Result.INSTANCE;
            Json kotlinxJson = serializationUtils.getKotlinxJson();
            m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.encodeToString(BuiltinSerializersKt.getNullable(new LinkedHashMapSerializer(StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class))))), map));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
        if (m22927exceptionOrNullimpl != null) {
            String json = SerializationUtils.INSTANCE.getGson().toJson(map);
            SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str, m22927exceptionOrNullimpl, null, json, null, 40, null);
            Intrinsics.checkNotNullExpressionValue(json, "also(...)");
            m22924constructorimpl = json;
        }
        String str2 = (String) m22924constructorimpl;
        SerializationUtils serializationUtils2 = SerializationUtils.INSTANCE;
        Type type = new TypeToken<IllustrationData>() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$getIllustrationData$$inlined$toDataClass$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Json kotlinxJson2 = serializationUtils2.getKotlinxJson();
            kotlinxJson2.getSerializersModule();
            m22924constructorimpl2 = Result.m22924constructorimpl(kotlinxJson2.decodeFromString(BuiltinSerializersKt.getNullable(IllustrationData.INSTANCE.serializer()), str2));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            m22924constructorimpl2 = Result.m22924constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable m22927exceptionOrNullimpl2 = Result.m22927exceptionOrNullimpl(m22924constructorimpl2);
        if (m22927exceptionOrNullimpl2 != null) {
            Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(str2, type);
            SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
            SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
            String simpleName2 = Reflection.getOrCreateKotlinClass(IllustrationData.class).getSimpleName();
            if (simpleName2 == null) {
                simpleName2 = "Unknown";
            }
            SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName2, m22927exceptionOrNullimpl2, null, fromJson, null, 40, null);
            m22924constructorimpl2 = fromJson;
        }
        return (IllustrationData) m22924constructorimpl2;
    }

    public final List<PortfolioModelParam> getPortfolioModels() {
        String str;
        Object m22924constructorimpl;
        Object m22924constructorimpl2;
        Object param = getParam(WIZARD_PARAM_PORTFOLIO_MODELS_KEY);
        List list = param instanceof List ? (List) param : null;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<Map> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Map map : list2) {
            SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
            if (map == null || (str = Reflection.getOrCreateKotlinClass(map.getClass()).getSimpleName()) == null) {
                str = AbstractJsonLexerKt.NULL;
            }
            String str2 = str;
            try {
                Result.Companion companion = Result.INSTANCE;
                Json kotlinxJson = serializationUtils.getKotlinxJson();
                m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.encodeToString(BuiltinSerializersKt.getNullable(new LinkedHashMapSerializer(StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class))))), map));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
            }
            Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
            if (m22927exceptionOrNullimpl != null) {
                String json = SerializationUtils.INSTANCE.getGson().toJson(map);
                SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str2, m22927exceptionOrNullimpl, null, json, null, 40, null);
                Intrinsics.checkNotNullExpressionValue(json, "also(...)");
                m22924constructorimpl = json;
            }
            String str3 = (String) m22924constructorimpl;
            SerializationUtils serializationUtils2 = SerializationUtils.INSTANCE;
            Type type = new TypeToken<PortfolioModelParam>() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$getPortfolioModels$lambda$1$$inlined$toDataClass$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Json kotlinxJson2 = serializationUtils2.getKotlinxJson();
                kotlinxJson2.getSerializersModule();
                m22924constructorimpl2 = Result.m22924constructorimpl(kotlinxJson2.decodeFromString(PortfolioModelParam.INSTANCE.serializer(), str3));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                m22924constructorimpl2 = Result.m22924constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable m22927exceptionOrNullimpl2 = Result.m22927exceptionOrNullimpl(m22924constructorimpl2);
            if (m22927exceptionOrNullimpl2 != null) {
                Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(str3, type);
                SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                String simpleName = Reflection.getOrCreateKotlinClass(PortfolioModelParam.class).getSimpleName();
                if (simpleName == null) {
                    simpleName = "Unknown";
                }
                SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl2, null, fromJson, null, 40, null);
                m22924constructorimpl2 = fromJson;
            }
            arrayList.add((PortfolioModelParam) m22924constructorimpl2);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getRecommendationId() {
        Object param = getParam(WIZARD_PARAM_RECOMMENDATION_ID_KEY);
        String str = param instanceof String ? (String) param : null;
        return str == null ? "" : str;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.ds.components.models.NotificationType$Loader, T] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.ds.components.models.NotificationType$Loader, T] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.ds.components.models.NotificationType$Loader, T] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.moneyfarm.ds.components.models.NotificationType$Loader, T] */
    private final void getRecommendations() {
        VMPortfolioPreview.PortfolioPreviewState portfolioPreviewStateRiskMedium = getPortfolioPreviewStateRiskMedium();
        if (portfolioPreviewStateRiskMedium != null) {
            getMLiveData().postValue(new LiveDataResult.Success(new VMPortfolioPreview.ResultData.PreviewStateData(portfolioPreviewStateRiskMedium)));
            return;
        }
        Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit recommendations$lambda$3;
                recommendations$lambda$3 = VMPortfolioRecommendationPreview.getRecommendations$lambda$3(VMPortfolioRecommendationPreview.this);
                return recommendations$lambda$3;
            }
        };
        getMLiveData().postValue(new LiveDataResult.Success(new VMPortfolioPreview.ResultData.LoadingData(true, null, null, null, null, function0, 30, null)));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = NotificationType.Loader.INSTANCE;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = NotificationType.Loader.INSTANCE;
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = NotificationType.Loader.INSTANCE;
        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        objectRef4.element = NotificationType.Loader.INSTANCE;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPortfolioRecommendationPreview$getRecommendations$2(this, objectRef, objectRef2, objectRef3, booleanRef, objectRef4, function0, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getRecommendations$lambda$3(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview) {
        vMPortfolioRecommendationPreview.reset();
        vMPortfolioRecommendationPreview.getRecommendations();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(7:5|6|(6:(1:(10:10|11|12|13|14|15|16|(1:18)(2:22|(1:24)(2:25|26))|19|20)(2:36|37))(4:38|39|40|41)|29|16|(0)(0)|19|20)(11:57|58|59|60|61|62|63|64|65|(1:67)|45)|42|43|(7:46|14|15|16|(0)(0)|19|20)|45))|79|6|(0)(0)|42|43|(0)|45|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0162, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0163, code lost:
    
        r3 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x015f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0160, code lost:
    
        r3 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object getRecommendations$getRecommendation(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, String str, Function2<? super ModelPortfolioEntity, ? super ModelPortfolioEntity.ExpectedPerformances, Unit> function2, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        VMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1 vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1;
        Object coroutine_suspended;
        int i;
        int i2;
        Function2<? super ModelPortfolioEntity, ? super ModelPortfolioEntity.ExpectedPerformances, Unit> function22;
        DefaultRaise defaultRaise;
        Function0<Unit> function02;
        DefaultRaise defaultRaise2;
        PortfolioRecommendationRepository portfolioRecommendationRepository;
        PlatformEntity platformEntity;
        VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview2;
        String str2;
        DefaultRaise defaultRaise3;
        int i3;
        Raise raise;
        Raise raise2;
        int i4;
        int i5;
        Object projectedValues;
        ModelPortfolioEntity modelPortfolioEntity;
        Either left;
        if (continuation instanceof VMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1) {
            vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1 = (VMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1) continuation;
            if ((vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1.label & Integer.MIN_VALUE) != 0) {
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1.label -= Integer.MIN_VALUE;
                VMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1 vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12 = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1;
                Object obj = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    i2 = 0;
                    DefaultRaise defaultRaise4 = new DefaultRaise(false);
                    try {
                        try {
                            defaultRaise2 = defaultRaise4;
                            portfolioRecommendationRepository = vMPortfolioRecommendationPreview.recommendationRepository;
                            platformEntity = vMPortfolioRecommendationPreview.getDatamanager().getPlatformEntity();
                            vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$0 = vMPortfolioRecommendationPreview;
                            vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$1 = str;
                            function22 = function2;
                            try {
                                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$2 = function22;
                                function02 = function0;
                            } catch (RaiseCancellationException e) {
                                e = e;
                                function02 = function0;
                                defaultRaise = defaultRaise4;
                                defaultRaise.complete();
                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                if (left instanceof Either.Right) {
                                }
                                return Unit.INSTANCE;
                            }
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise = defaultRaise4;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        function22 = function2;
                    }
                    try {
                        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$3 = function02;
                        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$4 = defaultRaise4;
                        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$5 = defaultRaise2;
                        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$6 = defaultRaise2;
                        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$0 = 0;
                        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$1 = 0;
                        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$2 = 0;
                        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$3 = 0;
                        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.label = 1;
                        Object modelPortfolio = portfolioRecommendationRepository.getModelPortfolio(str, platformEntity, vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12);
                        if (modelPortfolio != coroutine_suspended) {
                            vMPortfolioRecommendationPreview2 = vMPortfolioRecommendationPreview;
                            str2 = str;
                            defaultRaise3 = defaultRaise4;
                            i3 = 0;
                            obj = modelPortfolio;
                            raise = defaultRaise2;
                            raise2 = raise;
                            i4 = 0;
                            i5 = 0;
                        }
                        return coroutine_suspended;
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                        defaultRaise = defaultRaise4;
                        defaultRaise.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        if (left instanceof Either.Right) {
                        }
                        return Unit.INSTANCE;
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i6 = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$3;
                    int i7 = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$2;
                    int i8 = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$1;
                    int i9 = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$0;
                    modelPortfolioEntity = (ModelPortfolioEntity) vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$7;
                    raise = (Raise) vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$6;
                    defaultRaise = (DefaultRaise) vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$4;
                    Function0<Unit> function03 = (Function0) vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$3;
                    Function2<? super ModelPortfolioEntity, ? super ModelPortfolioEntity.ExpectedPerformances, Unit> function23 = (Function2) vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$2;
                    try {
                        try {
                            ResultKt.throwOnFailure(obj);
                            function02 = function03;
                            function22 = function23;
                            try {
                                Pair pair = TuplesKt.to(modelPortfolioEntity, (ModelPortfolioEntity.ExpectedPerformances) raise.bind((Either) obj));
                                defaultRaise.complete();
                                left = new Either.Right(pair);
                            } catch (RaiseCancellationException e4) {
                                e = e4;
                            }
                        } catch (RaiseCancellationException e5) {
                            e = e5;
                            function02 = function03;
                            function22 = function23;
                        }
                        if (left instanceof Either.Right) {
                            Pair pair2 = (Pair) ((Either.Right) left).getValue();
                            function22.invoke(pair2.getFirst(), pair2.getSecond());
                        } else if (left instanceof Either.Left) {
                            function02.invoke();
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                i3 = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$3;
                int i10 = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$2;
                int i11 = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$1;
                int i12 = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$0;
                Raise raise3 = (Raise) vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$6;
                Raise raise4 = (Raise) vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$5;
                DefaultRaise defaultRaise5 = (DefaultRaise) vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$4;
                Function0<Unit> function04 = (Function0) vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$3;
                Function2<? super ModelPortfolioEntity, ? super ModelPortfolioEntity.ExpectedPerformances, Unit> function24 = (Function2) vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$2;
                str2 = (String) vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$1;
                vMPortfolioRecommendationPreview2 = (VMPortfolioRecommendationPreview) vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i2 = i10;
                    raise = raise4;
                    raise2 = raise3;
                    i5 = i12;
                    i4 = i11;
                    function02 = function04;
                    function22 = function24;
                    defaultRaise3 = defaultRaise5;
                } catch (RaiseCancellationException e6) {
                    e = e6;
                    function02 = function04;
                    function22 = function24;
                    defaultRaise = defaultRaise5;
                } catch (Throwable th3) {
                    th = th3;
                    defaultRaise = defaultRaise5;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                defaultRaise.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                if (left instanceof Either.Right) {
                }
                return Unit.INSTANCE;
                ModelPortfolioEntity modelPortfolioEntity2 = (ModelPortfolioEntity) raise2.bind((Either) obj);
                PortfolioRecommendationRepository portfolioRecommendationRepository2 = vMPortfolioRecommendationPreview2.recommendationRepository;
                BigDecimal initialAmount = vMPortfolioRecommendationPreview2.getInitialAmount();
                BigDecimal monthlyContribution = vMPortfolioRecommendationPreview2.getMonthlyContribution();
                PlatformEntity platformEntity2 = vMPortfolioRecommendationPreview2.getDatamanager().getPlatformEntity();
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$0 = SpillingKt.nullOutSpilledVariable(vMPortfolioRecommendationPreview2);
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$2 = function22;
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$3 = function02;
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$4 = defaultRaise3;
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$5 = SpillingKt.nullOutSpilledVariable(raise);
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$6 = raise;
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.L$7 = modelPortfolioEntity2;
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$0 = i5;
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$1 = i4;
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$2 = i2;
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.I$3 = i3;
                vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12.label = 2;
                projectedValues = portfolioRecommendationRepository2.getProjectedValues(str2, 10, initialAmount, monthlyContribution, platformEntity2, vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$12);
                if (projectedValues != coroutine_suspended) {
                    obj = projectedValues;
                    modelPortfolioEntity = modelPortfolioEntity2;
                    defaultRaise = defaultRaise3;
                    Pair pair3 = TuplesKt.to(modelPortfolioEntity, (ModelPortfolioEntity.ExpectedPerformances) raise.bind((Either) obj));
                    defaultRaise.complete();
                    left = new Either.Right(pair3);
                    if (left instanceof Either.Right) {
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
        }
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1 = new VMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1(continuation);
        VMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1 vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122 = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1;
        Object obj2 = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.label;
        if (i != 0) {
        }
        ModelPortfolioEntity modelPortfolioEntity22 = (ModelPortfolioEntity) raise2.bind((Either) obj2);
        PortfolioRecommendationRepository portfolioRecommendationRepository22 = vMPortfolioRecommendationPreview2.recommendationRepository;
        BigDecimal initialAmount2 = vMPortfolioRecommendationPreview2.getInitialAmount();
        BigDecimal monthlyContribution2 = vMPortfolioRecommendationPreview2.getMonthlyContribution();
        PlatformEntity platformEntity22 = vMPortfolioRecommendationPreview2.getDatamanager().getPlatformEntity();
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.L$0 = SpillingKt.nullOutSpilledVariable(vMPortfolioRecommendationPreview2);
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.L$2 = function22;
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.L$3 = function02;
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.L$4 = defaultRaise3;
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.L$5 = SpillingKt.nullOutSpilledVariable(raise);
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.L$6 = raise;
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.L$7 = modelPortfolioEntity22;
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.I$0 = i5;
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.I$1 = i4;
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.I$2 = i2;
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.I$3 = i3;
        vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122.label = 2;
        projectedValues = portfolioRecommendationRepository22.getProjectedValues(str2, 10, initialAmount2, monthlyContribution2, platformEntity22, vMPortfolioRecommendationPreview$getRecommendations$getRecommendation$122);
        if (projectedValues != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object getRecommendations$getThemes(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Continuation<? super Either<? extends MfErrorEntity, ? extends List<Theme>>> continuation) {
        VMPortfolioRecommendationPreview$getRecommendations$getThemes$1 vMPortfolioRecommendationPreview$getRecommendations$getThemes$1;
        int i;
        Either either;
        List<String> emptyList;
        Theme theme;
        if (continuation instanceof VMPortfolioRecommendationPreview$getRecommendations$getThemes$1) {
            vMPortfolioRecommendationPreview$getRecommendations$getThemes$1 = (VMPortfolioRecommendationPreview$getRecommendations$getThemes$1) continuation;
            if ((vMPortfolioRecommendationPreview$getRecommendations$getThemes$1.label & Integer.MIN_VALUE) != 0) {
                vMPortfolioRecommendationPreview$getRecommendations$getThemes$1.label -= Integer.MIN_VALUE;
                Object obj = vMPortfolioRecommendationPreview$getRecommendations$getThemes$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = vMPortfolioRecommendationPreview$getRecommendations$getThemes$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (vMPortfolioRecommendationPreview.isThematicCreatePortfolioMpoEnabled) {
                        PortfolioRecommendationRepository portfolioRecommendationRepository = vMPortfolioRecommendationPreview.recommendationRepository;
                        PlatformEntity platformEntity = vMPortfolioRecommendationPreview.getDatamanager().getPlatformEntity();
                        String productId = vMPortfolioRecommendationPreview.getProductId();
                        vMPortfolioRecommendationPreview$getRecommendations$getThemes$1.L$0 = SpillingKt.nullOutSpilledVariable(vMPortfolioRecommendationPreview);
                        vMPortfolioRecommendationPreview$getRecommendations$getThemes$1.label = 1;
                        obj = portfolioRecommendationRepository.getModelPortfolioSatellites(productId, platformEntity, vMPortfolioRecommendationPreview$getRecommendations$getThemes$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        return new Either.Right(CollectionsKt.emptyList());
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    ModelPortfolioComponentsEntity modelPortfolioComponentsEntity = (ModelPortfolioComponentsEntity) ((Either.Right) either).getValue();
                    ArrayList arrayList = new ArrayList();
                    Feature.ThematicSortedThemes.SortedThemesContract sortedThemesContract = (Feature.ThematicSortedThemes.SortedThemesContract) FeatureProviders.INSTANCE.getBehaviourConfigOrNull(new Feature.ThematicSortedThemes(), Reflection.getOrCreateKotlinClass(Feature.ThematicSortedThemes.SortedThemesContract.class));
                    if (sortedThemesContract == null || (emptyList = sortedThemesContract.getThemes()) == null) {
                        emptyList = CollectionsKt.emptyList();
                    }
                    List<ModelPortfolioComponentsEntity.Component> components = modelPortfolioComponentsEntity.getComponents();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(components, 10));
                    Iterator<T> it = components.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((ModelPortfolioComponentsEntity.Component) it.next()).getId());
                    }
                    ArrayList arrayList3 = arrayList2;
                    if (arrayList3.size() != emptyList.size() || !Intrinsics.areEqual(CollectionsKt.toSet(emptyList), CollectionsKt.toSet(arrayList3))) {
                        emptyList = CollectionsKt.emptyList();
                    }
                    arrayList.clear();
                    List<ModelPortfolioComponentsEntity.Component> components2 = modelPortfolioComponentsEntity.getComponents();
                    ArrayList arrayList4 = new ArrayList();
                    for (ModelPortfolioComponentsEntity.Component component : components2) {
                        ThemeType fromId = ThemeType.INSTANCE.fromId(component.getId());
                        if (fromId != null) {
                            theme = new Theme(component.getId(), fromId, component.getInvestmentStyle() == InvestmentStyleEntity.ESG);
                        } else {
                            theme = null;
                        }
                        if (theme != null) {
                            arrayList4.add(theme);
                        }
                    }
                    ArrayList arrayList5 = arrayList4;
                    Iterable<IndexedValue> withIndex = CollectionsKt.withIndex(emptyList);
                    final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(withIndex, 10)), 16));
                    for (IndexedValue indexedValue : withIndex) {
                        Pair pair = TuplesKt.to(indexedValue.component2(), Boxing.boxInt(indexedValue.getIndex()));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    final Comparator nullsLast = ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder());
                    arrayList.addAll(CollectionsKt.sortedWith(arrayList5, new Comparator() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$getRecommendations$getThemes$lambda$13$lambda$12$$inlined$sortByList$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return nullsLast.compare((Integer) linkedHashMap.get(((Theme) t).getId()), (Integer) linkedHashMap.get(((Theme) t2).getId()));
                        }
                    }));
                    return new Either.Right(arrayList);
                }
                if (either instanceof Either.Left) {
                    return either;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        vMPortfolioRecommendationPreview$getRecommendations$getThemes$1 = new VMPortfolioRecommendationPreview$getRecommendations$getThemes$1(continuation);
        Object obj2 = vMPortfolioRecommendationPreview$getRecommendations$getThemes$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = vMPortfolioRecommendationPreview$getRecommendations$getThemes$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object getRecommendations$onSuccess(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        VMPortfolioRecommendationPreview$getRecommendations$onSuccess$1 vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1;
        int i;
        VMPortfolioPreview.PortfolioPreviewState preselectedState;
        VMPortfolioPreview.ResultData.UnsuitableData recommendations$onSuccess$unsuitableResult;
        if (continuation instanceof VMPortfolioRecommendationPreview$getRecommendations$onSuccess$1) {
            vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1 = (VMPortfolioRecommendationPreview$getRecommendations$onSuccess$1) continuation;
            if ((vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1.label & Integer.MIN_VALUE) != 0) {
                vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1.label -= Integer.MIN_VALUE;
                Object obj = vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    vMPortfolioRecommendationPreview.getMLiveData().postValue(new LiveDataResult.Success(new VMPortfolioPreview.ResultData.LoadingData(true, NotificationType.Success.INSTANCE, NotificationType.Success.INSTANCE, NotificationType.Success.INSTANCE, NotificationType.Success.INSTANCE, function0)));
                    long mStepLoadingTime = vMPortfolioRecommendationPreview.getMStepLoadingTime();
                    vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1.L$0 = vMPortfolioRecommendationPreview;
                    vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1.L$1 = SpillingKt.nullOutSpilledVariable(function0);
                    vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1.label = 1;
                    if (DelayKt.delay(mStepLoadingTime, vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    vMPortfolioRecommendationPreview = (VMPortfolioRecommendationPreview) vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                MutableLiveData<LiveDataResult<VMPortfolioPreview.ResultData>> mLiveData = vMPortfolioRecommendationPreview.getMLiveData();
                if (vMPortfolioRecommendationPreview.getPortfolioPreviewStateRiskLow() != null && vMPortfolioRecommendationPreview.getPortfolioPreviewStateRiskMedium() == null && vMPortfolioRecommendationPreview.getPortfolioPreviewStateRiskHigh() == null) {
                    recommendations$onSuccess$unsuitableResult = getRecommendations$onSuccess$unsuitableResult(vMPortfolioRecommendationPreview);
                } else {
                    preselectedState = vMPortfolioRecommendationPreview.getPreselectedState();
                    if (preselectedState == null) {
                        recommendations$onSuccess$unsuitableResult = new VMPortfolioPreview.ResultData.PreviewStateData(preselectedState);
                    } else {
                        recommendations$onSuccess$unsuitableResult = getRecommendations$onSuccess$unsuitableResult(vMPortfolioRecommendationPreview);
                    }
                }
                mLiveData.postValue(new LiveDataResult.Success(recommendations$onSuccess$unsuitableResult));
                return Unit.INSTANCE;
            }
        }
        vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1 = new VMPortfolioRecommendationPreview$getRecommendations$onSuccess$1(continuation);
        Object obj2 = vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = vMPortfolioRecommendationPreview$getRecommendations$onSuccess$1.label;
        if (i != 0) {
        }
        MutableLiveData<LiveDataResult<VMPortfolioPreview.ResultData>> mLiveData2 = vMPortfolioRecommendationPreview.getMLiveData();
        if (vMPortfolioRecommendationPreview.getPortfolioPreviewStateRiskLow() != null) {
        }
        preselectedState = vMPortfolioRecommendationPreview.getPreselectedState();
        if (preselectedState == null) {
        }
        mLiveData2.postValue(new LiveDataResult.Success(recommendations$onSuccess$unsuitableResult));
        return Unit.INSTANCE;
    }

    private static final VMPortfolioPreview.ResultData.UnsuitableData getRecommendations$onSuccess$unsuitableResult(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview) {
        Iterator<T> it = vMPortfolioRecommendationPreview.getManager().getActions().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (((WizardAction) pair.getFirst()).getType() == WizardAction.Type.Previous) {
                return new VMPortfolioPreview.ResultData.UnsuitableData(pair);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRecommendations$onFailed(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Function0<Unit> function0) {
        vMPortfolioRecommendationPreview.getMLiveData().postValue(new LiveDataResult.Success(new VMPortfolioPreview.ResultData.LoadingData(true, NotificationType.Success.INSTANCE, NotificationType.Success.INSTANCE, NotificationType.Success.INSTANCE, NotificationType.Error.INSTANCE, function0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0193, code lost:
    
        if (getRecommendations$keepLoading(r11, r10, r8, r9, r7, r6, r23, r1) == r2) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.moneyfarm.ds.components.models.NotificationType$Error] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, com.moneyfarm.ds.components.models.NotificationType$Success] */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, com.moneyfarm.ds.components.models.NotificationType$Success] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, com.moneyfarm.ds.components.models.NotificationType$Success] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object getRecommendations$keepLoading(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Ref.ObjectRef<NotificationType> objectRef, Ref.ObjectRef<NotificationType> objectRef2, Ref.ObjectRef<NotificationType> objectRef3, Ref.BooleanRef booleanRef, Ref.ObjectRef<NotificationType> objectRef4, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        VMPortfolioRecommendationPreview$getRecommendations$keepLoading$1 vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1;
        int i;
        int i2;
        Ref.ObjectRef<NotificationType> objectRef5;
        Ref.ObjectRef<NotificationType> objectRef6;
        Function0<Unit> function02;
        Ref.BooleanRef booleanRef2;
        Ref.ObjectRef<NotificationType> objectRef7;
        VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview2;
        Ref.ObjectRef<NotificationType> objectRef8;
        List listOf;
        Iterator it;
        if (continuation instanceof VMPortfolioRecommendationPreview$getRecommendations$keepLoading$1) {
            vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1 = (VMPortfolioRecommendationPreview$getRecommendations$keepLoading$1) continuation;
            if ((vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.label & Integer.MIN_VALUE) != 0) {
                vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.label -= Integer.MIN_VALUE;
                Object obj = vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.label;
                i2 = 1;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    long mStepLoadingTime = vMPortfolioRecommendationPreview.getMStepLoadingTime();
                    vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$0 = vMPortfolioRecommendationPreview;
                    vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$1 = objectRef;
                    objectRef5 = objectRef2;
                    vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$2 = objectRef5;
                    objectRef6 = objectRef3;
                    vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$3 = objectRef6;
                    vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$4 = booleanRef;
                    vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$5 = objectRef4;
                    function02 = function0;
                    vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$6 = function02;
                    vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.label = 1;
                    if (DelayKt.delay(mStepLoadingTime, vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1) != coroutine_suspended) {
                        booleanRef2 = booleanRef;
                        objectRef7 = objectRef4;
                        vMPortfolioRecommendationPreview2 = vMPortfolioRecommendationPreview;
                        objectRef8 = objectRef;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i3 = vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.I$0;
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                Function0<Unit> function03 = (Function0) vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$6;
                objectRef7 = (Ref.ObjectRef) vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$5;
                booleanRef2 = (Ref.BooleanRef) vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$4;
                Ref.ObjectRef<NotificationType> objectRef9 = (Ref.ObjectRef) vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$3;
                Ref.ObjectRef<NotificationType> objectRef10 = (Ref.ObjectRef) vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$2;
                objectRef8 = (Ref.ObjectRef) vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$1;
                vMPortfolioRecommendationPreview2 = (VMPortfolioRecommendationPreview) vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$0;
                ResultKt.throwOnFailure(obj);
                objectRef6 = objectRef9;
                objectRef5 = objectRef10;
                function02 = function03;
                listOf = CollectionsKt.listOf((Object[]) new NotificationType[]{objectRef8.element, objectRef5.element, objectRef6.element});
                if ((listOf instanceof Collection) || !listOf.isEmpty()) {
                    it = listOf.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual((NotificationType) it.next(), NotificationType.Loader.INSTANCE)) {
                            break;
                        }
                    }
                }
                i2 = 0;
                if (!Intrinsics.areEqual(objectRef8.element, NotificationType.Loader.INSTANCE)) {
                    objectRef8.element = NotificationType.Success.INSTANCE;
                } else if (Intrinsics.areEqual(objectRef5.element, NotificationType.Loader.INSTANCE)) {
                    objectRef5.element = NotificationType.Success.INSTANCE;
                } else if (Intrinsics.areEqual(objectRef6.element, NotificationType.Loader.INSTANCE)) {
                    objectRef6.element = NotificationType.Success.INSTANCE;
                } else if (booleanRef2.element) {
                    objectRef7.element = NotificationType.Error.INSTANCE;
                }
                if (i2 != 0) {
                    return Unit.INSTANCE;
                }
                Function0<Unit> function04 = function02;
                vMPortfolioRecommendationPreview2.getMLiveData().postValue(new LiveDataResult.Success(new VMPortfolioPreview.ResultData.LoadingData(true, objectRef8.element, objectRef5.element, objectRef6.element, objectRef7.element, function04)));
                vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$0 = SpillingKt.nullOutSpilledVariable(vMPortfolioRecommendationPreview2);
                vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$1 = SpillingKt.nullOutSpilledVariable(objectRef8);
                vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$2 = SpillingKt.nullOutSpilledVariable(objectRef5);
                vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$3 = SpillingKt.nullOutSpilledVariable(objectRef6);
                vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$4 = SpillingKt.nullOutSpilledVariable(booleanRef2);
                vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$5 = SpillingKt.nullOutSpilledVariable(objectRef7);
                vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.L$6 = SpillingKt.nullOutSpilledVariable(function02);
                vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.I$0 = i2;
                vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.label = 2;
            }
        }
        vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1 = new VMPortfolioRecommendationPreview$getRecommendations$keepLoading$1(continuation);
        Object obj2 = vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = vMPortfolioRecommendationPreview$getRecommendations$keepLoading$1.label;
        i2 = 1;
        if (i != 0) {
        }
        listOf = CollectionsKt.listOf((Object[]) new NotificationType[]{objectRef8.element, objectRef5.element, objectRef6.element});
        if (listOf instanceof Collection) {
        }
        it = listOf.iterator();
        while (it.hasNext()) {
        }
        i2 = 0;
        if (!Intrinsics.areEqual(objectRef8.element, NotificationType.Loader.INSTANCE)) {
        }
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final VMPortfolioPreview.SustainabilityUiState getSustainability() {
        PortfolioRecommendationsSustainabilityEntity.Status status;
        String str;
        NotificationType.Warning warning;
        final String str2;
        final String str3;
        final String str4;
        final List emptyList;
        String m17935x13a2a983;
        String m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU;
        List listOf;
        String m17283x2da02192;
        Object obj;
        Product product = getProduct();
        switch (product == null ? -1 : WhenMappings.$EnumSwitchMapping$0[product.ordinal()]) {
            case -1:
            case 3:
            case 5:
            case 12:
            case 13:
                return new VMPortfolioPreview.SustainabilityUiState(null, null, null, 7, null);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
            case 4:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                String modelPortfolioId = getModelPortfolioId();
                List<PortfolioRecommendationsSustainabilityEntity> list = this.sustainabilityStatuses;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (Intrinsics.areEqual(((PortfolioRecommendationsSustainabilityEntity) obj).getModelPortfolioId(), modelPortfolioId)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    PortfolioRecommendationsSustainabilityEntity portfolioRecommendationsSustainabilityEntity = (PortfolioRecommendationsSustainabilityEntity) obj;
                    if (portfolioRecommendationsSustainabilityEntity != null) {
                        status = portfolioRecommendationsSustainabilityEntity.getStatus();
                        if (status != PortfolioRecommendationsSustainabilityEntity.Status.InLine && getInvestmentStyle() == InvestmentStyle.ESG) {
                            str = MfSSmithersKey.INSTANCE.m17932xce1b027f();
                            warning = NotificationType.Success.INSTANCE;
                            m17935x13a2a983 = MfSSmithersKey.INSTANCE.m17936x8629d2b5();
                            m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU = MfSSmithersKey.INSTANCE.m17297getSustainabilityPreferencesListMarkdownInLineJxLJQgU();
                            str4 = null;
                            emptyList = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(true, MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17289getSustainabilityPreferencesListMarkdownCheck1EsgInLineJxLJQgU())), TuplesKt.to(true, MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17292getSustainabilityPreferencesListMarkdownCheck2EsgInLineJxLJQgU())), TuplesKt.to(true, MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17295getSustainabilityPreferencesListMarkdownCheck3EsgInLineJxLJQgU()))});
                        } else {
                            if (status != PortfolioRecommendationsSustainabilityEntity.Status.NotInLine && getInvestmentStyle() == InvestmentStyle.ESG) {
                                str = MfSSmithersKey.INSTANCE.m17933x27e2d0f2();
                                warning = NotificationType.Warning.INSTANCE;
                                m17935x13a2a983 = MfSSmithersKey.INSTANCE.m17937x2bba8cfc();
                                m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU = MfSSmithersKey.INSTANCE.m17300getSustainabilityPreferencesListMarkdownPartiallyInLineJxLJQgU();
                                listOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(true, MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17289getSustainabilityPreferencesListMarkdownCheck1EsgInLineJxLJQgU())), TuplesKt.to(true, MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17292getSustainabilityPreferencesListMarkdownCheck2EsgInLineJxLJQgU())), TuplesKt.to(false, MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17296xc529166c()))});
                                m17283x2da02192 = MfSSmithersKey.INSTANCE.m17284getSustainabilityPreferencesFooterPreviewEsgNotInLineJxLJQgU();
                            } else if (status != PortfolioRecommendationsSustainabilityEntity.Status.NotInLine && getInvestmentStyle() == InvestmentStyle.Cash) {
                                str = MfSSmithersKey.INSTANCE.m17930xa269b3e6();
                                warning = NotificationType.Warning.INSTANCE;
                                m17935x13a2a983 = MfSSmithersKey.INSTANCE.m17934x1989791c();
                                m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU = MfSSmithersKey.INSTANCE.m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU();
                                listOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(false, MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17287xa0e0a86e())), TuplesKt.to(false, MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17290x2766630d())), TuplesKt.to(false, MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17293xadec1dac()))});
                                m17283x2da02192 = MfSSmithersKey.INSTANCE.m17282getSustainabilityPreferencesFooterPreviewCashNotInLineJxLJQgU();
                            } else if (status != PortfolioRecommendationsSustainabilityEntity.Status.NotInLine && getInvestmentStyle() == InvestmentStyle.Classic) {
                                str = MfSSmithersKey.INSTANCE.m17931x797c0279();
                                warning = NotificationType.Warning.INSTANCE;
                                m17935x13a2a983 = MfSSmithersKey.INSTANCE.m17935x13a2a983();
                                m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU = MfSSmithersKey.INSTANCE.m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU();
                                listOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(false, MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17288xce6e60f1())), TuplesKt.to(false, MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17291x529eadf2())), TuplesKt.to(false, MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17294xd6cefaf3()))});
                                m17283x2da02192 = MfSSmithersKey.INSTANCE.m17283x2da02192();
                            } else {
                                str = null;
                                warning = null;
                                str2 = null;
                                str3 = null;
                                str4 = null;
                                emptyList = CollectionsKt.emptyList();
                                return new VMPortfolioPreview.SustainabilityUiState(str != null ? MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0]) : null, warning, new Function1() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        Unit sustainability$lambda$19;
                                        sustainability$lambda$19 = VMPortfolioRecommendationPreview.getSustainability$lambda$19(VMPortfolioRecommendationPreview.this, str2, str3, emptyList, str4, (View) obj2);
                                        return sustainability$lambda$19;
                                    }
                                });
                            }
                            emptyList = listOf;
                            str4 = m17283x2da02192;
                        }
                        str2 = m17935x13a2a983;
                        str3 = m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU;
                        return new VMPortfolioPreview.SustainabilityUiState(str != null ? MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0]) : null, warning, new Function1() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Unit sustainability$lambda$19;
                                sustainability$lambda$19 = VMPortfolioRecommendationPreview.getSustainability$lambda$19(VMPortfolioRecommendationPreview.this, str2, str3, emptyList, str4, (View) obj2);
                                return sustainability$lambda$19;
                            }
                        });
                    }
                }
                status = null;
                if (status != PortfolioRecommendationsSustainabilityEntity.Status.InLine) {
                }
                if (status != PortfolioRecommendationsSustainabilityEntity.Status.NotInLine) {
                }
                if (status != PortfolioRecommendationsSustainabilityEntity.Status.NotInLine) {
                }
                if (status != PortfolioRecommendationsSustainabilityEntity.Status.NotInLine) {
                }
                str = null;
                warning = null;
                str2 = null;
                str3 = null;
                str4 = null;
                emptyList = CollectionsKt.emptyList();
                return new VMPortfolioPreview.SustainabilityUiState(str != null ? MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0]) : null, warning, new Function1() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit sustainability$lambda$19;
                        sustainability$lambda$19 = VMPortfolioRecommendationPreview.getSustainability$lambda$19(VMPortfolioRecommendationPreview.this, str2, str3, emptyList, str4, (View) obj2);
                        return sustainability$lambda$19;
                    }
                });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSustainability$lambda$19(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, String str, String str2, List list, String str3, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppRouter.navigateTo$default(vMPortfolioRecommendationPreview.appRouter, it.getContext(), new AppRoute.RouteToSuitability(vMPortfolioRecommendationPreview.getPortfolioPreviewTitle(), MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0]), null, null, str2, list, str3, null, null, null), false, 4, null);
        return Unit.INSTANCE;
    }

    public final void fetchCostsAndCharges() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPortfolioRecommendationPreview$fetchCostsAndCharges$1(this, null), 3, null);
    }

    public final void emitCostsAndChargesError() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPortfolioRecommendationPreview$emitCostsAndChargesError$1(this, null), 3, null);
    }

    public final void emitCostsAndCharges() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPortfolioRecommendationPreview$emitCostsAndCharges$1(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getMoreInfoOtherFees(PortfolioRecommendationsCostsAndChargesEntity.Item productTransactionCost) {
        String m17803xaed972ec;
        if (getInvestmentStyle() != InvestmentStyle.Cash) {
            if (getInvestmentAllocation() == InvestmentAllocationEntity.Fixed) {
                int i = WhenMappings.$EnumSwitchMapping$2[getInvestmentStyle().ordinal()];
                if (i == 1) {
                    m17803xaed972ec = MfSSmithersKey.INSTANCE.m17801x85d36f37();
                } else if (i == 2) {
                    m17803xaed972ec = MfSSmithersKey.INSTANCE.m17802x80d5809e();
                }
            } else if (getInvestmentAllocation() == InvestmentAllocationEntity.Managed) {
                int i2 = WhenMappings.$EnumSwitchMapping$2[getInvestmentStyle().ordinal()];
                if (i2 == 1) {
                    m17803xaed972ec = MfSSmithersKey.INSTANCE.m17803xaed972ec();
                } else if (i2 == 2) {
                    m17803xaed972ec = MfSSmithersKey.INSTANCE.m17804x8e73a6d3();
                }
            }
            if (m17803xaed972ec != null) {
                return null;
            }
            MfS.Companion companion = MfS.INSTANCE;
            MfSParam[] mfSParamArr = new MfSParam[1];
            mfSParamArr[0] = new MfSParam(MfSParam.Key.MarketSpreadCost.INSTANCE, productTransactionCost != null ? CostsAndChargesWrapperKt.yearlyPercentage(productTransactionCost) : null);
            return companion.m12700smithersCeaDx_A(m17803xaed972ec, mfSParamArr);
        }
        m17803xaed972ec = null;
        if (m17803xaed972ec != null) {
        }
    }

    public final String getMoreInfoTotalFees() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17800x8bc8f19(), new MfSParam[0]);
    }

    public final void selectCostsAndCharges() {
        if (this._costsAndChargesUiDataFlow.getValue() instanceof CostsAndChargesUiState.Success) {
            emitCostsAndCharges();
        }
    }

    public final void trackCostsAndCharges() {
        this.trackers.trackEvent(new TrackableEvent.PortfolioPreviewFeeBreakdownSelected());
        Trackers.trackScreen$default(this.trackers, TrackableScreen.PortfolioPreviewFeeBreakdown, null, null, null, 8, null);
    }

    public final void fetchPackages() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPortfolioRecommendationPreview$fetchPackages$1(this, null), 3, null);
    }

    public final void fetchConsultant(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPortfolioRecommendationPreview$fetchConsultant$1(this, context, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackagesUiState toUiState(PackageEntity packageEntity, String str, Function0<Unit> function0) {
        int i = WhenMappings.$EnumSwitchMapping$3[packageEntity.getType().ordinal()];
        if (i == 1) {
            return new PackagesUiState(str, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14496getPackagesCoreJxLJQgU(), new MfSParam[0]), PackagesViewModel.INSTANCE.aumRange(packageEntity.getFromAmount(), packageEntity.getToAmount()), R.drawable.illustration_packages_core, function0);
        }
        if (i == 2) {
            return new PackagesUiState(str, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14534getPackagesPremiumJxLJQgU(), new MfSParam[0]), PackagesViewModel.INSTANCE.aumRange(packageEntity.getFromAmount(), packageEntity.getToAmount()), R.drawable.illustration_packages_premium, function0);
        }
        if (i == 3) {
            return new PackagesUiState(str, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14535getPackagesPrivateJxLJQgU(), new MfSParam[0]), PackagesViewModel.INSTANCE.aumRange(packageEntity.getFromAmount(), packageEntity.getToAmount()), R.drawable.illustration_packages_private, function0);
        }
        if (i == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final List<PerformanceHistory> map$lambda$30$toPerformanceHistory(List<ModelPortfolioEntity.HistoricalPerformance> list) {
        List<ModelPortfolioEntity.HistoricalPerformance> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (ModelPortfolioEntity.HistoricalPerformance historicalPerformance : list2) {
            double d = 100;
            arrayList.add(PerformanceHistory.INSTANCE.get(historicalPerformance.getDate(), Double.valueOf((historicalPerformance.getPerformance().doubleValue() - d) / d)));
        }
        return arrayList;
    }

    private static final List<double[]> map$lambda$30$map(List<ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance> list) {
        List<ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new double[]{0.0d, ((ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) it.next()).getExpectedValue().doubleValue()});
        }
        return arrayList;
    }

    private static final IbbotsonInfo map$lambda$30$toIbbotsonInfo(ModelPortfolioEntity.ExpectedPerformances expectedPerformances) {
        return IbbotsonInfo.INSTANCE.get(map$lambda$30$map(expectedPerformances.getMean()), map$lambda$30$map(expectedPerformances.getPercentage0975()), map$lambda$30$map(expectedPerformances.getPercentage0725()), map$lambda$30$map(expectedPerformances.getPercentage0275()), map$lambda$30$map(expectedPerformances.getPercentage0025()));
    }

    private static final PortfolioCompositionEntity map$lambda$30$map$26(List<PortfolioAssetClassEntity> list, List<PortfolioInstrumentEntity> list2) {
        String isin;
        String name;
        String displayName;
        Integer num = (Number) 0;
        PortfolioCommons portfolioCommons = PortfolioCommons.INSTANCE;
        List<PortfolioAssetClassEntity> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (PortfolioAssetClassEntity portfolioAssetClassEntity : list3) {
            String id = portfolioAssetClassEntity.getId();
            String mapFrom = new AssetClassPublicIdMapper().mapFrom(id);
            float floatValue = portfolioAssetClassEntity.getWeight().floatValue();
            ArrayList<PortfolioInstrumentEntity> arrayList2 = new ArrayList();
            for (Object obj : list2) {
                if (Intrinsics.areEqual(((PortfolioInstrumentEntity) obj).getAssetClassId(), id)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (PortfolioInstrumentEntity portfolioInstrumentEntity : arrayList2) {
                String id2 = portfolioInstrumentEntity.getId();
                PortfolioCompositionEntity.Asset.Instrument instrument = null;
                if (id2 != null && (isin = portfolioInstrumentEntity.getIsin()) != null && (name = portfolioInstrumentEntity.getName()) != null && (displayName = portfolioInstrumentEntity.getDisplayName()) != null) {
                    instrument = new PortfolioCompositionEntity.Asset.Instrument(id2, isin, name, displayName, Double.valueOf(0.0d), 0.0d, 0.0d, (Number) 0, (Number) 0, (Number) 0, (Number) 0, null, 2048, null);
                }
                if (instrument != null) {
                    arrayList3.add(instrument);
                }
            }
            arrayList.add(new PortfolioCompositionEntity.Asset(id, mapFrom, floatValue, (Number) 0, arrayList3));
        }
        return new PortfolioCompositionEntity(num, portfolioCommons.sortById(arrayList));
    }

    private static final List<UITheme> map$lambda$30$selectedThemes(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, List<PortfolioComponentEntity> list, List<Theme> list2) {
        List<PortfolioComponentEntity> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((PortfolioComponentEntity) it.next()).getId());
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list2) {
            if (arrayList2.contains(((Theme) obj).getId())) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = arrayList3;
        UIThemeMapper uIThemeMapper = vMPortfolioRecommendationPreview.mUIThemeMapper;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(uIThemeMapper.mapFrom((Theme) it2.next()));
        }
        return arrayList5;
    }

    public final VMPortfolioPreview.PortfolioPreviewState map(ModelPortfolioEntity modelPortfolioEntity, PortfolioRisk portfolioRisk, ModelPortfolioEntity.ExpectedPerformances expectedPerformances, String str, List<Theme> availableThemes) {
        PortfolioCompositionEntity portfolioCompositionEntity;
        String str2;
        PortfolioType portfolioType;
        VMPortfolioPreview.PortfolioPreviewState.CovipAlert covipAlert;
        Intrinsics.checkNotNullParameter(portfolioRisk, "portfolioRisk");
        Intrinsics.checkNotNullParameter(expectedPerformances, "expectedPerformances");
        Intrinsics.checkNotNullParameter(availableThemes, "availableThemes");
        if (modelPortfolioEntity == null) {
            return null;
        }
        String id = modelPortfolioEntity.getId();
        PortfolioType portfolioType2 = getPortfolioType();
        PortfolioManagementType management = getManagement();
        InvestmentAllocationEntity investmentAllocation = getInvestmentAllocation();
        InvestmentStyle investmentStyle = getInvestmentStyle();
        long riskLevel = modelPortfolioEntity.getRiskLevel();
        Long valueOf = Long.valueOf(modelPortfolioEntity.getComplexityLevel());
        int timeHorizon = getTimeHorizon();
        BigDecimal initialAmount = getInitialAmount();
        BigDecimal monthlyContribution = getMonthlyContribution();
        List<PerformanceHistory> map$lambda$30$toPerformanceHistory = map$lambda$30$toPerformanceHistory(modelPortfolioEntity.getHistoricalPerformance());
        IbbotsonInfo map$lambda$30$toIbbotsonInfo = map$lambda$30$toIbbotsonInfo(expectedPerformances);
        PortfolioCompositionEntity map$lambda$30$map$26 = map$lambda$30$map$26(modelPortfolioEntity.getAssetClasses(), modelPortfolioEntity.getInstruments());
        VMPortfolioPreview.PortfolioPreviewState.SippIllustration sippIllustration = getSippIllustration();
        if (str != null) {
            portfolioCompositionEntity = map$lambda$30$map$26;
            str2 = id;
            portfolioType = portfolioType2;
            covipAlert = new VMPortfolioPreview.PortfolioPreviewState.CovipAlert(MfS.INSTANCE.smithers("wizard.component.portfolioPreview.covipRiskComparison." + str, new MfSParam[0]), Intrinsics.areEqual(str, "equal") ? NotificationType.Success.INSTANCE : NotificationType.Info.INSTANCE);
        } else {
            portfolioCompositionEntity = map$lambda$30$map$26;
            str2 = id;
            portfolioType = portfolioType2;
            covipAlert = null;
        }
        return new VMPortfolioPreview.PortfolioPreviewState(str2, portfolioType, management, investmentAllocation, investmentStyle, portfolioRisk, riskLevel, valueOf, timeHorizon, initialAmount, monthlyContribution, map$lambda$30$toPerformanceHistory, map$lambda$30$toIbbotsonInfo, portfolioCompositionEntity, sippIllustration, covipAlert, this.isThematicCreatePortfolioMpoEnabled ? PortfolioComponentsBreakdownView.INSTANCE.uiModelFromComponentEntities(modelPortfolioEntity.getComponents()) : CollectionsKt.emptyList(), this.isThematicCreatePortfolioMpoEnabled ? map$lambda$30$selectedThemes(this, modelPortfolioEntity.getComponents(), availableThemes) : CollectionsKt.emptyList(), modelPortfolioEntity.getExpectedAnnualReturn(), new VMPortfolioRecommendationPreview$map$1$2(this));
    }

    private final VMPortfolioPreview.PortfolioPreviewState.SippIllustration getSippIllustration() {
        Integer retirementYear = getRetirementYear();
        if (retirementYear == null) {
            return null;
        }
        int intValue = retirementYear.intValue();
        IllustrationData illustrationData = getIllustrationData();
        if (illustrationData == null) {
            return null;
        }
        return new VMPortfolioPreview.PortfolioPreviewState.SippIllustration(intValue, getRealContributionsToDate(illustrationData), getPensionWorth(illustrationData), getTaxFree(illustrationData), getAnnuityIncomeWithPCLS(illustrationData));
    }

    private final BigDecimal getRealContributionsToDate(IllustrationData illustrationData) {
        Number realContributionsToDate;
        BigDecimal bigDecimal;
        IllustrationData.AnnualOutcomesContribution annualOutcomesContribution = (IllustrationData.AnnualOutcomesContribution) CollectionsKt.lastOrNull((List) illustrationData.getAnnualOutcomesContributions());
        if (annualOutcomesContribution != null && (realContributionsToDate = annualOutcomesContribution.getRealContributionsToDate()) != null && (bigDecimal = isNotAttached.bigDecimal(realContributionsToDate)) != null) {
            return bigDecimal;
        }
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        return ZERO;
    }

    private final BigDecimal getPensionWorth(IllustrationData illustrationData) {
        return isNotAttached.bigDecimal(illustrationData.getMediumProjectedBenefitsAtRetirement().getTotalAmount());
    }

    private final BigDecimal getTaxFree(IllustrationData illustrationData) {
        return isNotAttached.bigDecimal(illustrationData.getMediumProjectedBenefitsAtRetirement().getPensionCommencementLumpSum());
    }

    private final BigDecimal getAnnuityIncomeWithPCLS(IllustrationData illustrationData) {
        return isNotAttached.bigDecimal(illustrationData.getMediumProjectedBenefitsAtRetirement().getAnnuityIncomeWithPensionCommencementLumpSum());
    }
}
