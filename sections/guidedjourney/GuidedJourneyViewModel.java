package com.moneyfarm.sections.guidedjourney;

import android.content.res.AssetManager;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.google.gson.reflect.TypeToken;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.guidedjourney.GuidedJourneyRoute;
import com.moneyfarm.sections.guidedjourney.GuidedJourneyType;
import com.moneyfarm.sections.guidedjourney.model.Option;
import com.moneyfarm.sections.guidedjourney.model.Step;
import com.moneyfarm.sections.guidedjourney.shared.Icon;
import com.moneyfarm.sections.guidedjourney.shared.Illustration;
import com.moneyfarm.sections.guidedjourney.shared.OptionStyle;
import com.moneyfarm.sections.guidedjourney.shared.Parameter;
import com.moneyfarm.sections.guidedjourney.shared.StepStyle;
import com.moneyfarm.sections.guidedjourney.uimodel.UiFeature;
import com.moneyfarm.sections.guidedjourney.uimodel.UiOption;
import com.moneyfarm.sections.guidedjourney.uimodel.UiStep;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import io.jsonwebtoken.JwsHeader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;

/* compiled from: GuidedJourneyViewModel.kt */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020 H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u0006\u0010,\u001a\u00020-J\b\u0010.\u001a\u00020-H\u0007J\u0010\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020 H\u0007J\u0010\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020+H\u0002J\u0012\u00103\u001a\u0004\u0018\u00010 2\u0006\u00104\u001a\u00020 H\u0007J\f\u00105\u001a\u000206*\u000207H\u0007J\f\u00108\u001a\u000209*\u00020:H\u0007J\f\u0010;\u001a\u00020<*\u00020=H\u0007R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000¨\u0006>²\u0006\n\u0010?\u001a\u00020 X\u008a\u0084\u0002²\u0006\n\u0010@\u001a\u00020 X\u008a\u0084\u0002²\u0006\n\u0010A\u001a\u00020 X\u008a\u0084\u0002²\u0006\n\u0010B\u001a\u00020 X\u008a\u0084\u0002²\u0006\n\u0010C\u001a\u00020 X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyViewModel;", "Lcom/moneyfarm/MfViewModel;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyRoute;", "args", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyFragmentArgs;", "assets", "Landroid/content/res/AssetManager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyFragmentArgs;Landroid/content/res/AssetManager;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "getArgs", "()Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyFragmentArgs;", "guidedJourneyEntryPoint", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType$EntryPoint;", "_uiFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep;", "uiFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "getStartedRouteChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "getStartedRouteFlow", "Lkotlinx/coroutines/flow/Flow;", "getGetStartedRouteFlow", "()Lkotlinx/coroutines/flow/Flow;", "trackingEntryPoint", "", "trackingStepId", "parseStep", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "entryPoint", "keysPrefix", TypedValues.AttributesType.S_TARGET, "ctaIsAvailable", "", "productType", "Lcom/moneyfarm/sections/guidedjourney/model/Step$Goal;", "onStart", "", "onComplete", "onOptionSelected", "optionId", "handleStepGoal", "goal", "takeIfValid", "key", "asIconInterface", "Lcom/moneyfarm/ds/IconInterface;", "Lcom/moneyfarm/sections/guidedjourney/shared/Icon;", "asDrawableRes", "", "Lcom/moneyfarm/sections/guidedjourney/shared/Illustration;", "get", "Lcom/moneyfarm/i18n/MfSParam;", "Lcom/moneyfarm/sections/guidedjourney/shared/Parameter;", "app_playStoreRelease", "stepTitleKey", "stepSubtitleKey", "stepCaptionKey", "optionTitleKey", "optionSubtitleKey"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GuidedJourneyViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<UiStep> _uiFlow;
    private final GuidedJourneyFragmentArgs args;
    private final AssetManager assets;
    private final Channel<AppRoute.RouteTo> getStartedRouteChannel;
    private final Flow<AppRoute.RouteTo> getStartedRouteFlow;
    private final GuidedJourneyType.EntryPoint guidedJourneyEntryPoint;
    private final NavigationFlow<GuidedJourneyRoute> navigationFlow;
    private final Trackers trackers;
    private String trackingEntryPoint;
    private String trackingStepId;
    private final StateFlow<UiStep> uiFlow;

    /* compiled from: GuidedJourneyViewModel.kt */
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
        public static final /* synthetic */ int[] $EnumSwitchMapping$7;

        static {
            int[] iArr = new int[Option.Tag.Style.values().length];
            try {
                iArr[Option.Tag.Style.Info.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[StepStyle.values().length];
            try {
                iArr2[StepStyle.Collection.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[StepStyle.Form.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[StepStyle.Info.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[StepStyle.Recommendation.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Step.Goal.values().length];
            try {
                iArr3[Step.Goal.GiaShareInvesting.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Step.Goal.IsaShareInvesting.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[Step.Goal.GiaCash.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[Step.Goal.GiaManaged.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[Step.Goal.IsaCash.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[Step.Goal.IsaCashNew.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[Step.Goal.IsaManaged.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[Step.Goal.Jisa.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[Step.Goal.LifeInsurance.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[Step.Goal.Pip.ordinal()] = 10;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[Step.Goal.Sipp.ordinal()] = 11;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[Step.Goal.SippTransfer.ordinal()] = 12;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[GuidedJourneyType.EntryPoint.values().length];
            try {
                iArr4[GuidedJourneyType.EntryPoint.Explore.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[GuidedJourneyType.EntryPoint.GetStarted.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[Icon.values().length];
            try {
                iArr5[Icon.AnalyticsUp.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr5[Icon.ArrowGrowth.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr5[Icon.ChartLine.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[Icon.ChartPieAlt.ordinal()] = 4;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[Icon.Coins.ordinal()] = 5;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[Icon.Compass.ordinal()] = 6;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[Icon.Couple.ordinal()] = 7;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[Icon.Crosshair.ordinal()] = 8;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr5[Icon.Estate.ordinal()] = 9;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr5[Icon.Exchange.ordinal()] = 10;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr5[Icon.Expert.ordinal()] = 11;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr5[Icon.Gift.ordinal()] = 12;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr5[Icon.Hourglass.ordinal()] = 13;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr5[Icon.Kid.ordinal()] = 14;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr5[Icon.Lock.ordinal()] = 15;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr5[Icon.MoneyInsert.ordinal()] = 16;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr5[Icon.MoneyStack.ordinal()] = 17;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr5[Icon.MoneyWithdrawal.ordinal()] = 18;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr5[Icon.ShieldCheck.ordinal()] = 19;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr5[Icon.ShoppingCartAlt.ordinal()] = 20;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr5[Icon.SlidersVAlt.ordinal()] = 21;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr5[Icon.Umbrella.ordinal()] = 22;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr5[Icon.Wallet02.ordinal()] = 23;
            } catch (NoSuchFieldError unused42) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[Illustration.values().length];
            try {
                iArr6[Illustration.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr6[Illustration.GIA_CASH.ordinal()] = 2;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr6[Illustration.GIA_SHARE_INVESTING_IT.ordinal()] = 3;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr6[Illustration.ISA.ordinal()] = 4;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr6[Illustration.ISA_CASH.ordinal()] = 5;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr6[Illustration.JISA.ordinal()] = 6;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr6[Illustration.LIFE_INSURANCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr6[Illustration.PIP.ordinal()] = 8;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr6[Illustration.SIPP.ordinal()] = 9;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr6[Illustration.SIPP_TRANSFER.ordinal()] = 10;
            } catch (NoSuchFieldError unused52) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[Parameter.Placeholder.values().length];
            try {
                iArr7[Parameter.Placeholder.Value.ordinal()] = 1;
            } catch (NoSuchFieldError unused53) {
            }
            $EnumSwitchMapping$6 = iArr7;
            int[] iArr8 = new int[Parameter.Resolver.values().length];
            try {
                iArr8[Parameter.Resolver.IsaCashInterestRate.ordinal()] = 1;
            } catch (NoSuchFieldError unused54) {
            }
            $EnumSwitchMapping$7 = iArr8;
        }
    }

    public final GuidedJourneyFragmentArgs getArgs() {
        return this.args;
    }

    public GuidedJourneyViewModel(NavigationFlow<GuidedJourneyRoute> navigationFlow, GuidedJourneyFragmentArgs args, AssetManager assets, Trackers trackers) {
        GuidedJourneyType.EntryPoint entryPoint;
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.navigationFlow = navigationFlow;
        this.args = args;
        this.assets = assets;
        this.trackers = trackers;
        String entryPoint2 = args.getEntryPoint();
        GuidedJourneyType.EntryPoint[] values = GuidedJourneyType.EntryPoint.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                entryPoint = null;
                break;
            }
            entryPoint = values[i];
            GuidedJourneyType.EntryPoint entryPoint3 = entryPoint;
            if (entryPoint2 != null && StringsKt.equals(entryPoint2, entryPoint3.getKey(), true)) {
                break;
            } else {
                i++;
            }
        }
        GuidedJourneyType.EntryPoint entryPoint4 = entryPoint;
        if (entryPoint4 == null) {
            throw new IllegalStateException("Unknown entry point");
        }
        this.guidedJourneyEntryPoint = entryPoint4;
        PlatformEntity platform = this.args.getPlatform();
        Intrinsics.checkNotNullExpressionValue(platform, "getPlatform(...)");
        String entryPoint5 = this.args.getEntryPoint();
        Intrinsics.checkNotNullExpressionValue(entryPoint5, "getEntryPoint(...)");
        String keysPrefix = this.args.getKeysPrefix();
        Intrinsics.checkNotNullExpressionValue(keysPrefix, "getKeysPrefix(...)");
        String target = this.args.getTarget();
        Intrinsics.checkNotNullExpressionValue(target, "getTarget(...)");
        MutableStateFlow<UiStep> MutableStateFlow = StateFlowKt.MutableStateFlow(parseStep(platform, entryPoint5, keysPrefix, target));
        this._uiFlow = MutableStateFlow;
        this.uiFlow = FlowKt.asStateFlow(MutableStateFlow);
        Channel<AppRoute.RouteTo> Channel$default = ChannelKt.Channel$default(0, null, null, 6, null);
        this.getStartedRouteChannel = Channel$default;
        this.getStartedRouteFlow = FlowKt.receiveAsFlow(Channel$default);
    }

    public final StateFlow<UiStep> getUiFlow() {
        return this.uiFlow;
    }

    public final Flow<AppRoute.RouteTo> getGetStartedRouteFlow() {
        return this.getStartedRouteFlow;
    }

    private final UiStep parseStep(final PlatformEntity platform, final String entryPoint, final String keysPrefix, String target) {
        Object m22924constructorimpl;
        ArrayList arrayList;
        ArrayList arrayList2;
        MfSParam[] mfSParamArr;
        List<Parameter> list;
        SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
        InputStream open = this.assets.open("guidedJourneys/" + target);
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Type type = new TypeToken<Step>() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyViewModel$parseStep$$inlined$deserializeStreamWithFallback$default$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            try {
                Result.Companion companion = Result.INSTANCE;
                Json kotlinxJson = serializationUtils.getKotlinxJson();
                kotlinxJson.getSerializersModule();
                m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.decodeFromString(Step.INSTANCE.serializer(), readText));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
            }
            Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
            if (m22927exceptionOrNullimpl != null) {
                Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(readText, type);
                SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                String simpleName = Reflection.getOrCreateKotlinClass(Step.class).getSimpleName();
                if (simpleName == null) {
                    simpleName = "Unknown";
                }
                SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl, null, fromJson, null, 40, null);
                m22924constructorimpl = fromJson;
            }
            final Step step = (Step) m22924constructorimpl;
            this.trackingEntryPoint = entryPoint;
            String trackingId = step.getTrackingId();
            if (trackingId == null) {
                trackingId = step.getId();
            }
            this.trackingStepId = trackingId;
            Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String parseStep$lambda$20$lambda$0;
                    parseStep$lambda$20$lambda$0 = GuidedJourneyViewModel.parseStep$lambda$20$lambda$0(keysPrefix, step);
                    return parseStep$lambda$20$lambda$0;
                }
            });
            Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyViewModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String parseStep$lambda$20$lambda$2;
                    parseStep$lambda$20$lambda$2 = GuidedJourneyViewModel.parseStep$lambda$20$lambda$2(keysPrefix, step);
                    return parseStep$lambda$20$lambda$2;
                }
            });
            Lazy lazy3 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyViewModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String parseStep$lambda$20$lambda$4;
                    parseStep$lambda$20$lambda$4 = GuidedJourneyViewModel.parseStep$lambda$20$lambda$4(keysPrefix, step);
                    return parseStep$lambda$20$lambda$4;
                }
            });
            int i = WhenMappings.$EnumSwitchMapping$1[step.getStyle().ordinal()];
            int i2 = 1;
            int i3 = 10;
            int i4 = 0;
            if (i == 1 || i == 2) {
                if (step.getOptions() == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                String id = step.getId();
                StepStyle style = step.getStyle();
                String smithers = MfS.INSTANCE.smithers(parseStep$lambda$20$lambda$1(lazy), new MfSParam[0]);
                List<Option> options = step.getOptions();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(options, 10));
                for (final Option option : options) {
                    Lazy lazy4 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyViewModel$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String parseStep$lambda$20$lambda$12$lambda$6;
                            parseStep$lambda$20$lambda$12$lambda$6 = GuidedJourneyViewModel.parseStep$lambda$20$lambda$12$lambda$6(keysPrefix, step, option);
                            return parseStep$lambda$20$lambda$12$lambda$6;
                        }
                    });
                    Lazy lazy5 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyViewModel$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String parseStep$lambda$20$lambda$12$lambda$8;
                            parseStep$lambda$20$lambda$12$lambda$8 = GuidedJourneyViewModel.parseStep$lambda$20$lambda$12$lambda$8(keysPrefix, step, option);
                            return parseStep$lambda$20$lambda$12$lambda$8;
                        }
                    });
                    String id2 = option.getId();
                    OptionStyle style2 = option.getStyle();
                    String takeIfValid = takeIfValid(parseStep$lambda$20$lambda$12$lambda$7(lazy4));
                    String takeIfValid2 = takeIfValid(parseStep$lambda$20$lambda$12$lambda$9(lazy5));
                    Icon icon = option.getIcon();
                    IconInterface asIconInterface = icon != null ? asIconInterface(icon) : null;
                    List<Option.Tag> tags = option.getTags();
                    if (tags != null) {
                        List<Option.Tag> list2 = tags;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        for (Option.Tag tag : list2) {
                            if (WhenMappings.$EnumSwitchMapping$0[tag.getStyle().ordinal()] != i2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            arrayList4.add(new Tag(MfTag.Style.Info, MfS.INSTANCE.smithers(tag.getLabelKey(), new MfSParam[0]), null, 4, null));
                            i2 = 1;
                        }
                        arrayList2 = arrayList4;
                    } else {
                        arrayList2 = null;
                    }
                    arrayList3.add(new UiOption(id2, style2, takeIfValid, takeIfValid2, asIconInterface, arrayList2, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyViewModel$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit parseStep$lambda$20$lambda$12$lambda$11;
                            parseStep$lambda$20$lambda$12$lambda$11 = GuidedJourneyViewModel.parseStep$lambda$20$lambda$12$lambda$11(Option.this, this, platform, entryPoint, keysPrefix);
                            return parseStep$lambda$20$lambda$12$lambda$11;
                        }
                    }));
                    i2 = 1;
                }
                ArrayList arrayList5 = arrayList3;
                List<String> alertIds = step.getAlertIds();
                if (alertIds != null) {
                    ArrayList arrayList6 = new ArrayList();
                    for (String str : alertIds) {
                        String takeIfValid3 = takeIfValid(keysPrefix + FileUtils.HIDDEN_PREFIX + step.getId() + FileUtils.HIDDEN_PREFIX + str + ".label");
                        if (takeIfValid3 != null) {
                            arrayList6.add(takeIfValid3);
                        }
                    }
                    ArrayList arrayList7 = arrayList6;
                    if (!arrayList7.isEmpty()) {
                        arrayList = arrayList7;
                        return new UiStep.StepWithOptionList(id, style, smithers, arrayList5, arrayList);
                    }
                }
                arrayList = null;
                return new UiStep.StepWithOptionList(id, style, smithers, arrayList5, arrayList);
            }
            if (i == 3) {
                if (step.getCta() != null) {
                    return new UiStep.StepWithInfo(step.getId(), step.getStyle(), MfS.INSTANCE.smithers(parseStep$lambda$20$lambda$1(lazy), new MfSParam[0]), MfS.INSTANCE.smithers(parseStep$lambda$20$lambda$3(lazy2), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyViewModel$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit parseStep$lambda$20$lambda$15;
                            parseStep$lambda$20$lambda$15 = GuidedJourneyViewModel.parseStep$lambda$20$lambda$15(Step.this, this, platform, entryPoint, keysPrefix);
                            return parseStep$lambda$20$lambda$15;
                        }
                    });
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (step.getIllustration() == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            if (step.getFeatureIcons() == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            final Step.Goal goal = step.getGoal();
            if (goal == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            String id3 = step.getId();
            StepStyle style3 = step.getStyle();
            String smithers2 = MfS.INSTANCE.smithers(parseStep$lambda$20$lambda$1(lazy), new MfSParam[0]);
            String takeIfValid4 = takeIfValid(parseStep$lambda$20$lambda$3(lazy2));
            String takeIfValid5 = takeIfValid(parseStep$lambda$20$lambda$5(lazy3));
            int asDrawableRes = asDrawableRes(step.getIllustration());
            List<Icon> featureIcons = step.getFeatureIcons();
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(featureIcons, 10));
            int i5 = 0;
            for (Object obj : featureIcons) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Icon icon2 = (Icon) obj;
                Map<String, List<Parameter>> featureParams = step.getFeatureParams();
                if (featureParams != null && (list = featureParams.get(String.valueOf(i6))) != null) {
                    List<Parameter> list3 = list;
                    ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, i3));
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList9.add(get((Parameter) it.next()));
                    }
                    mfSParamArr = (MfSParam[]) arrayList9.toArray(new MfSParam[i4]);
                    if (mfSParamArr != null) {
                        arrayList8.add(new UiFeature(MfS.INSTANCE.smithers(keysPrefix + FileUtils.HIDDEN_PREFIX + step.getId() + ".features." + i6, (MfSParam[]) Arrays.copyOf(mfSParamArr, mfSParamArr.length)), asIconInterface(icon2)));
                        i5 = i6;
                        i3 = 10;
                        i4 = 0;
                    }
                }
                mfSParamArr = new MfSParam[i4];
                arrayList8.add(new UiFeature(MfS.INSTANCE.smithers(keysPrefix + FileUtils.HIDDEN_PREFIX + step.getId() + ".features." + i6, (MfSParam[]) Arrays.copyOf(mfSParamArr, mfSParamArr.length)), asIconInterface(icon2)));
                i5 = i6;
                i3 = 10;
                i4 = 0;
            }
            return new UiStep.StepWithSummary(id3, style3, smithers2, takeIfValid4, takeIfValid5, asDrawableRes, arrayList8, new UiStep.StepWithSummary.PageCommons(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14145getJourneyGoalProductHeadingJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14146getJourneyGoalProductRestartLabelJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14147getJourneyGoalProductRestartLinkJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyViewModel$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit parseStep$lambda$20$lambda$18;
                    parseStep$lambda$20$lambda$18 = GuidedJourneyViewModel.parseStep$lambda$20$lambda$18(PlatformEntity.this, this, entryPoint, keysPrefix);
                    return parseStep$lambda$20$lambda$18;
                }
            }), ctaIsAvailable(goal) ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14144getJourneyGoalProductCtaCreateJxLJQgU(), new MfSParam[0]) : null, ctaIsAvailable(goal) ? new Function0() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyViewModel$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit parseStep$lambda$20$lambda$19;
                    parseStep$lambda$20$lambda$19 = GuidedJourneyViewModel.parseStep$lambda$20$lambda$19(GuidedJourneyViewModel.this, goal);
                    return parseStep$lambda$20$lambda$19;
                }
            } : null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(bufferedReader, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseStep$lambda$20$lambda$0(String str, Step step) {
        return str + FileUtils.HIDDEN_PREFIX + step.getId() + ".page.title";
    }

    private static final String parseStep$lambda$20$lambda$1(Lazy<String> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseStep$lambda$20$lambda$2(String str, Step step) {
        return str + FileUtils.HIDDEN_PREFIX + step.getId() + ".page.subtitle";
    }

    private static final String parseStep$lambda$20$lambda$3(Lazy<String> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseStep$lambda$20$lambda$4(String str, Step step) {
        return str + FileUtils.HIDDEN_PREFIX + step.getId() + ".page.caption";
    }

    private static final String parseStep$lambda$20$lambda$5(Lazy<String> lazy) {
        return lazy.getValue();
    }

    private static final void parseStep$lambda$20$handleTarget(GuidedJourneyViewModel guidedJourneyViewModel, PlatformEntity platformEntity, String str, String str2, String str3, String str4) {
        guidedJourneyViewModel.onOptionSelected(str3);
        guidedJourneyViewModel.onComplete();
        NavigationFlow.goToRoute$default(guidedJourneyViewModel.navigationFlow, new GuidedJourneyRoute.Step(platformEntity, str, str2, str4), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseStep$lambda$20$lambda$12$lambda$6(String str, Step step, Option option) {
        return str + FileUtils.HIDDEN_PREFIX + step.getId() + FileUtils.HIDDEN_PREFIX + option.getId() + ".title";
    }

    private static final String parseStep$lambda$20$lambda$12$lambda$7(Lazy<String> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseStep$lambda$20$lambda$12$lambda$8(String str, Step step, Option option) {
        return str + FileUtils.HIDDEN_PREFIX + step.getId() + FileUtils.HIDDEN_PREFIX + option.getId() + ".subtitle";
    }

    private static final String parseStep$lambda$20$lambda$12$lambda$9(Lazy<String> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit parseStep$lambda$20$lambda$12$lambda$11(Option option, GuidedJourneyViewModel guidedJourneyViewModel, PlatformEntity platformEntity, String str, String str2) {
        parseStep$lambda$20$handleTarget(guidedJourneyViewModel, platformEntity, str, str2, option.getId(), option.getTarget());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit parseStep$lambda$20$lambda$15(Step step, GuidedJourneyViewModel guidedJourneyViewModel, PlatformEntity platformEntity, String str, String str2) {
        parseStep$lambda$20$handleTarget(guidedJourneyViewModel, platformEntity, str, str2, step.getCta().getId(), step.getCta().getTarget());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit parseStep$lambda$20$lambda$18(PlatformEntity platformEntity, GuidedJourneyViewModel guidedJourneyViewModel, String str, String str2) {
        guidedJourneyViewModel.navigationFlow.goBackToRoute(new GuidedJourneyRoute.Root(platformEntity, str, str2, new GuidedJourneyType.Explore(platformEntity).getTarget()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit parseStep$lambda$20$lambda$19(GuidedJourneyViewModel guidedJourneyViewModel, Step.Goal goal) {
        guidedJourneyViewModel.handleStepGoal(goal);
        return Unit.INSTANCE;
    }

    private final boolean ctaIsAvailable(Step.Goal productType) {
        switch (WhenMappings.$EnumSwitchMapping$2[productType.ordinal()]) {
            case 1:
            case 2:
                return FeatureProviders.INSTANCE.isEnabled(new Feature.XOProducts());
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
                return true;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void onStart() {
        Trackers trackers = this.trackers;
        String str = this.trackingEntryPoint;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackingEntryPoint");
            str = null;
        }
        String str3 = this.trackingStepId;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackingStepId");
        } else {
            str2 = str3;
        }
        trackers.trackEvent(new TrackableEvent.JourneyStepStarted(str, str2));
    }

    public final void onComplete() {
        Trackers trackers = this.trackers;
        String str = this.trackingEntryPoint;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackingEntryPoint");
            str = null;
        }
        String str3 = this.trackingStepId;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackingStepId");
        } else {
            str2 = str3;
        }
        trackers.trackEvent(new TrackableEvent.JourneyStepCompleted(str, str2));
    }

    public final void onOptionSelected(String optionId) {
        Intrinsics.checkNotNullParameter(optionId, "optionId");
        Trackers trackers = this.trackers;
        String str = this.trackingEntryPoint;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackingEntryPoint");
            str = null;
        }
        String str3 = this.trackingStepId;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackingStepId");
        } else {
            str2 = str3;
        }
        trackers.trackEvent(new TrackableEvent.JourneyStepOptionSelected(str, str2, optionId));
    }

    private final void handleStepGoal(Step.Goal goal) {
        AppRoute.RouteToNewProductIntroPage routeToNewProductIntroPage;
        switch (WhenMappings.$EnumSwitchMapping$2[goal.ordinal()]) {
            case 1:
                routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.GIA_XO, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null);
                break;
            case 2:
                routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA_XO, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null);
                break;
            case 3:
            case 4:
                routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.GIA, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null);
                break;
            case 5:
            case 7:
                routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null);
                break;
            case 6:
                routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA_CASH, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null);
                break;
            case 8:
                routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.JISA, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null);
                break;
            case 9:
                routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.LIFE_INSURANCE, (this.guidedJourneyEntryPoint == GuidedJourneyType.EntryPoint.Explore && FeatureProviders.INSTANCE.isEnabled(new Feature.LifeInsuranceEnabled())) ? AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation : null, null, null, 12, null);
                break;
            case 10:
                routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.PIP, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null);
                break;
            case 11:
                routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.SIPP, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null);
                break;
            case 12:
                routeToNewProductIntroPage = new AppRoute.RouteToPension(AppRoute.RouteToPension.Variant.FindCheckAndTransfer);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int i = WhenMappings.$EnumSwitchMapping$3[this.guidedJourneyEntryPoint.ordinal()];
        if (i == 1) {
            getMAppRouterNavigationLiveEvent().postValue(routeToNewProductIntroPage);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            ChannelResult.m24457boximpl(this.getStartedRouteChannel.mo9388trySendJP2dKIU(routeToNewProductIntroPage));
        }
    }

    public final String takeIfValid(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String smithers = MfS.INSTANCE.smithers(key, new MfSParam[0]);
        if (smithers.length() <= 0 || Intrinsics.areEqual(smithers, key)) {
            return null;
        }
        return smithers;
    }

    public final IconInterface asIconInterface(Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$4[icon.ordinal()]) {
            case 1:
                return HugeIcons.INSTANCE.getIcon("analytics-up");
            case 2:
                return HugeIcons.INSTANCE.getIcon("auto-conversations");
            case 3:
                return HugeIcons.INSTANCE.getIcon("chart-evaluation");
            case 4:
                return HugeIcons.INSTANCE.getIcon("pie-chart");
            case 5:
                return HugeIcons.INSTANCE.getIcon("coins-01");
            case 6:
                return HugeIcons.INSTANCE.getIcon("discover-circle");
            case 7:
                return HugeIcons.INSTANCE.getIcon("user-multiple-02");
            case 8:
                return HugeIcons.INSTANCE.getIcon("target-02");
            case 9:
                return HugeIcons.INSTANCE.getIcon("house-04");
            case 10:
                return HugeIcons.INSTANCE.getIcon("arrow-data-transfer-horizontal");
            case 11:
                return HugeIcons.INSTANCE.getIcon("user-account");
            case 12:
                return HugeIcons.INSTANCE.getIcon("gift");
            case 13:
                return HugeIcons.INSTANCE.getIcon("hourglass");
            case 14:
                return HugeIcons.INSTANCE.getIcon(JwsHeader.KEY_ID);
            case 15:
                return HugeIcons.INSTANCE.getIcon("square-lock-02");
            case 16:
                return HugeIcons.INSTANCE.getIcon("payment-success-01");
            case 17:
                return HugeIcons.INSTANCE.getIcon("money-add-01");
            case 18:
                return HugeIcons.INSTANCE.getIcon("reverse-withdrawal-01");
            case 19:
                return HugeIcons.INSTANCE.getIcon("shield-01");
            case 20:
                return HugeIcons.INSTANCE.getIcon("shopping-cart-01");
            case 21:
                return HugeIcons.INSTANCE.getIcon("filter-vertical");
            case 22:
                return HugeIcons.INSTANCE.getIcon("umbrella");
            case 23:
                return HugeIcons.INSTANCE.getIcon("wallet-02");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final int asDrawableRes(Illustration illustration) {
        Intrinsics.checkNotNullParameter(illustration, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$5[illustration.ordinal()]) {
            case 1:
                return R.drawable.product_illustration_gia_small;
            case 2:
                return R.drawable.interest_illustration_liquidity_plus;
            case 3:
                return R.drawable.product_illustration_gia_xo_it_small;
            case 4:
                return R.drawable.product_illustration_isa_small;
            case 5:
                return R.drawable.product_illustration_isa_cash_small;
            case 6:
                return R.drawable.product_illustration_jisa_small;
            case 7:
                return R.drawable.product_illustration_insurance_small;
            case 8:
                return R.drawable.product_illustration_pension_small;
            case 9:
                return R.drawable.product_illustration_pension_small;
            case 10:
                return R.drawable.ic_pension_find_check_transfer;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final MfSParam get(Parameter parameter) {
        Intrinsics.checkNotNullParameter(parameter, "<this>");
        if (WhenMappings.$EnumSwitchMapping$6[parameter.getPlaceholder().ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        MfSParam.Key.Value value = MfSParam.Key.Value.INSTANCE;
        if (WhenMappings.$EnumSwitchMapping$7[parameter.getResolver().ordinal()] == 1) {
            return new MfSParam(value, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14126getIsaCashInterestRateJxLJQgU(), new MfSParam[0]));
        }
        throw new NoWhenBranchMatchedException();
    }
}
