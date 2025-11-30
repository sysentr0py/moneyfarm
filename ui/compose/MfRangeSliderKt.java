package com.moneyfarm.ui.compose;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.OutputTransformation;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.TextFieldStateKt;
import androidx.compose.material.SliderColors;
import androidx.compose.material.SliderDefaults;
import androidx.compose.material.SliderKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MfRangeSlider.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\u001a¤\u0001\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t2'\u0010\u000f\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\u0010\u001a\u0093\u0001\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132%\b\u0002\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001a¨\u0006\u001b²\u0006\u0010\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"MfRangeSlider", "", "modifier", "Landroidx/compose/ui/Modifier;", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "initialValue", "leftValueFormatter", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "", "rightValueFormatter", "onSliderChange", "(Landroidx/compose/ui/Modifier;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "SliderTextField", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "formatter", "valueRange", "onValueChange", "SliderTextField-v2qD6rA", "(Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;FLkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PreviewRangeSlider", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "sliderPosition", "isFocused", "", "lastCommittedValue"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class MfRangeSliderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfRangeSlider$lambda$13(Modifier modifier, ClosedFloatingPointRange closedFloatingPointRange, ClosedFloatingPointRange closedFloatingPointRange2, Function1 function1, Function1 function12, Function1 function13, int i, int i2, Composer composer, int i3) {
        MfRangeSlider(modifier, closedFloatingPointRange, closedFloatingPointRange2, function1, function12, function13, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewRangeSlider$lambda$27(int i, Composer composer, int i2) {
        PreviewRangeSlider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SliderTextField_v2qD6rA$lambda$26(Modifier modifier, int i, Function1 function1, float f, ClosedFloatingPointRange closedFloatingPointRange, ClosedFloatingPointRange closedFloatingPointRange2, Function1 function12, int i2, int i3, Composer composer, int i4) {
        m21338SliderTextFieldv2qD6rA(modifier, i, function1, f, closedFloatingPointRange, closedFloatingPointRange2, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x037e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void MfRangeSlider(Modifier modifier, final ClosedFloatingPointRange<Float> range, ClosedFloatingPointRange<Float> closedFloatingPointRange, final Function1<? super Float, String> leftValueFormatter, final Function1<? super Float, String> rightValueFormatter, final Function1<? super ClosedFloatingPointRange<Float>, Unit> onSliderChange, Composer composer, final int i, final int i2) {
        Modifier.Companion companion;
        int i3;
        ClosedFloatingPointRange<Float> closedFloatingPointRange2;
        final Modifier modifier2;
        final ClosedFloatingPointRange<Float> closedFloatingPointRange3;
        ClosedFloatingPointRange<Float> closedFloatingPointRange4;
        Modifier modifier3;
        int i4;
        boolean z;
        Object rememberedValue;
        int hashCode;
        Composer m5397constructorimpl;
        int hashCode2;
        Composer m5397constructorimpl2;
        boolean changed;
        Object rememberedValue2;
        boolean changed2;
        Object rememberedValue3;
        boolean changedInstance;
        Object rememberedValue4;
        boolean changed3;
        Object rememberedValue5;
        int i5;
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(leftValueFormatter, "leftValueFormatter");
        Intrinsics.checkNotNullParameter(rightValueFormatter, "rightValueFormatter");
        Intrinsics.checkNotNullParameter(onSliderChange, "onSliderChange");
        Composer startRestartGroup = composer.startRestartGroup(550269251);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfRangeSlider)N(modifier,range,initialValue,leftValueFormatter,rightValueFormatter,onSliderChange)46@2134L55,47@2231L7,49@2244L1581:MfRangeSlider.kt#b118cj");
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            companion = modifier;
        } else if ((i & 6) == 0) {
            companion = modifier;
            i3 = (startRestartGroup.changed(companion) ? 4 : 2) | i;
        } else {
            companion = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(range) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                closedFloatingPointRange2 = closedFloatingPointRange;
                if (startRestartGroup.changed(closedFloatingPointRange2)) {
                    i5 = 256;
                    i3 |= i5;
                }
            } else {
                closedFloatingPointRange2 = closedFloatingPointRange;
            }
            i5 = 128;
            i3 |= i5;
        } else {
            closedFloatingPointRange2 = closedFloatingPointRange;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(leftValueFormatter) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(rightValueFormatter) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onSliderChange) ? 131072 : 65536;
        }
        if (startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                }
                if ((i2 & 4) != 0) {
                    closedFloatingPointRange4 = range;
                    modifier3 = companion;
                    i4 = i3 & (-897);
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(550269251, i4, -1, "com.moneyfarm.ui.compose.MfRangeSlider (MfRangeSlider.kt:45)");
                    }
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 527785914, "CC(remember):MfRangeSlider.kt#9igjgp");
                    z = (((i4 & 896) ^ 384) <= 256 && startRestartGroup.changed(closedFloatingPointRange4)) || (i4 & 384) == 256;
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (!z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(closedFloatingPointRange4, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    final MutableState mutableState = (MutableState) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localFocusManager);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final FocusManager focusManager = (FocusManager) consume;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, modifier3);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (!startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor);
                    } else {
                        startRestartGroup.useNode();
                    }
                    m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 327130762, "C50@2271L895,75@3319L6,76@3407L6,77@3485L6,74@3261L274,79@3565L105,84@3740L69,72@3176L643:MfRangeSlider.kt#b118cj");
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (!startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor2);
                    } else {
                        startRestartGroup.useNode();
                    }
                    m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                    }
                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -521201267, "C56@2601L136,51@2375L362,66@3027L129,60@2750L406:MfRangeSlider.kt#b118cj");
                    float floatValue = MfRangeSlider$lambda$1(mutableState).getStart().floatValue();
                    ClosedFloatingPointRange<Float> rangeTo = RangesKt.rangeTo(range.getStart().floatValue(), MfRangeSlider$lambda$1(mutableState).getEndInclusive().floatValue());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1956469007, "CC(remember):MfRangeSlider.kt#9igjgp");
                    int i7 = i4 & 458752;
                    changed = startRestartGroup.changed(mutableState) | (i7 != 131072);
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (!changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit MfRangeSlider$lambda$12$lambda$7$lambda$4$lambda$3;
                                MfRangeSlider$lambda$12$lambda$7$lambda$4$lambda$3 = MfRangeSliderKt.MfRangeSlider$lambda$12$lambda$7$lambda$4$lambda$3(Function1.this, mutableState, ((Float) obj).floatValue());
                                return MfRangeSlider$lambda$12$lambda$7$lambda$4$lambda$3;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    int i8 = (i4 << 9) & 57344;
                    int i9 = i4;
                    m21338SliderTextFieldv2qD6rA(null, 0, leftValueFormatter, floatValue, range, rangeTo, (Function1) rememberedValue2, startRestartGroup, ((i4 >> 3) & 896) | i8, 3);
                    float floatValue2 = MfRangeSlider$lambda$1(mutableState).getEndInclusive().floatValue();
                    int m8705getEnde0LSkKk = TextAlign.INSTANCE.m8705getEnde0LSkKk();
                    ClosedFloatingPointRange<Float> rangeTo2 = RangesKt.rangeTo(MfRangeSlider$lambda$1(mutableState).getStart().floatValue(), range.getEndInclusive().floatValue());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1956455382, "CC(remember):MfRangeSlider.kt#9igjgp");
                    changed2 = startRestartGroup.changed(mutableState) | (i7 != 131072);
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (!changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function1() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit MfRangeSlider$lambda$12$lambda$7$lambda$6$lambda$5;
                                MfRangeSlider$lambda$12$lambda$7$lambda$6$lambda$5 = MfRangeSliderKt.MfRangeSlider$lambda$12$lambda$7$lambda$6$lambda$5(Function1.this, mutableState, ((Float) obj).floatValue());
                                return MfRangeSlider$lambda$12$lambda$7$lambda$6$lambda$5;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    m21338SliderTextFieldv2qD6rA(null, m8705getEnde0LSkKk, rightValueFormatter, floatValue2, range, rangeTo2, (Function1) rememberedValue3, startRestartGroup, ((i9 >> 6) & 896) | i8, 1);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ClosedFloatingPointRange<Float> MfRangeSlider$lambda$1 = MfRangeSlider$lambda$1(mutableState);
                    Modifier modifier4 = modifier3;
                    ClosedFloatingPointRange<Float> closedFloatingPointRange5 = closedFloatingPointRange4;
                    SliderColors m2517colorsq0g_0yA = SliderDefaults.INSTANCE.m2517colorsq0g_0yA(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getOnToken().getPrimary().m12376getStrong0d7_KjU(), 0L, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, startRestartGroup, 0, SliderDefaults.$stable, PointerIconCompat.TYPE_ALIAS);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -127954762, "CC(remember):MfRangeSlider.kt#9igjgp");
                    changedInstance = startRestartGroup.changedInstance(focusManager) | startRestartGroup.changed(mutableState);
                    rememberedValue4 = startRestartGroup.rememberedValue();
                    if (!changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function1() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit MfRangeSlider$lambda$12$lambda$9$lambda$8;
                                MfRangeSlider$lambda$12$lambda$9$lambda$8 = MfRangeSliderKt.MfRangeSlider$lambda$12$lambda$9$lambda$8(FocusManager.this, mutableState, (ClosedFloatingPointRange) obj);
                                return MfRangeSlider$lambda$12$lambda$9$lambda$8;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    }
                    Function1 function1 = (Function1) rememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -127949198, "CC(remember):MfRangeSlider.kt#9igjgp");
                    changed3 = (i7 != 131072) | startRestartGroup.changed(mutableState);
                    rememberedValue5 = startRestartGroup.rememberedValue();
                    if (!changed3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new Function0() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit MfRangeSlider$lambda$12$lambda$11$lambda$10;
                                MfRangeSlider$lambda$12$lambda$11$lambda$10 = MfRangeSliderKt.MfRangeSlider$lambda$12$lambda$11$lambda$10(Function1.this, mutableState);
                                return MfRangeSlider$lambda$12$lambda$11$lambda$10;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    SliderKt.RangeSlider(MfRangeSlider$lambda$1, function1, null, false, range, 0, (Function0) rememberedValue5, m2517colorsq0g_0yA, startRestartGroup, i8, 44);
                    startRestartGroup = startRestartGroup;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    closedFloatingPointRange3 = closedFloatingPointRange5;
                    modifier2 = modifier4;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            modifier3 = companion;
            i4 = i3;
            closedFloatingPointRange4 = closedFloatingPointRange2;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 527785914, "CC(remember):MfRangeSlider.kt#9igjgp");
            if (((i4 & 896) ^ 384) <= 256) {
            }
            rememberedValue = startRestartGroup.rememberedValue();
            if (!z) {
            }
            rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(closedFloatingPointRange4, null, 2, null);
            startRestartGroup.updateRememberedValue(rememberedValue);
            final MutableState mutableState2 = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localFocusManager2);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final FocusManager focusManager2 = (FocusManager) consume2;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, modifier3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
            }
            startRestartGroup.startReusableNode();
            if (!startRestartGroup.getInserting()) {
            }
            m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!m5397constructorimpl.getInserting()) {
            }
            m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
            m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash3);
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 327130762, "C50@2271L895,75@3319L6,76@3407L6,77@3485L6,74@3261L274,79@3565L105,84@3740L69,72@3176L643:MfRangeSlider.kt#b118cj");
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap22 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier22 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default2);
            Function0<ComposeUiNode> constructor22 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
            }
            startRestartGroup.startReusableNode();
            if (!startRestartGroup.getInserting()) {
            }
            m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap22, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash22 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!m5397constructorimpl2.getInserting()) {
            }
            m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
            m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash22);
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier22, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -521201267, "C56@2601L136,51@2375L362,66@3027L129,60@2750L406:MfRangeSlider.kt#b118cj");
            float floatValue3 = MfRangeSlider$lambda$1(mutableState2).getStart().floatValue();
            ClosedFloatingPointRange<Float> rangeTo3 = RangesKt.rangeTo(range.getStart().floatValue(), MfRangeSlider$lambda$1(mutableState2).getEndInclusive().floatValue());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1956469007, "CC(remember):MfRangeSlider.kt#9igjgp");
            int i72 = i4 & 458752;
            changed = startRestartGroup.changed(mutableState2) | (i72 != 131072);
            rememberedValue2 = startRestartGroup.rememberedValue();
            if (!changed) {
            }
            rememberedValue2 = new Function1() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit MfRangeSlider$lambda$12$lambda$7$lambda$4$lambda$3;
                    MfRangeSlider$lambda$12$lambda$7$lambda$4$lambda$3 = MfRangeSliderKt.MfRangeSlider$lambda$12$lambda$7$lambda$4$lambda$3(Function1.this, mutableState2, ((Float) obj).floatValue());
                    return MfRangeSlider$lambda$12$lambda$7$lambda$4$lambda$3;
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i82 = (i4 << 9) & 57344;
            int i92 = i4;
            m21338SliderTextFieldv2qD6rA(null, 0, leftValueFormatter, floatValue3, range, rangeTo3, (Function1) rememberedValue2, startRestartGroup, ((i4 >> 3) & 896) | i82, 3);
            float floatValue22 = MfRangeSlider$lambda$1(mutableState2).getEndInclusive().floatValue();
            int m8705getEnde0LSkKk2 = TextAlign.INSTANCE.m8705getEnde0LSkKk();
            ClosedFloatingPointRange<Float> rangeTo22 = RangesKt.rangeTo(MfRangeSlider$lambda$1(mutableState2).getStart().floatValue(), range.getEndInclusive().floatValue());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1956455382, "CC(remember):MfRangeSlider.kt#9igjgp");
            changed2 = startRestartGroup.changed(mutableState2) | (i72 != 131072);
            rememberedValue3 = startRestartGroup.rememberedValue();
            if (!changed2) {
            }
            rememberedValue3 = new Function1() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit MfRangeSlider$lambda$12$lambda$7$lambda$6$lambda$5;
                    MfRangeSlider$lambda$12$lambda$7$lambda$6$lambda$5 = MfRangeSliderKt.MfRangeSlider$lambda$12$lambda$7$lambda$6$lambda$5(Function1.this, mutableState2, ((Float) obj).floatValue());
                    return MfRangeSlider$lambda$12$lambda$7$lambda$6$lambda$5;
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue3);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            m21338SliderTextFieldv2qD6rA(null, m8705getEnde0LSkKk2, rightValueFormatter, floatValue22, range, rangeTo22, (Function1) rememberedValue3, startRestartGroup, ((i92 >> 6) & 896) | i82, 1);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ClosedFloatingPointRange<Float> MfRangeSlider$lambda$12 = MfRangeSlider$lambda$1(mutableState2);
            Modifier modifier42 = modifier3;
            ClosedFloatingPointRange<Float> closedFloatingPointRange52 = closedFloatingPointRange4;
            SliderColors m2517colorsq0g_0yA2 = SliderDefaults.INSTANCE.m2517colorsq0g_0yA(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getOnToken().getPrimary().m12376getStrong0d7_KjU(), 0L, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, startRestartGroup, 0, SliderDefaults.$stable, PointerIconCompat.TYPE_ALIAS);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -127954762, "CC(remember):MfRangeSlider.kt#9igjgp");
            changedInstance = startRestartGroup.changedInstance(focusManager2) | startRestartGroup.changed(mutableState2);
            rememberedValue4 = startRestartGroup.rememberedValue();
            if (!changedInstance) {
            }
            rememberedValue4 = new Function1() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit MfRangeSlider$lambda$12$lambda$9$lambda$8;
                    MfRangeSlider$lambda$12$lambda$9$lambda$8 = MfRangeSliderKt.MfRangeSlider$lambda$12$lambda$9$lambda$8(FocusManager.this, mutableState2, (ClosedFloatingPointRange) obj);
                    return MfRangeSlider$lambda$12$lambda$9$lambda$8;
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue4);
            Function1 function12 = (Function1) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -127949198, "CC(remember):MfRangeSlider.kt#9igjgp");
            changed3 = (i72 != 131072) | startRestartGroup.changed(mutableState2);
            rememberedValue5 = startRestartGroup.rememberedValue();
            if (!changed3) {
            }
            rememberedValue5 = new Function0() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit MfRangeSlider$lambda$12$lambda$11$lambda$10;
                    MfRangeSlider$lambda$12$lambda$11$lambda$10 = MfRangeSliderKt.MfRangeSlider$lambda$12$lambda$11$lambda$10(Function1.this, mutableState2);
                    return MfRangeSlider$lambda$12$lambda$11$lambda$10;
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue5);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SliderKt.RangeSlider(MfRangeSlider$lambda$12, function12, null, false, range, 0, (Function0) rememberedValue5, m2517colorsq0g_0yA2, startRestartGroup, i82, 44);
            startRestartGroup = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
            }
            closedFloatingPointRange3 = closedFloatingPointRange52;
            modifier2 = modifier42;
        } else {
            startRestartGroup.skipToGroupEnd();
            modifier2 = companion;
            closedFloatingPointRange3 = closedFloatingPointRange2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfRangeSlider$lambda$13;
                    MfRangeSlider$lambda$13 = MfRangeSliderKt.MfRangeSlider$lambda$13(Modifier.this, range, closedFloatingPointRange3, leftValueFormatter, rightValueFormatter, onSliderChange, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return MfRangeSlider$lambda$13;
                }
            });
        }
    }

    private static final ClosedFloatingPointRange<Float> MfRangeSlider$lambda$1(MutableState<ClosedFloatingPointRange<Float>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfRangeSlider$lambda$12$lambda$7$lambda$4$lambda$3(Function1 function1, MutableState mutableState, float f) {
        mutableState.setValue(RangesKt.rangeTo(f, MfRangeSlider$lambda$1(mutableState).getEndInclusive().floatValue()));
        function1.invoke(MfRangeSlider$lambda$1(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfRangeSlider$lambda$12$lambda$7$lambda$6$lambda$5(Function1 function1, MutableState mutableState, float f) {
        mutableState.setValue(RangesKt.rangeTo(MfRangeSlider$lambda$1(mutableState).getStart().floatValue(), f));
        function1.invoke(MfRangeSlider$lambda$1(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfRangeSlider$lambda$12$lambda$9$lambda$8(FocusManager focusManager, MutableState mutableState, ClosedFloatingPointRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        mutableState.setValue(range);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfRangeSlider$lambda$12$lambda$11$lambda$10(Function1 function1, MutableState mutableState) {
        function1.invoke(MfRangeSlider$lambda$1(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0278  */
    /* renamed from: SliderTextField-v2qD6rA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void m21338SliderTextFieldv2qD6rA(Modifier modifier, int i, Function1<? super Float, String> function1, final float f, final ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2, final Function1<? super Float, Unit> function12, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        int i5;
        Function1<? super Float, String> function13;
        ClosedFloatingPointRange<Float> closedFloatingPointRange3;
        ClosedFloatingPointRange<Float> closedFloatingPointRange4;
        Composer composer2;
        final Modifier modifier3;
        final int i6;
        final Function1<? super Float, String> function14;
        final ClosedFloatingPointRange<Float> closedFloatingPointRange5;
        ScopeUpdateScope endRestartGroup;
        Modifier.Companion companion;
        int i7;
        int i8;
        int i9;
        final Function1<? super Float, String> function15;
        ClosedFloatingPointRange<Float> closedFloatingPointRange6;
        Object rememberedValue;
        Object rememberedValue2;
        MutableFloatState mutableFloatState;
        boolean changed;
        MfRangeSliderKt$SliderTextField$1$1 rememberedValue3;
        int i10;
        ClosedFloatingPointRange<Float> closedFloatingPointRange7;
        boolean z;
        boolean z2;
        MfRangeSliderKt$SliderTextField$2$1 rememberedValue4;
        final MutableFloatState mutableFloatState2;
        ClosedFloatingPointRange<Float> closedFloatingPointRange8;
        boolean z3;
        Object rememberedValue5;
        boolean changed2;
        Object rememberedValue6;
        ClosedFloatingPointRange<Float> closedFloatingPointRange9;
        int i11;
        int i12;
        Composer startRestartGroup = composer.startRestartGroup(1929791403);
        ComposerKt.sourceInformation(startRestartGroup, "C(SliderTextField)N(modifier,textAlign:c#ui.text.style.TextAlign,formatter,value,range,valueRange,onValueChange)103@4276L36,104@4341L39,105@4420L25,106@4476L39,107@4557L7,110@4667L553,110@4645L575,127@5280L845,127@5254L871,151@6158L1176,191@7689L396,202@8122L10,204@8215L6,182@7340L1540:MfRangeSlider.kt#b118cj");
        int i13 = i3 & 1;
        if (i13 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                i5 = i;
                if (startRestartGroup.changed(i5)) {
                    i12 = 32;
                    i4 |= i12;
                }
            } else {
                i5 = i;
            }
            i12 = 16;
            i4 |= i12;
        } else {
            i5 = i;
        }
        int i14 = i3 & 4;
        if (i14 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            function13 = function1;
            i4 |= startRestartGroup.changedInstance(function13) ? 256 : 128;
            if ((i2 & 3072) == 0) {
                i4 |= startRestartGroup.changed(f) ? 2048 : 1024;
            }
            if ((i2 & 24576) != 0) {
                closedFloatingPointRange3 = closedFloatingPointRange;
                i4 |= startRestartGroup.changed(closedFloatingPointRange3) ? 16384 : 8192;
            } else {
                closedFloatingPointRange3 = closedFloatingPointRange;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32) == 0) {
                    closedFloatingPointRange4 = closedFloatingPointRange2;
                    if (startRestartGroup.changed(closedFloatingPointRange4)) {
                        i11 = 131072;
                        i4 |= i11;
                    }
                } else {
                    closedFloatingPointRange4 = closedFloatingPointRange2;
                }
                i11 = 65536;
                i4 |= i11;
            } else {
                closedFloatingPointRange4 = closedFloatingPointRange2;
            }
            if ((1572864 & i2) == 0) {
                i4 |= startRestartGroup.changedInstance(function12) ? 1048576 : 524288;
            }
            if (!startRestartGroup.shouldExecute((i4 & 599187) == 599186, i4 & 1)) {
                startRestartGroup.startDefaults();
                if ((i2 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                    startRestartGroup.skipToGroupEnd();
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                    }
                    companion = modifier2;
                    i8 = i5;
                    function15 = function13;
                    i9 = i4;
                } else {
                    companion = i13 != 0 ? Modifier.INSTANCE : modifier2;
                    if ((i3 & 2) != 0) {
                        i7 = TextAlign.INSTANCE.m8709getStarte0LSkKk();
                        i4 &= -113;
                    } else {
                        i7 = i5;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    }
                    if ((i3 & 32) != 0) {
                        i8 = i7;
                        i9 = i4 & (-458753);
                        function15 = function13;
                        closedFloatingPointRange6 = closedFloatingPointRange3;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1929791403, i9, -1, "com.moneyfarm.ui.compose.SliderTextField (MfRangeSlider.kt:100)");
                        }
                        final TextFieldState m1831rememberTextFieldStateLepunE = TextFieldStateKt.m1831rememberTextFieldStateLepunE(String.valueOf((int) f), 0L, startRestartGroup, 0, 2);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896317166, "CC(remember):MfRangeSlider.kt#9igjgp");
                        rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = InteractionSourceKt.MutableInteractionSource();
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        State<Boolean> collectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource, startRestartGroup, 6);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896312846, "CC(remember):MfRangeSlider.kt#9igjgp");
                        rememberedValue2 = startRestartGroup.rememberedValue();
                        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        mutableFloatState = (MutableFloatState) rememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object consume = startRestartGroup.consume(localFocusManager);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        final FocusManager focusManager = (FocusManager) consume;
                        Float valueOf = Float.valueOf(f);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896306220, "CC(remember):MfRangeSlider.kt#9igjgp");
                        int i15 = i9 & 7168;
                        Modifier modifier4 = companion;
                        changed = (i15 != 2048) | startRestartGroup.changed(m1831rememberTextFieldStateLepunE);
                        rememberedValue3 = startRestartGroup.rememberedValue();
                        if (!changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue3 = new MfRangeSliderKt$SliderTextField$1$1(m1831rememberTextFieldStateLepunE, f, mutableFloatState, null);
                            startRestartGroup.updateRememberedValue(rememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, (i9 >> 9) & 14);
                        Boolean valueOf2 = Boolean.valueOf(SliderTextField_v2qD6rA$lambda$15(collectIsFocusedAsState));
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896286312, "CC(remember):MfRangeSlider.kt#9igjgp");
                        boolean changed3 = startRestartGroup.changed(collectIsFocusedAsState) | startRestartGroup.changed(m1831rememberTextFieldStateLepunE);
                        i10 = (458752 & i9) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        if (i10 > 131072 || !startRestartGroup.changed(closedFloatingPointRange6)) {
                            closedFloatingPointRange7 = closedFloatingPointRange6;
                            if ((i9 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 131072) {
                                z = false;
                                int i16 = 3670016 & i9;
                                z2 = z | changed3 | (i16 == 1048576);
                                rememberedValue4 = startRestartGroup.rememberedValue();
                                if (!z2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    mutableFloatState2 = mutableFloatState;
                                    closedFloatingPointRange8 = closedFloatingPointRange7;
                                    rememberedValue4 = new MfRangeSliderKt$SliderTextField$2$1(m1831rememberTextFieldStateLepunE, closedFloatingPointRange7, function12, collectIsFocusedAsState, mutableFloatState2, null);
                                    startRestartGroup.updateRememberedValue(rememberedValue4);
                                } else {
                                    mutableFloatState2 = mutableFloatState;
                                    closedFloatingPointRange8 = closedFloatingPointRange7;
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, 0);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896257885, "CC(remember):MfRangeSlider.kt#9igjgp");
                                z3 = ((i9 & 896) == 256) | (i15 == 2048);
                                rememberedValue5 = startRestartGroup.rememberedValue();
                                if (!z3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue5 = new OutputTransformation() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda6
                                        @Override // androidx.compose.foundation.text.input.OutputTransformation
                                        public final void transformOutput(TextFieldBuffer textFieldBuffer) {
                                            MfRangeSliderKt.SliderTextField_v2qD6rA$lambda$23$lambda$22(Function1.this, f, textFieldBuffer);
                                        }
                                    };
                                    startRestartGroup.updateRememberedValue(rememberedValue5);
                                }
                                OutputTransformation outputTransformation = (OutputTransformation) rememberedValue5;
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                KeyboardOptions m1652copyINvB4aQ$default = KeyboardOptions.m1652copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m8521getNumberPjHm6EE(), ImeAction.INSTANCE.m8465getDoneeUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (Object) null);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896209673, "CC(remember):MfRangeSlider.kt#9igjgp");
                                changed2 = startRestartGroup.changed(m1831rememberTextFieldStateLepunE) | ((i10 <= 131072 && startRestartGroup.changed(closedFloatingPointRange8)) || (i9 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | (i16 == 1048576) | startRestartGroup.changedInstance(focusManager);
                                rememberedValue6 = startRestartGroup.rememberedValue();
                                if (!changed2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                    final ClosedFloatingPointRange<Float> closedFloatingPointRange10 = closedFloatingPointRange8;
                                    rememberedValue6 = new KeyboardActionHandler() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda7
                                        @Override // androidx.compose.foundation.text.input.KeyboardActionHandler
                                        public final void onKeyboardAction(Function0 function0) {
                                            MfRangeSliderKt.SliderTextField_v2qD6rA$lambda$25$lambda$24(TextFieldState.this, closedFloatingPointRange10, function12, focusManager, mutableFloatState2, function0);
                                        }
                                    };
                                    closedFloatingPointRange9 = closedFloatingPointRange10;
                                    startRestartGroup.updateRememberedValue(rememberedValue6);
                                } else {
                                    closedFloatingPointRange9 = closedFloatingPointRange8;
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                composer2 = startRestartGroup;
                                BasicTextFieldKt.BasicTextField(m1831rememberTextFieldStateLepunE, modifier4, false, false, (InputTransformation) null, TextStyle.m8295copyp1EtxEg$default(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, i8, 0, 0L, null, null, null, 0, 0, null, 16744446, null), m1652copyINvB4aQ$default, (KeyboardActionHandler) rememberedValue6, (TextFieldLineLimits) null, (Function2<? super Density, ? super Function0<TextLayoutResult>, Unit>) null, mutableInteractionSource, (Brush) null, outputTransformation, (TextFieldDecorator) new MfRangeSliderKt$SliderTextField$4(m1831rememberTextFieldStateLepunE, mutableInteractionSource), (ScrollState) null, composer2, (i9 << 3) & b.p, 6, 19228);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                closedFloatingPointRange5 = closedFloatingPointRange9;
                                function14 = function15;
                                modifier3 = modifier4;
                                i6 = i8;
                            }
                        } else {
                            closedFloatingPointRange7 = closedFloatingPointRange6;
                        }
                        z = true;
                        int i162 = 3670016 & i9;
                        z2 = z | changed3 | (i162 == 1048576);
                        rememberedValue4 = startRestartGroup.rememberedValue();
                        if (z2) {
                        }
                        mutableFloatState2 = mutableFloatState;
                        closedFloatingPointRange8 = closedFloatingPointRange7;
                        rememberedValue4 = new MfRangeSliderKt$SliderTextField$2$1(m1831rememberTextFieldStateLepunE, closedFloatingPointRange7, function12, collectIsFocusedAsState, mutableFloatState2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896257885, "CC(remember):MfRangeSlider.kt#9igjgp");
                        z3 = ((i9 & 896) == 256) | (i15 == 2048);
                        rememberedValue5 = startRestartGroup.rememberedValue();
                        if (!z3) {
                        }
                        rememberedValue5 = new OutputTransformation() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda6
                            @Override // androidx.compose.foundation.text.input.OutputTransformation
                            public final void transformOutput(TextFieldBuffer textFieldBuffer) {
                                MfRangeSliderKt.SliderTextField_v2qD6rA$lambda$23$lambda$22(Function1.this, f, textFieldBuffer);
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue5);
                        OutputTransformation outputTransformation2 = (OutputTransformation) rememberedValue5;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        KeyboardOptions m1652copyINvB4aQ$default2 = KeyboardOptions.m1652copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m8521getNumberPjHm6EE(), ImeAction.INSTANCE.m8465getDoneeUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (Object) null);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896209673, "CC(remember):MfRangeSlider.kt#9igjgp");
                        changed2 = startRestartGroup.changed(m1831rememberTextFieldStateLepunE) | ((i10 <= 131072 && startRestartGroup.changed(closedFloatingPointRange8)) || (i9 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | (i162 == 1048576) | startRestartGroup.changedInstance(focusManager);
                        rememberedValue6 = startRestartGroup.rememberedValue();
                        if (changed2) {
                        }
                        final ClosedFloatingPointRange closedFloatingPointRange102 = closedFloatingPointRange8;
                        rememberedValue6 = new KeyboardActionHandler() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda7
                            @Override // androidx.compose.foundation.text.input.KeyboardActionHandler
                            public final void onKeyboardAction(Function0 function0) {
                                MfRangeSliderKt.SliderTextField_v2qD6rA$lambda$25$lambda$24(TextFieldState.this, closedFloatingPointRange102, function12, focusManager, mutableFloatState2, function0);
                            }
                        };
                        closedFloatingPointRange9 = closedFloatingPointRange102;
                        startRestartGroup.updateRememberedValue(rememberedValue6);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        composer2 = startRestartGroup;
                        BasicTextFieldKt.BasicTextField(m1831rememberTextFieldStateLepunE, modifier4, false, false, (InputTransformation) null, TextStyle.m8295copyp1EtxEg$default(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, i8, 0, 0L, null, null, null, 0, 0, null, 16744446, null), m1652copyINvB4aQ$default2, (KeyboardActionHandler) rememberedValue6, (TextFieldLineLimits) null, (Function2<? super Density, ? super Function0<TextLayoutResult>, Unit>) null, mutableInteractionSource, (Brush) null, outputTransformation2, (TextFieldDecorator) new MfRangeSliderKt$SliderTextField$4(m1831rememberTextFieldStateLepunE, mutableInteractionSource), (ScrollState) null, composer2, (i9 << 3) & b.p, 6, 19228);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        closedFloatingPointRange5 = closedFloatingPointRange9;
                        function14 = function15;
                        modifier3 = modifier4;
                        i6 = i8;
                    } else {
                        i8 = i7;
                        i9 = i4;
                        function15 = function13;
                    }
                }
                closedFloatingPointRange6 = closedFloatingPointRange4;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                final TextFieldState m1831rememberTextFieldStateLepunE2 = TextFieldStateKt.m1831rememberTextFieldStateLepunE(String.valueOf((int) f), 0L, startRestartGroup, 0, 2);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896317166, "CC(remember):MfRangeSlider.kt#9igjgp");
                rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                State<Boolean> collectIsFocusedAsState2 = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource2, startRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896312846, "CC(remember):MfRangeSlider.kt#9igjgp");
                rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                }
                mutableFloatState = (MutableFloatState) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localFocusManager2);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final FocusManager focusManager2 = (FocusManager) consume2;
                Float valueOf3 = Float.valueOf(f);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896306220, "CC(remember):MfRangeSlider.kt#9igjgp");
                int i152 = i9 & 7168;
                Modifier modifier42 = companion;
                changed = (i152 != 2048) | startRestartGroup.changed(m1831rememberTextFieldStateLepunE2);
                rememberedValue3 = startRestartGroup.rememberedValue();
                if (!changed) {
                }
                rememberedValue3 = new MfRangeSliderKt$SliderTextField$1$1(m1831rememberTextFieldStateLepunE2, f, mutableFloatState, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(valueOf3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, (i9 >> 9) & 14);
                Boolean valueOf22 = Boolean.valueOf(SliderTextField_v2qD6rA$lambda$15(collectIsFocusedAsState2));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896286312, "CC(remember):MfRangeSlider.kt#9igjgp");
                boolean changed32 = startRestartGroup.changed(collectIsFocusedAsState2) | startRestartGroup.changed(m1831rememberTextFieldStateLepunE2);
                i10 = (458752 & i9) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                if (i10 > 131072) {
                }
                closedFloatingPointRange7 = closedFloatingPointRange6;
                if ((i9 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 131072) {
                }
                z = true;
                int i1622 = 3670016 & i9;
                z2 = z | changed32 | (i1622 == 1048576);
                rememberedValue4 = startRestartGroup.rememberedValue();
                if (z2) {
                }
                mutableFloatState2 = mutableFloatState;
                closedFloatingPointRange8 = closedFloatingPointRange7;
                rememberedValue4 = new MfRangeSliderKt$SliderTextField$2$1(m1831rememberTextFieldStateLepunE2, closedFloatingPointRange7, function12, collectIsFocusedAsState2, mutableFloatState2, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(valueOf22, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896257885, "CC(remember):MfRangeSlider.kt#9igjgp");
                z3 = ((i9 & 896) == 256) | (i152 == 2048);
                rememberedValue5 = startRestartGroup.rememberedValue();
                if (!z3) {
                }
                rememberedValue5 = new OutputTransformation() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda6
                    @Override // androidx.compose.foundation.text.input.OutputTransformation
                    public final void transformOutput(TextFieldBuffer textFieldBuffer) {
                        MfRangeSliderKt.SliderTextField_v2qD6rA$lambda$23$lambda$22(Function1.this, f, textFieldBuffer);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
                OutputTransformation outputTransformation22 = (OutputTransformation) rememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                KeyboardOptions m1652copyINvB4aQ$default22 = KeyboardOptions.m1652copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m8521getNumberPjHm6EE(), ImeAction.INSTANCE.m8465getDoneeUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (Object) null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -896209673, "CC(remember):MfRangeSlider.kt#9igjgp");
                changed2 = startRestartGroup.changed(m1831rememberTextFieldStateLepunE2) | ((i10 <= 131072 && startRestartGroup.changed(closedFloatingPointRange8)) || (i9 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | (i1622 == 1048576) | startRestartGroup.changedInstance(focusManager2);
                rememberedValue6 = startRestartGroup.rememberedValue();
                if (changed2) {
                }
                final ClosedFloatingPointRange closedFloatingPointRange1022 = closedFloatingPointRange8;
                rememberedValue6 = new KeyboardActionHandler() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda7
                    @Override // androidx.compose.foundation.text.input.KeyboardActionHandler
                    public final void onKeyboardAction(Function0 function0) {
                        MfRangeSliderKt.SliderTextField_v2qD6rA$lambda$25$lambda$24(TextFieldState.this, closedFloatingPointRange1022, function12, focusManager2, mutableFloatState2, function0);
                    }
                };
                closedFloatingPointRange9 = closedFloatingPointRange1022;
                startRestartGroup.updateRememberedValue(rememberedValue6);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                composer2 = startRestartGroup;
                BasicTextFieldKt.BasicTextField(m1831rememberTextFieldStateLepunE2, modifier42, false, false, (InputTransformation) null, TextStyle.m8295copyp1EtxEg$default(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, i8, 0, 0L, null, null, null, 0, 0, null, 16744446, null), m1652copyINvB4aQ$default22, (KeyboardActionHandler) rememberedValue6, (TextFieldLineLimits) null, (Function2<? super Density, ? super Function0<TextLayoutResult>, Unit>) null, mutableInteractionSource2, (Brush) null, outputTransformation22, (TextFieldDecorator) new MfRangeSliderKt$SliderTextField$4(m1831rememberTextFieldStateLepunE2, mutableInteractionSource2), (ScrollState) null, composer2, (i9 << 3) & b.p, 6, 19228);
                if (ComposerKt.isTraceInProgress()) {
                }
                closedFloatingPointRange5 = closedFloatingPointRange9;
                function14 = function15;
                modifier3 = modifier42;
                i6 = i8;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                i6 = i5;
                function14 = function13;
                closedFloatingPointRange5 = closedFloatingPointRange4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SliderTextField_v2qD6rA$lambda$26;
                        SliderTextField_v2qD6rA$lambda$26 = MfRangeSliderKt.SliderTextField_v2qD6rA$lambda$26(Modifier.this, i6, function14, f, closedFloatingPointRange, closedFloatingPointRange5, function12, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return SliderTextField_v2qD6rA$lambda$26;
                    }
                });
                return;
            }
            return;
        }
        function13 = function1;
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) != 0) {
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
        }
        if ((1572864 & i2) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i4 & 599187) == 599186, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float SliderTextField_v2qD6rA$lambda$17(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SliderTextField_v2qD6rA$lambda$23$lambda$22(Function1 function1, float f, TextFieldBuffer OutputTransformation) {
        Intrinsics.checkNotNullParameter(OutputTransformation, "$this$OutputTransformation");
        String obj = OutputTransformation.asCharSequence().toString();
        StringBuilder sb = new StringBuilder();
        int length = obj.length();
        for (int i = 0; i < length; i++) {
            char charAt = obj.charAt(i);
            if (Character.isDigit(charAt) || charAt == '.' || charAt == '-') {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        String str = "";
        if (function1 != null) {
            Float floatOrNull = StringsKt.toFloatOrNull(sb2);
            if (floatOrNull != null) {
                f = floatOrNull.floatValue();
            }
            String str2 = (String) function1.invoke(Float.valueOf(f));
            MatchResult find$default = Regex.find$default(new Regex("^[\\d.-]+"), str2, 0, 2, null);
            if (find$default != null) {
                str = str2.substring(find$default.getRange().getLast() + 1);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            }
        }
        OutputTransformation.replace(0, OutputTransformation.getLength(), sb2 + str);
        int length2 = sb2.length();
        if (TextRange.m8280getMinimpl(OutputTransformation.getSelectionInChars()) > length2) {
            OutputTransformation.m1819setSelection5zctL8(TextRangeKt.TextRange(length2));
        }
        if (TextRange.m8279getMaximpl(OutputTransformation.getSelectionInChars()) > length2) {
            OutputTransformation.m1819setSelection5zctL8(TextRangeKt.TextRange(RangesKt.coerceAtMost(TextRange.m8280getMinimpl(OutputTransformation.getSelectionInChars()), length2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SliderTextField_v2qD6rA$lambda$25$lambda$24(TextFieldState textFieldState, ClosedFloatingPointRange closedFloatingPointRange, Function1 function1, FocusManager focusManager, MutableFloatState mutableFloatState, Function0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Float floatOrNull = StringsKt.toFloatOrNull(textFieldState.getText().toString());
        if (floatOrNull != null && !Intrinsics.areEqual(floatOrNull, SliderTextField_v2qD6rA$lambda$17(mutableFloatState))) {
            float floatValue = ((Number) RangesKt.coerceIn(floatOrNull, (ClosedFloatingPointRange<Float>) closedFloatingPointRange)).floatValue();
            mutableFloatState.setFloatValue(floatValue);
            function1.invoke(Float.valueOf(floatValue));
        }
        FocusManager.clearFocus$default(focusManager, false, 1, null);
    }

    private static final void PreviewRangeSlider(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-646614760);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewRangeSlider)227@9027L141:MfRangeSlider.kt#b118cj");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-646614760, i, -1, "com.moneyfarm.ui.compose.PreviewRangeSlider (MfRangeSlider.kt:226)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$MfRangeSliderKt.INSTANCE.m21317getLambda$1461777380$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewRangeSlider$lambda$27;
                    PreviewRangeSlider$lambda$27 = MfRangeSliderKt.PreviewRangeSlider$lambda$27(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewRangeSlider$lambda$27;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SliderTextField_v2qD6rA$lambda$15(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
