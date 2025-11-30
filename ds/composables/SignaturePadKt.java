package com.moneyfarm.ds.composables;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.DividerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.composables.ErrorState;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.config.a;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: SignaturePad.kt */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aU\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u000626\u0010\u0007\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00030\bH\u0007¢\u0006\u0002\u0010\u000e\u001a(\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0019\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001a\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001b\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001c\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001d\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001e\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0017\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002"}, d2 = {"PREVIEW_GROUP_NAME", "", "SignaturePad", "", "signatureKey", "error", "Lcom/moneyfarm/ds/composables/ErrorState;", "onSignatureChange", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "image", "Landroidx/compose/ui/geometry/Size;", RRWebVideoEvent.JsonKeys.SIZE, "(Ljava/lang/String;Lcom/moneyfarm/ds/composables/ErrorState;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SignatureCard", "errorRedUnderline", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SignaturePadPreviewNoError", "(Landroidx/compose/runtime/Composer;I)V", "SignaturePadPreviewSizeError", "SignaturePadPreviewSaveError", "SignaturePadPreviewNoError_darkMode", "SignaturePadPreviewSizeError_darkMode", "SignaturePadPreviewSaveError_darkMode", "SignaturePadPreviewSizeErrorUnderline_darkMode", "SignaturePadPreviewSaveErrorUnderline_darkMode", "designSystem_playStoreRelease", a.j, "Landroid/graphics/Path;", "canvasSize", "isDrawing", "errorMessage"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SignaturePadKt {
    private static final String PREVIEW_GROUP_NAME = "Signature";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignatureCard$lambda$34(boolean z, Function2 function2, int i, Composer composer, int i2) {
        SignatureCard(z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignaturePad$lambda$31(String str, ErrorState errorState, Function2 function2, int i, Composer composer, int i2) {
        SignaturePad(str, errorState, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignaturePadPreviewNoError$lambda$35(int i, Composer composer, int i2) {
        SignaturePadPreviewNoError(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignaturePadPreviewNoError_darkMode$lambda$38(int i, Composer composer, int i2) {
        SignaturePadPreviewNoError_darkMode(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignaturePadPreviewSaveError$lambda$37(int i, Composer composer, int i2) {
        SignaturePadPreviewSaveError(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignaturePadPreviewSaveErrorUnderline_darkMode$lambda$42(int i, Composer composer, int i2) {
        SignaturePadPreviewSaveErrorUnderline_darkMode(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignaturePadPreviewSaveError_darkMode$lambda$40(int i, Composer composer, int i2) {
        SignaturePadPreviewSaveError_darkMode(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignaturePadPreviewSizeError$lambda$36(int i, Composer composer, int i2) {
        SignaturePadPreviewSizeError(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignaturePadPreviewSizeErrorUnderline_darkMode$lambda$41(int i, Composer composer, int i2) {
        SignaturePadPreviewSizeErrorUnderline_darkMode(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignaturePadPreviewSizeError_darkMode$lambda$39(int i, Composer composer, int i2) {
        SignaturePadPreviewSizeError_darkMode(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [T, android.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20, types: [int] */
    /* JADX WARN: Type inference failed for: r13v21 */
    public static final void SignaturePad(final String signatureKey, final ErrorState error, Function2<? super String, ? super Size, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Ref.ObjectRef objectRef;
        boolean z;
        Paint paint;
        boolean z2;
        ?? r13;
        int i3;
        final Ref.ObjectRef objectRef2;
        final Paint paint2;
        final MutableState mutableState;
        SignaturePadKt$SignaturePad$2$1 signaturePadKt$SignaturePad$2$1;
        final Function2<? super String, ? super Size, Unit> onSignatureChange = function2;
        Intrinsics.checkNotNullParameter(signatureKey, "signatureKey");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(onSignatureChange, "onSignatureChange");
        Composer startRestartGroup = composer.startRestartGroup(-106624200);
        ComposerKt.sourceInformation(startRestartGroup, "C(SignaturePad)N(signatureKey,error,onSignatureChange)60@2491L35,61@2549L38,62@2609L34,63@2677L31,64@2738L34,65@2804L7,66@2847L7,67@2910L17,91@3452L227,144@5227L1697,190@7033L201,190@6995L239,198@7292L125:SignaturePad.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(signatureKey) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(error) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onSignatureChange) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-106624200, i2, -1, "com.moneyfarm.ds.composables.SignaturePad (SignaturePad.kt:59)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 613364795, "CC(remember):SignaturePad.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Path(), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 613366654, "CC(remember):SignaturePad.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Size.m5891boximpl(Size.INSTANCE.m5912getZeroNHjbRc()), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState3 = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 613368570, "CC(remember):SignaturePad.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState4 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 613370743, "CC(remember):SignaturePad.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            MutableState mutableState5 = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 613372698, "CC(remember):SignaturePad.kt#9igjgp");
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            MutableState mutableState6 = (MutableState) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            float mo808toPx0680j_4 = ((Density) consume2).mo808toPx0680j_4(Dp.m8848constructorimpl(2));
            final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 613378185, "CC(remember):SignaturePad.kt#9igjgp");
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                startRestartGroup.updateRememberedValue(null);
                rememberedValue6 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            objectRef3.element = (Canvas) rememberedValue6;
            if (error instanceof ErrorState.Error) {
                ErrorState.Error error2 = (ErrorState.Error) error;
                mutableState5.setValue(error2.getMessage());
                SignaturePad$lambda$14(mutableState6, error2.getRedUnderline());
            } else if (!Intrinsics.areEqual(error, ErrorState.ErrorUnderline.INSTANCE)) {
                if (!Intrinsics.areEqual(error, ErrorState.None.INSTANCE)) {
                    if (!Intrinsics.areEqual(error, ErrorState.NoneCollapsed.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    mutableState5.setValue(null);
                    SignaturePad$lambda$14(mutableState6, false);
                } else {
                    mutableState5.setValue("");
                    SignaturePad$lambda$14(mutableState6, false);
                }
            } else {
                mutableState5.setValue(null);
                SignaturePad$lambda$14(mutableState6, true);
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 613395739, "CC(remember):SignaturePad.kt#9igjgp");
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            Object obj = rememberedValue7;
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                Paint paint3 = new Paint();
                paint3.setColor(ContextCompat.getColor(context, R.color.TextTitleRegular));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(mo808toPx0680j_4);
                startRestartGroup.updateRememberedValue(paint3);
                obj = paint3;
            }
            final Paint paint4 = (Paint) obj;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -347517813, "C145@5297L1311,145@5244L1364:SignaturePad.kt#o4hur0");
            SignatureCard(SignaturePad$lambda$13(mutableState6), ComposableLambdaKt.rememberComposableLambda(-1201213366, true, new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit SignaturePad$lambda$27$lambda$25;
                    SignaturePad$lambda$27$lambda$25 = SignaturePadKt.SignaturePad$lambda$27$lambda$25(MutableState.this, mutableState2, mutableState4, objectRef3, paint4, (Composer) obj2, ((Integer) obj3).intValue());
                    return SignaturePad$lambda$27$lambda$25;
                }
            }, startRestartGroup, 54), startRestartGroup, 48);
            String SignaturePad$lambda$10 = SignaturePad$lambda$10(mutableState5);
            if (SignaturePad$lambda$10 == null) {
                startRestartGroup.startReplaceGroup(-346184908);
                startRestartGroup.endReplaceGroup();
                composer2 = startRestartGroup;
                z2 = false;
                z = true;
                objectRef = objectRef3;
                paint = paint4;
            } else {
                startRestartGroup.startReplaceGroup(-346184907);
                ComposerKt.sourceInformation(startRestartGroup, "*183@6811L10,184@6868L6,179@6649L259");
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
                TextStyle body2 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getBody2();
                long m12663getNegative0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12663getNegative0d7_KjU();
                objectRef = objectRef3;
                z = true;
                paint = paint4;
                z2 = false;
                TextKt.m2626Text4IGK_g(SignaturePad$lambda$10, m1225paddingqDBjuR0$default, m12663getNegative0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body2, startRestartGroup, 48, 0, 65528);
                composer2 = startRestartGroup;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Size m5891boximpl = Size.m5891boximpl(SignaturePad$lambda$4(mutableState3));
            Boolean valueOf = Boolean.valueOf(SignaturePad$lambda$7(mutableState4));
            ComposerKt.sourceInformationMarkerStart(composer2, 613510305, "CC(remember):SignaturePad.kt#9igjgp");
            boolean changed = composer2.changed(mo808toPx0680j_4);
            if ((i2 & 896) != 256) {
                z = z2;
            }
            boolean z3 = changed | z;
            Object rememberedValue8 = composer2.rememberedValue();
            if (z3 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                r13 = z2;
                i3 = i2;
                objectRef2 = objectRef;
                paint2 = paint;
                mutableState = mutableState2;
                onSignatureChange = function2;
                signaturePadKt$SignaturePad$2$1 = new SignaturePadKt$SignaturePad$2$1(onSignatureChange, mutableState3, mutableState4, mutableState, mo808toPx0680j_4, null);
                composer2.updateRememberedValue(signaturePadKt$SignaturePad$2$1);
            } else {
                objectRef2 = objectRef;
                mutableState = mutableState2;
                i3 = i2;
                signaturePadKt$SignaturePad$2$1 = rememberedValue8;
                paint2 = paint;
                onSignatureChange = function2;
                r13 = z2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            EffectsKt.LaunchedEffect(m5891boximpl, valueOf, (Function2) signaturePadKt$SignaturePad$2$1, composer2, r13);
            EffectsKt.DisposableEffect(signatureKey, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) new Function1() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    DisposableEffectResult SignaturePad$lambda$30;
                    SignaturePad$lambda$30 = SignaturePadKt.SignaturePad$lambda$30(Ref.ObjectRef.this, paint2, mutableState, (DisposableEffectScope) obj2);
                    return SignaturePad$lambda$30;
                }
            }, composer2, i3 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit SignaturePad$lambda$31;
                    SignaturePad$lambda$31 = SignaturePadKt.SignaturePad$lambda$31(signatureKey, error, onSignatureChange, i, (Composer) obj2, ((Integer) obj3).intValue());
                    return SignaturePad$lambda$31;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Path SignaturePad$lambda$1(MutableState<Path> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long SignaturePad$lambda$4(MutableState<Size> mutableState) {
        return mutableState.getValue().m5908unboximpl();
    }

    private static final void SignaturePad$lambda$5(MutableState<Size> mutableState, long j) {
        mutableState.setValue(Size.m5891boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SignaturePad$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SignaturePad$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String SignaturePad$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean SignaturePad$lambda$13(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void SignaturePad$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignaturePad$lambda$27$lambda$25(final MutableState mutableState, final MutableState mutableState2, MutableState mutableState3, final Ref.ObjectRef objectRef, final Paint paint, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C150@5483L101,153@5625L765,146@5311L1287:SignaturePad.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1201213366, i, -1, "com.moneyfarm.ds.composables.SignaturePad.<anonymous>.<anonymous> (SignaturePad.kt:146)");
            }
            Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6139getTransparent0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 980163951, "CC(remember):SignaturePad.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit SignaturePad$lambda$27$lambda$25$lambda$21$lambda$20;
                        SignaturePad$lambda$27$lambda$25$lambda$21$lambda$20 = SignaturePadKt.SignaturePad$lambda$27$lambda$25$lambda$21$lambda$20(MutableState.this, (LayoutCoordinates) obj);
                        return SignaturePad$lambda$27$lambda$25$lambda$21$lambda$20;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier onGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(m646backgroundbw27NRU$default, (Function1) rememberedValue);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 980169159, "CC(remember):SignaturePad.kt#9igjgp");
            SignaturePadKt$SignaturePad$1$1$2$1 rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new SignaturePadKt$SignaturePad$1$1$2$1(mutableState2, mutableState3);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(SuspendingPointerInputFilterKt.pointerInput(onGloballyPositioned, unit, (PointerInputEventHandler) rememberedValue2), new Function1() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit SignaturePad$lambda$27$lambda$25$lambda$24;
                    SignaturePad$lambda$27$lambda$25$lambda$24 = SignaturePadKt.SignaturePad$lambda$27$lambda$25$lambda$24(Ref.ObjectRef.this, paint, mutableState2, (DrawScope) obj);
                    return SignaturePad$lambda$27$lambda$25$lambda$24;
                }
            }, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignaturePad$lambda$27$lambda$25$lambda$21$lambda$20(MutableState mutableState, LayoutCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        SignaturePad$lambda$5(mutableState, IntSizeKt.m9031toSizeozmzZPI(coordinates.mo7530getSizeYbymL2g()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final DisposableEffectResult SignaturePad$lambda$30(Ref.ObjectRef objectRef, Paint paint, MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        SignaturePad$lambda$1(mutableState).reset();
        Canvas canvas = (Canvas) objectRef.element;
        if (canvas != null) {
            canvas.drawPath(SignaturePad$lambda$1(mutableState), paint);
        }
        return new DisposableEffectResult() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$SignaturePad$lambda$30$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
            }
        };
    }

    public static final void SignatureCard(final boolean z, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(525896658);
        ComposerKt.sourceInformation(startRestartGroup, "C(SignatureCard)N(errorRedUnderline,content)212@7657L1075,207@7518L1214:SignaturePad.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(content) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(525896658, i2, -1, "com.moneyfarm.ds.composables.SignatureCard (SignaturePad.kt:206)");
            }
            CardSimpleKt.CardSimple(SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(200)), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(569079968, true, new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SignatureCard$lambda$33;
                    SignatureCard$lambda$33 = SignaturePadKt.SignatureCard$lambda$33(Function2.this, z, (Composer) obj, ((Integer) obj2).intValue());
                    return SignatureCard$lambda$33;
                }
            }, startRestartGroup, 54), startRestartGroup, 3126, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SignatureCard$lambda$34;
                    SignatureCard$lambda$34 = SignaturePadKt.SignatureCard$lambda$34(z, content, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SignatureCard$lambda$34;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignatureCard$lambda$33(Function2 function2, boolean z, Composer composer, int i) {
        long m12689getRegular0d7_KjU;
        long m12689getRegular0d7_KjU2;
        ComposerKt.sourceInformation(composer, "C213@7667L1059:SignaturePad.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(569079968, i, -1, "com.moneyfarm.ds.composables.SignatureCard.<anonymous> (SignaturePad.kt:213)");
            }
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
            ComposerKt.sourceInformationMarkerStart(composer, -203832308, "C217@7767L8,223@8043L10,218@7788L498,230@8299L417:SignaturePad.kt#o4hur0");
            function2.invoke(composer, 0);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12345getXlD9Ej5fM(), 6, null);
            TextStyle h3 = MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getH3();
            if (z) {
                composer.startReplaceGroup(-203516233);
                ComposerKt.sourceInformation(composer, "225@8142L6");
                m12689getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12663getNegative0d7_KjU();
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-203429960);
                ComposerKt.sourceInformation(composer, "227@8229L6");
                m12689getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getTitle().m12689getRegular0d7_KjU();
                composer.endReplaceGroup();
            }
            TextKt.m2626Text4IGK_g("X", m1225paddingqDBjuR0$default, m12689getRegular0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, h3, composer, 6, 0, 65528);
            Modifier align = boxScopeInstance.align(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), Alignment.INSTANCE.getBottomStart());
            float m8848constructorimpl = Dp.m8848constructorimpl(2);
            if (z) {
                composer.startReplaceGroup(-203089673);
                ComposerKt.sourceInformation(composer, "236@8572L6");
                m12689getRegular0d7_KjU2 = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12663getNegative0d7_KjU();
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-203003400);
                ComposerKt.sourceInformation(composer, "238@8659L6");
                m12689getRegular0d7_KjU2 = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getTitle().m12689getRegular0d7_KjU();
                composer.endReplaceGroup();
            }
            DividerKt.m2371DivideroMI9zvI(align, m12689getRegular0d7_KjU2, m8848constructorimpl, 0.0f, composer, 384, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void SignaturePadPreviewNoError(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-62268981);
        ComposerKt.sourceInformation(startRestartGroup, "C(SignaturePadPreviewNoError)248@8898L102:SignaturePad.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-62268981, i, -1, "com.moneyfarm.ds.composables.SignaturePadPreviewNoError (SignaturePad.kt:247)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$SignaturePadKt.INSTANCE.getLambda$1328018503$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SignaturePadPreviewNoError$lambda$35;
                    SignaturePadPreviewNoError$lambda$35 = SignaturePadKt.SignaturePadPreviewNoError$lambda$35(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SignaturePadPreviewNoError$lambda$35;
                }
            });
        }
    }

    public static final void SignaturePadPreviewSizeError(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-660653237);
        ComposerKt.sourceInformation(startRestartGroup, "C(SignaturePadPreviewSizeError)256@9168L145:SignaturePad.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-660653237, i, -1, "com.moneyfarm.ds.composables.SignaturePadPreviewSizeError (SignaturePad.kt:255)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$SignaturePadKt.INSTANCE.m11840getLambda$329210169$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SignaturePadPreviewSizeError$lambda$36;
                    SignaturePadPreviewSizeError$lambda$36 = SignaturePadKt.SignaturePadPreviewSizeError$lambda$36(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SignaturePadPreviewSizeError$lambda$36;
                }
            });
        }
    }

    public static final void SignaturePadPreviewSaveError(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-2044106417);
        ComposerKt.sourceInformation(startRestartGroup, "C(SignaturePadPreviewSaveError)264@9481L146:SignaturePad.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2044106417, i, -1, "com.moneyfarm.ds.composables.SignaturePadPreviewSaveError (SignaturePad.kt:263)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$SignaturePadKt.INSTANCE.m11838getLambda$1712663349$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SignaturePadPreviewSaveError$lambda$37;
                    SignaturePadPreviewSaveError$lambda$37 = SignaturePadKt.SignaturePadPreviewSaveError$lambda$37(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SignaturePadPreviewSaveError$lambda$37;
                }
            });
        }
    }

    public static final void SignaturePadPreviewNoError_darkMode(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-2127765229);
        ComposerKt.sourceInformation(startRestartGroup, "C(SignaturePadPreviewNoError_darkMode)272@9801L120:SignaturePad.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2127765229, i, -1, "com.moneyfarm.ds.composables.SignaturePadPreviewNoError_darkMode (SignaturePad.kt:271)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(true, null, null, null, ComposableSingletons$SignaturePadKt.INSTANCE.getLambda$1360974359$designSystem_playStoreRelease(), startRestartGroup, 24582, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SignaturePadPreviewNoError_darkMode$lambda$38;
                    SignaturePadPreviewNoError_darkMode$lambda$38 = SignaturePadKt.SignaturePadPreviewNoError_darkMode$lambda$38(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SignaturePadPreviewNoError_darkMode$lambda$38;
                }
            });
        }
    }

    public static final void SignaturePadPreviewSizeError_darkMode(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1391644781);
        ComposerKt.sourceInformation(startRestartGroup, "C(SignaturePadPreviewSizeError_darkMode)280@10097L163:SignaturePad.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1391644781, i, -1, "com.moneyfarm.ds.composables.SignaturePadPreviewSizeError_darkMode (SignaturePad.kt:279)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(true, null, null, null, ComposableSingletons$SignaturePadKt.INSTANCE.getLambda$1212608407$designSystem_playStoreRelease(), startRestartGroup, 24582, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SignaturePadPreviewSizeError_darkMode$lambda$39;
                    SignaturePadPreviewSizeError_darkMode$lambda$39 = SignaturePadKt.SignaturePadPreviewSizeError_darkMode$lambda$39(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SignaturePadPreviewSizeError_darkMode$lambda$39;
                }
            });
        }
    }

    public static final void SignaturePadPreviewSaveError_darkMode(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1640200689);
        ComposerKt.sourceInformation(startRestartGroup, "C(SignaturePadPreviewSaveError_darkMode)288@10436L164:SignaturePad.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1640200689, i, -1, "com.moneyfarm.ds.composables.SignaturePadPreviewSaveError_darkMode (SignaturePad.kt:287)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(true, null, null, null, ComposableSingletons$SignaturePadKt.INSTANCE.getLambda$964052499$designSystem_playStoreRelease(), startRestartGroup, 24582, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SignaturePadPreviewSaveError_darkMode$lambda$40;
                    SignaturePadPreviewSaveError_darkMode$lambda$40 = SignaturePadKt.SignaturePadPreviewSaveError_darkMode$lambda$40(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SignaturePadPreviewSaveError_darkMode$lambda$40;
                }
            });
        }
    }

    public static final void SignaturePadPreviewSizeErrorUnderline_darkMode(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(296170935);
        ComposerKt.sourceInformation(startRestartGroup, "C(SignaturePadPreviewSizeErrorUnderline_darkMode)296@10785L130:SignaturePad.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(296170935, i, -1, "com.moneyfarm.ds.composables.SignaturePadPreviewSizeErrorUnderline_darkMode (SignaturePad.kt:295)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(true, null, null, null, ComposableSingletons$SignaturePadKt.INSTANCE.m11839getLambda$326419917$designSystem_playStoreRelease(), startRestartGroup, 24582, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SignaturePadPreviewSizeErrorUnderline_darkMode$lambda$41;
                    SignaturePadPreviewSizeErrorUnderline_darkMode$lambda$41 = SignaturePadKt.SignaturePadPreviewSizeErrorUnderline_darkMode$lambda$41(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SignaturePadPreviewSizeErrorUnderline_darkMode$lambda$41;
                }
            });
        }
    }

    public static final void SignaturePadPreviewSaveErrorUnderline_darkMode(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(82537147);
        ComposerKt.sourceInformation(startRestartGroup, "C(SignaturePadPreviewSaveErrorUnderline_darkMode)304@11100L130:SignaturePad.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(82537147, i, -1, "com.moneyfarm.ds.composables.SignaturePadPreviewSaveErrorUnderline_darkMode (SignaturePad.kt:303)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(true, null, null, null, ComposableSingletons$SignaturePadKt.INSTANCE.m11841getLambda$540053705$designSystem_playStoreRelease(), startRestartGroup, 24582, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SignaturePadPreviewSaveErrorUnderline_darkMode$lambda$42;
                    SignaturePadPreviewSaveErrorUnderline_darkMode$lambda$42 = SignaturePadKt.SignaturePadPreviewSaveErrorUnderline_darkMode$lambda$42(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SignaturePadPreviewSaveErrorUnderline_darkMode$lambda$42;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<String, Size> SignaturePad$getBase64FromDrawing(MutableState<Path> mutableState, float f, long j) {
        Bitmap createBitmap = Bitmap.createBitmap((int) Float.intBitsToFloat((int) (j >> 32)), (int) Float.intBitsToFloat((int) (j & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Path SignaturePad$lambda$1 = SignaturePad$lambda$1(mutableState);
        Paint paint = new Paint();
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f);
        Unit unit = Unit.INSTANCE;
        canvas.drawPath(SignaturePad$lambda$1, paint);
        int width = createBitmap.getWidth();
        int height = createBitmap.getHeight();
        int height2 = createBitmap.getHeight();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < height2; i3++) {
            int width2 = createBitmap.getWidth();
            for (int i4 = 0; i4 < width2; i4++) {
                if (createBitmap.getPixel(i4, i3) != 0) {
                    if (i4 < width) {
                        width = i4;
                    }
                    if (i4 > i) {
                        i = i4;
                    }
                    if (i3 < height) {
                        height = i3;
                    }
                    if (i3 > i2) {
                        i2 = i3;
                    }
                }
            }
        }
        if (i > width && i2 > height) {
            createBitmap = Bitmap.createBitmap(createBitmap, width, height, i - width, i2 - height);
            Intrinsics.checkNotNull(createBitmap);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        float width3 = createBitmap.getWidth();
        float height3 = createBitmap.getHeight();
        long m5894constructorimpl = Size.m5894constructorimpl((Float.floatToRawIntBits(height3) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR) | (Float.floatToRawIntBits(width3) << 32));
        createBitmap.recycle();
        Base64.Companion companion = Base64.INSTANCE;
        Intrinsics.checkNotNull(byteArray);
        return new Pair<>(Base64.encode$default(companion, byteArray, 0, 0, 6, null), Size.m5891boximpl(m5894constructorimpl));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.graphics.Canvas] */
    public static final Unit SignaturePad$lambda$27$lambda$25$lambda$24(Ref.ObjectRef objectRef, Paint paint, MutableState mutableState, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        androidx.compose.ui.graphics.Canvas canvas = Canvas.getDrawContext().getCanvas();
        objectRef.element = AndroidCanvas_androidKt.getNativeCanvas(canvas);
        AndroidCanvas_androidKt.getNativeCanvas(canvas).drawPath(SignaturePad$lambda$1(mutableState), paint);
        return Unit.INSTANCE;
    }
}
