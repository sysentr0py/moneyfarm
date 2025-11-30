package com.moneyfarm.sections.productintrov3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.IntentCompat;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroScreenKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.serialization.MissingFieldException;

/* compiled from: ProductIntroActivity.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014R\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000bX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/ProductIntroActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "getProductIntroType", "()Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "productIntroType$delegate", "Lkotlin/Lazy;", "restoreSavedInstanceState", "", "getRestoreSavedInstanceState", "()Z", "edgeToEdgeContent", "getEdgeToEdgeContent", "alertDialog", "Landroidx/appcompat/app/AlertDialog;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease", "loading"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroActivity extends MfAbsPinActivity {
    private static final String PRODUCT_INTRO_TYPE = "type";
    private AlertDialog alertDialog;

    /* renamed from: productIntroType$delegate, reason: from kotlin metadata */
    private final Lazy productIntroType = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroActivity$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ProductIntroType productIntroType_delegate$lambda$0;
            productIntroType_delegate$lambda$0 = ProductIntroActivity.productIntroType_delegate$lambda$0(ProductIntroActivity.this);
            return productIntroType_delegate$lambda$0;
        }
    });
    private final boolean restoreSavedInstanceState = true;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ProductIntroActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductIntroType.values().length];
            try {
                iArr[ProductIntroType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductIntroType.GIA_XO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductIntroType.ISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductIntroType.ISA_CASH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProductIntroType.ISA_XO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProductIntroType.JISA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProductIntroType.PIP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProductIntroType.SIPP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProductIntroType.SIPPv2.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProductIntroType.GIA_ADVICE_AND_EXECUTION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProductIntroType.LIFE_INSURANCE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEdgeToEdgeContent() {
        return true;
    }

    private final ProductIntroType getProductIntroType() {
        return (ProductIntroType) this.productIntroType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductIntroType productIntroType_delegate$lambda$0(ProductIntroActivity productIntroActivity) {
        return (ProductIntroType) IntentCompat.getSerializableExtra(productIntroActivity.getIntent(), "type", ProductIntroType.class);
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getRestoreSavedInstanceState() {
        return this.restoreSavedInstanceState;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(73097851, true, new Function2() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$8;
                onCreate$lambda$8 = ProductIntroActivity.onCreate$lambda$8(ProductIntroActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$8;
            }
        }), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$8(final ProductIntroActivity productIntroActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C43@1750L2474,43@1735L2489:ProductIntroActivity.kt#guwn91");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(73097851, i, -1, "com.moneyfarm.sections.productintrov3.ProductIntroActivity.onCreate.<anonymous> (ProductIntroActivity.kt:43)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1729610487, true, new Function2() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$8$lambda$7;
                    onCreate$lambda$8$lambda$7 = ProductIntroActivity.onCreate$lambda$8$lambda$7(ProductIntroActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$8$lambda$7(final ProductIntroActivity productIntroActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@1784L2426,44@1768L2442:ProductIntroActivity.kt#guwn91");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1729610487, i, -1, "com.moneyfarm.sections.productintrov3.ProductIntroActivity.onCreate.<anonymous>.<anonymous> (ProductIntroActivity.kt:44)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-235128361, true, new Function2() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$8$lambda$7$lambda$6;
                    onCreate$lambda$8$lambda$7$lambda$6 = ProductIntroActivity.onCreate$lambda$8$lambda$7$lambda$6(ProductIntroActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$8$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$8$lambda$7$lambda$6(ProductIntroActivity productIntroActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C45@1821L34,47@1897L1195,74@3114L1078:ProductIntroActivity.kt#guwn91");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-235128361, i, -1, "com.moneyfarm.sections.productintrov3.ProductIntroActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (ProductIntroActivity.kt:45)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1674912985, "CC(remember):ProductIntroActivity.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1674916578, "CC(remember):ProductIntroActivity.kt#9igjgp");
            ProductIntroActivity$onCreate$1$1$1$feesCollector$1$1 rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new ProductIntroActivity$onCreate$1$1$1$feesCollector$1$1(productIntroActivity, mutableState);
                composer.updateRememberedValue(rememberedValue2);
            }
            FlowCollector flowCollector = (FlowCollector) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 630399413, "C:ProductIntroActivity.kt#guwn91");
            ProductIntroType productIntroType = productIntroActivity.getProductIntroType();
            switch (productIntroType != null ? WhenMappings.$EnumSwitchMapping$0[productIntroType.ordinal()] : -1) {
                case -1:
                    composer.startReplaceGroup(1267287065);
                    composer.endReplaceGroup();
                    throw new MissingFieldException((List<String>) CollectionsKt.listOf("type"), "Missing product intro field type!");
                case 0:
                default:
                    composer.startReplaceGroup(1267261454);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                case 1:
                    composer.startReplaceGroup(1267263011);
                    composer.endReplaceGroup();
                    throw new NotImplementedError(null, 1, null);
                case 2:
                    composer.startReplaceGroup(1267264995);
                    composer.endReplaceGroup();
                    throw new NotImplementedError(null, 1, null);
                case 3:
                    composer.startReplaceGroup(1267266883);
                    composer.endReplaceGroup();
                    throw new NotImplementedError(null, 1, null);
                case 4:
                    composer.startReplaceGroup(1267268931);
                    composer.endReplaceGroup();
                    throw new NotImplementedError(null, 1, null);
                case 5:
                    composer.startReplaceGroup(1267270915);
                    composer.endReplaceGroup();
                    throw new NotImplementedError(null, 1, null);
                case 6:
                    composer.startReplaceGroup(1267272835);
                    composer.endReplaceGroup();
                    throw new NotImplementedError(null, 1, null);
                case 7:
                    composer.startReplaceGroup(1267274723);
                    composer.endReplaceGroup();
                    throw new NotImplementedError(null, 1, null);
                case 8:
                    composer.startReplaceGroup(1267276643);
                    composer.endReplaceGroup();
                    throw new NotImplementedError(null, 1, null);
                case 9:
                    composer.startReplaceGroup(1267278695);
                    ComposerKt.sourceInformation(composer, "86@3791L74");
                    SippV2IntroScreenKt.SippV2ProductIntroScreen(flowCollector, null, null, onCreate$lambda$8$lambda$7$lambda$6$lambda$2(mutableState), composer, 0, 6);
                    composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        break;
                    }
                    break;
                case 10:
                    composer.startReplaceGroup(1267283363);
                    composer.endReplaceGroup();
                    throw new NotImplementedError(null, 1, null);
                case 11:
                    composer.startReplaceGroup(1267285603);
                    composer.endReplaceGroup();
                    throw new NotImplementedError(null, 1, null);
            }
        }
        return Unit.INSTANCE;
    }

    private static final boolean onCreate$lambda$8$lambda$7$lambda$6$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$8$lambda$7$lambda$6$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* compiled from: ProductIntroActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/ProductIntroActivity$Companion;", "", "<init>", "()V", "PRODUCT_INTRO_TYPE", "", "launch", "", "context", "Landroid/content/Context;", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, ProductIntroType productIntroType) {
            Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
            if (context != null) {
                Intent intent = new Intent(context, (Class<?>) ProductIntroActivity.class);
                intent.putExtra("type", productIntroType);
                context.startActivity(intent);
            }
        }
    }
}
