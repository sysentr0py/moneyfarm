package com.moneyfarm.sections.pension.add.signature;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.ErrorState;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.PreviewUtilsKt;
import com.moneyfarm.ds.composables.SignaturePadKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.add.signature.SignatureIntent;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: SignatureBottomSheetScreen.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aS\u0010\u0000\u001a\u00020\u00012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\u00032!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0004X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0004X\u008a\u008e\u0002"}, d2 = {"SignatureBottomSheetScreen", "", "canCloseBottomSheet", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "canClose", "saveSignatureCallback", "Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;", "userSignatureEntity", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "signatureKey", "", "signatureError", "Lcom/moneyfarm/ds/composables/ErrorState;", "signature", RRWebVideoEvent.JsonKeys.SIZE, "Landroidx/compose/ui/geometry/Size;", "working", "isSheetVisible"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SignatureBottomSheetScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignatureBottomSheetScreen$lambda$33(Function1 function1, Function1 function12, int i, Composer composer, int i2) {
        SignatureBottomSheetScreen(function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SignatureBottomSheetScreen(final Function1<? super Boolean, Unit> function1, Function1<? super UserSignatureEntity, Unit> function12, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Object obj;
        final MutableState mutableState;
        int i3;
        int i4;
        MutableState mutableState2;
        final MutableState mutableState3;
        boolean z;
        boolean z2;
        int i5;
        final MutableState mutableState4;
        MutableState mutableStateOf$default;
        final Function1<? super Boolean, Unit> canCloseBottomSheet = function1;
        final Function1<? super UserSignatureEntity, Unit> saveSignatureCallback = function12;
        Intrinsics.checkNotNullParameter(canCloseBottomSheet, "canCloseBottomSheet");
        Intrinsics.checkNotNullParameter(saveSignatureCallback, "saveSignatureCallback");
        Composer startRestartGroup = composer.startRestartGroup(925205414);
        ComposerKt.sourceInformation(startRestartGroup, "C(SignatureBottomSheetScreen)N(canCloseBottomSheet,saveSignatureCallback)44@2006L15,45@2049L7,46@2081L57,47@2177L44,48@2243L31,49@2291L41,50@2352L34,52@2414L34,54@2475L56,54@2454L77,59@2537L4206,158@6770L656,158@6749L677:SignatureBottomSheetScreen.kt#eoc2r4");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(canCloseBottomSheet) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(saveSignatureCallback) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(925205414, i2, -1, "com.moneyfarm.sections.pension.add.signature.SignatureBottomSheetScreen (SignatureBottomSheetScreen.kt:43)");
            }
            startRestartGroup.startReplaceableGroup(-1614864554);
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
            Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(-924953623);
            ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(SignatureViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            final SignatureViewModel signatureViewModel = (SignatureViewModel) resolveViewModel;
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 64181759, "CC(remember):SignatureBottomSheetScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(UUID.randomUUID().toString(), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState5 = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 64184818, "CC(remember):SignatureBottomSheetScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ErrorState.None.INSTANCE, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            MutableState mutableState6 = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 64186917, "CC(remember):SignatureBottomSheetScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState7 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 64188463, "CC(remember):SignatureBottomSheetScreen.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Size.m5891boximpl(Size.m5894constructorimpl((Float.floatToRawIntBits(0.0f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR) | (Float.floatToRawIntBits(0.0f) << 32))), null, 2, null);
                startRestartGroup.updateRememberedValue(mutableStateOf$default);
                rememberedValue4 = mutableStateOf$default;
            }
            final MutableState mutableState8 = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 64190408, "CC(remember):SignatureBottomSheetScreen.kt#9igjgp");
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            MutableState mutableState9 = (MutableState) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 64192392, "CC(remember):SignatureBottomSheetScreen.kt#9igjgp");
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            MutableState mutableState10 = (MutableState) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 64194366, "CC(remember):SignatureBottomSheetScreen.kt#9igjgp");
            SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$1$1 rememberedValue7 = startRestartGroup.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                obj = null;
                rememberedValue7 = new SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$1$1(mutableState10, null);
                startRestartGroup.updateRememberedValue(rememberedValue7);
            } else {
                obj = null;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, startRestartGroup, 6);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            int i6 = i2;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1819264550, "C60@2624L3738:SignatureBottomSheetScreen.kt#eoc2r4");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -499767482, "C66@2921L10,67@2975L6,61@2645L369,69@3027L9,70@3049L307,75@3369L10,100@4399L10,101@4422L722,115@5157L10,116@5180L1149,141@6342L10:SignatureBottomSheetScreen.kt#eoc2r4");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14688xff729438(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65528);
            SpacersKt.Spacer8(startRestartGroup, 0);
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14687xcdd92b03(), new MfSParam[0]), null, null, R.style.Body1, R.color.TextParagraphRegular, 0, 0, startRestartGroup, 0, 102);
            Composer composer3 = startRestartGroup;
            SpacersKt.Spacer24(composer3, 0);
            if (SignatureBottomSheetScreen$lambda$16(mutableState10)) {
                composer3.startReplaceGroup(-499104827);
                ComposerKt.sourceInformation(composer3, "77@3473L464,77@3430L507");
                String SignatureBottomSheetScreen$lambda$1 = SignatureBottomSheetScreen$lambda$1(mutableState5);
                ErrorState SignatureBottomSheetScreen$lambda$4 = SignatureBottomSheetScreen$lambda$4(mutableState6);
                ComposerKt.sourceInformationMarkerStart(composer3, 815185714, "CC(remember):SignatureBottomSheetScreen.kt#9igjgp");
                boolean changedInstance = composer3.changedInstance(smithersContext);
                Object rememberedValue8 = composer3.rememberedValue();
                if (changedInstance || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    mutableState4 = mutableState6;
                    rememberedValue8 = new Function2() { // from class: com.moneyfarm.sections.pension.add.signature.SignatureBottomSheetScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            Unit SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$20$lambda$19;
                            SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$20$lambda$19 = SignatureBottomSheetScreenKt.SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$20$lambda$19(SmithersContext.this, mutableState8, mutableState7, mutableState4, (String) obj2, (Size) obj3);
                            return SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$20$lambda$19;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue8);
                } else {
                    mutableState4 = mutableState6;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                SignaturePadKt.SignaturePad(SignatureBottomSheetScreen$lambda$1, SignatureBottomSheetScreen$lambda$4, (Function2) rememberedValue8, composer3, ErrorState.$stable << 3);
                composer3.endReplaceGroup();
                i4 = 0;
                mutableState = mutableState4;
                i3 = -1159599143;
            } else {
                composer3.startReplaceGroup(-498567597);
                ComposerKt.sourceInformation(composer3, "92@4125L15,88@3975L397");
                mutableState = mutableState6;
                Modifier m12098mfShimmerFAJjwEA = MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(200)), true, 0L, null, 0L, null, null, composer3, 54, 62);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer3, m12098mfShimmerFAJjwEA);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor3);
                } else {
                    composer3.useNode();
                }
                Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer3);
                Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                }
                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1216394621, "C95@4238L116:SignatureBottomSheetScreen.kt#eoc2r4");
                i3 = -1159599143;
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), 0L, 0.0f, 0L, 0, composer3, 0, 30);
                composer3 = composer3;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endReplaceGroup();
                i4 = 0;
            }
            SpacersKt.Spacer16(composer3, i4);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, i4);
            ComposerKt.sourceInformationMarkerStart(composer3, i3, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, i4));
            CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer3, companion2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor4);
            } else {
                composer3.useNode();
            }
            Composer m5397constructorimpl4 = Updater.m5397constructorimpl(composer3);
            Updater.m5404setimpl(m5397constructorimpl4, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
            }
            Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 270519684, "C106@4718L6,102@4465L304,111@5022L10,112@5085L6,108@4786L344:SignatureBottomSheetScreen.kt#eoc2r4");
            Composer composer4 = composer3;
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("square-lock-02"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16817getProfilePensionsWelcomeFooterJxLJQgU(), new MfSParam[0]), SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(16)), MoneyfarmTheme.INSTANCE.getColors(composer3, MoneyfarmTheme.$stable).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer4, HugeIcons.$stable | 384, 48);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14685xadb3fd1a(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), MoneyfarmTheme.INSTANCE.getColors(composer4, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer4, MoneyfarmTheme.$stable).getFooter1(), composer4, 0, 0, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            SpacersKt.Spacer16(composer4, 0);
            ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer4, 0);
            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer4.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer4, companion3);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor5);
            } else {
                composer4.useNode();
            }
            Composer m5397constructorimpl5 = Updater.m5397constructorimpl(composer4);
            Updater.m5404setimpl(m5397constructorimpl5, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl5.getInserting() || !Intrinsics.areEqual(m5397constructorimpl5.rememberedValue(), Integer.valueOf(hashCode5))) {
                m5397constructorimpl5.updateRememberedValue(Integer.valueOf(hashCode5));
                m5397constructorimpl5.apply(Integer.valueOf(hashCode5), setCompositeKeyHash5);
            }
            Updater.m5404setimpl(m5397constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, 1202826797, "C123@5526L171,117@5202L495,128@5714L10,135@6126L189,129@5741L574:SignatureBottomSheetScreen.kt#eoc2r4");
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14680x36b9a51b(), new MfSParam[0]);
            boolean z3 = !SignatureBottomSheetScreen$lambda$13(mutableState9);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, 1839925608, "CC(remember):SignatureBottomSheetScreen.kt#9igjgp");
            Object rememberedValue9 = composer4.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function0() { // from class: com.moneyfarm.sections.pension.add.signature.SignatureBottomSheetScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$27$lambda$24$lambda$23;
                        SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$27$lambda$24$lambda$23 = SignatureBottomSheetScreenKt.SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$27$lambda$24$lambda$23(MutableState.this, mutableState, mutableState7);
                        return SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$27$lambda$24$lambda$23;
                    }
                };
                composer4.updateRememberedValue(rememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, weight$default, secondary, null, null, null, z3, false, (Function0) rememberedValue9, composer4, (ButtonSimpleStyle.Secondary.$stable << 6) | 100663296, 184);
            SpacersKt.Spacer16(composer4, 0);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14681x4d561d9a(), new MfSParam[0]);
            boolean z4 = !SignatureBottomSheetScreen$lambda$13(mutableState9) && SignatureBottomSheetScreen$lambda$7(mutableState7).length() > 0 && Intrinsics.areEqual(SignatureBottomSheetScreen$lambda$4(mutableState), ErrorState.None.INSTANCE);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, 1839944826, "CC(remember):SignatureBottomSheetScreen.kt#9igjgp");
            int i7 = i6 & 14;
            boolean changedInstance2 = (i7 == 4) | composer4.changedInstance(signatureViewModel);
            Object rememberedValue10 = composer4.rememberedValue();
            if (changedInstance2 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState;
                mutableState3 = mutableState9;
                rememberedValue10 = new Function0() { // from class: com.moneyfarm.sections.pension.add.signature.SignatureBottomSheetScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$27$lambda$26$lambda$25;
                        SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$27$lambda$26$lambda$25 = SignatureBottomSheetScreenKt.SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$27$lambda$26$lambda$25(Function1.this, signatureViewModel, mutableState3, mutableState7);
                        return SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$27$lambda$26$lambda$25;
                    }
                };
                composer4.updateRememberedValue(rememberedValue10);
            } else {
                mutableState2 = mutableState;
                mutableState3 = mutableState9;
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A2, weight$default2, primary, null, null, null, z4, false, (Function0) rememberedValue10, composer4, ButtonSimpleStyle.Primary.$stable << 6, 184);
            composer2 = composer4;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacersKt.Spacer24(composer2, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (!SignatureBottomSheetScreen$lambda$13(mutableState3)) {
                z = false;
                z2 = true;
                composer2.startReplaceGroup(1816533046);
            } else {
                composer2.startReplaceGroup(1822878870);
                ComposerKt.sourceInformation(composer2, "148@6516L3,145@6399L328");
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Unit unit2 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -79740945, "CC(remember):SignatureBottomSheetScreen.kt#9igjgp");
                SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$2$2$1 rememberedValue11 = composer2.rememberedValue();
                if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue11 = new PointerInputEventHandler() { // from class: com.moneyfarm.sections.pension.add.signature.SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$2$2$1
                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                            return Unit.INSTANCE;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue11);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(fillMaxWidth$default2, unit2, (PointerInputEventHandler) rememberedValue11);
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                z = false;
                MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer2, pointerInput);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor6);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl6 = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl6, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl6.getInserting() || !Intrinsics.areEqual(m5397constructorimpl6.rememberedValue(), Integer.valueOf(hashCode6))) {
                    m5397constructorimpl6.updateRememberedValue(Integer.valueOf(hashCode6));
                    m5397constructorimpl6.apply(Integer.valueOf(hashCode6), setCompositeKeyHash6);
                }
                Updater.m5404setimpl(m5397constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1705062358, "C151@6605L108:SignatureBottomSheetScreen.kt#eoc2r4");
                z2 = true;
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(boxScopeInstance3.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), 0L, 0.0f, 0L, 0, composer2, 0, 30);
                composer2 = composer2;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Unit unit3 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 64332406, "CC(remember):SignatureBottomSheetScreen.kt#9igjgp");
            boolean changedInstance3 = composer2.changedInstance(signatureViewModel) | composer2.changedInstance(smithersContext) | (i7 == 4 ? z2 : z) | ((i6 & b.p) == 32 ? z2 : z);
            SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$3$1 rememberedValue12 = composer2.rememberedValue();
            if (changedInstance3 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                canCloseBottomSheet = function1;
                saveSignatureCallback = function12;
                i5 = 6;
                rememberedValue12 = new SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$3$1(signatureViewModel, smithersContext, canCloseBottomSheet, saveSignatureCallback, mutableState3, mutableState2, null);
                composer2.updateRememberedValue(rememberedValue12);
            } else {
                canCloseBottomSheet = function1;
                saveSignatureCallback = function12;
                i5 = 6;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            EffectsKt.LaunchedEffect(unit3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue12, composer2, i5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.signature.SignatureBottomSheetScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit SignatureBottomSheetScreen$lambda$33;
                    SignatureBottomSheetScreen$lambda$33 = SignatureBottomSheetScreenKt.SignatureBottomSheetScreen$lambda$33(Function1.this, saveSignatureCallback, i, (Composer) obj2, ((Integer) obj3).intValue());
                    return SignatureBottomSheetScreen$lambda$33;
                }
            });
        }
    }

    private static final String SignatureBottomSheetScreen$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final ErrorState SignatureBottomSheetScreen$lambda$4(MutableState<ErrorState> mutableState) {
        return mutableState.getValue();
    }

    private static final String SignatureBottomSheetScreen$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final long SignatureBottomSheetScreen$lambda$10(MutableState<Size> mutableState) {
        return mutableState.getValue().m5908unboximpl();
    }

    private static final void SignatureBottomSheetScreen$lambda$11(MutableState<Size> mutableState, long j) {
        mutableState.setValue(Size.m5891boximpl(j));
    }

    private static final boolean SignatureBottomSheetScreen$lambda$13(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SignatureBottomSheetScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SignatureBottomSheetScreen$lambda$16(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SignatureBottomSheetScreen$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$20$lambda$19(SmithersContext smithersContext, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, String signatureBase64, Size size) {
        ErrorState.Error error;
        Intrinsics.checkNotNullParameter(signatureBase64, "signatureBase64");
        SignatureBottomSheetScreen$lambda$11(mutableState, size.m5908unboximpl());
        mutableState2.setValue(signatureBase64);
        if (Float.intBitsToFloat((int) (SignatureBottomSheetScreen$lambda$10(mutableState) >> 32)) < 70.0f || Float.intBitsToFloat((int) (SignatureBottomSheetScreen$lambda$10(mutableState) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)) < 30.0f) {
            error = new ErrorState.Error(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14683xa014f6ef(), new MfSParam[0]), false);
        } else {
            error = ErrorState.None.INSTANCE;
        }
        mutableState3.setValue(error);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$27$lambda$24$lambda$23(MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        mutableState.setValue(UUID.randomUUID().toString());
        mutableState2.setValue(ErrorState.None.INSTANCE);
        mutableState3.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignatureBottomSheetScreen$lambda$31$lambda$28$lambda$27$lambda$26$lambda$25(Function1 function1, SignatureViewModel signatureViewModel, MutableState mutableState, MutableState mutableState2) {
        SignatureBottomSheetScreen$lambda$14(mutableState, true);
        function1.invoke(false);
        signatureViewModel.onIntent(new SignatureIntent.SaveSignature(SignatureBottomSheetScreen$lambda$7(mutableState2)));
        return Unit.INSTANCE;
    }
}
