package com.moneyfarm.ui.compose;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.data.legacy.Country;
import com.moneyfarm.dialogs.BottomSheetSearchDialog;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.DropdownKt;
import com.moneyfarm.ds.composables.TextFieldKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import defpackage.getReadableAddress;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InputPhone.kt */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\u0010\u000b\u001a,\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00010\u0010H\u0002\u001a2\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\r\u001a\u00020\u000e2\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00010\u0010H\u0002\u001a4\u0010\u0015\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0010H\u0002\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001a¨\u0006\u001c²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\u0018X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"InputPhone", "", "prefix", "", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "onInputChanged", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/compose/PhoneData;", "modifier", "Landroidx/compose/ui/Modifier;", "phoneNumberPlaceholder", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "onPrefixClick", "context", "Landroid/content/Context;", "onItemClick", "Lkotlin/Function2;", "Lcom/moneyfarm/data/legacy/Country;", "getItems", "", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "onItemSelected", "item", "onNewPrefix", "Lcom/moneyfarm/ds/components/models/Illustration;", "InputPhoneContent", "(Landroidx/compose/runtime/Composer;I)V", "InputPhonePreview", "app_playStoreRelease", "prefixIcon", "prefixValue", "phoneNumberValue"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class InputPhoneKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputPhone$lambda$19(String str, String str2, Function1 function1, Modifier modifier, String str3, int i, int i2, Composer composer, int i3) {
        InputPhone(str, str2, function1, modifier, str3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputPhoneContent$lambda$28(int i, Composer composer, int i2) {
        InputPhoneContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputPhonePreview$lambda$29(int i, Composer composer, int i2) {
        InputPhonePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InputPhone(final String prefix, final String phoneNumber, final Function1<? super PhoneData, Unit> onInputChanged, Modifier modifier, String str, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        int i5;
        final Function1<? super PhoneData, Unit> function1;
        final String str2;
        ScopeUpdateScope endRestartGroup;
        final MutableState mutableState;
        final MutableState mutableState2;
        Object obj;
        Object obj2;
        Country first;
        List<Country> splitByPrefix;
        List<String> phonePrefixes;
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(onInputChanged, "onInputChanged");
        Composer startRestartGroup = composer.startRestartGroup(-567294828);
        ComposerKt.sourceInformation(startRestartGroup, "C(InputPhone)N(prefix,phoneNumber,onInputChanged,modifier,phoneNumberPlaceholder)43@1894L7,44@1924L458,57@2406L35,58@2470L40,60@2516L1310:InputPhone.kt#b118cj");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(prefix) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(phoneNumber) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onInputChanged) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changed(str) ? 16384 : 8192;
                i5 = i3;
                if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
                    function1 = onInputChanged;
                    startRestartGroup.skipToGroupEnd();
                    str2 = str;
                } else {
                    Modifier modifier3 = i6 != 0 ? Modifier.INSTANCE : modifier2;
                    String str3 = i4 != 0 ? null : str;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-567294828, i5, -1, "com.moneyfarm.ui.compose.InputPhone (InputPhone.kt:42)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final Context context = (Context) consume;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 290524862, "CC(remember):InputPhone.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        Pair<Country, List<Country>> countries = Datamanager.INSTANCE.getCountries(context);
                        Iterator it = CollectionsKt.plus((Collection<? extends Country>) countries.getSecond(), countries.getFirst()).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            Country country = (Country) obj2;
                            if (country != null && (phonePrefixes = country.getPhonePrefixes()) != null && phonePrefixes.contains(prefix)) {
                                break;
                            }
                        }
                        Country country2 = (Country) obj2;
                        if (country2 == null || (splitByPrefix = country2.splitByPrefix()) == null || (first = (Country) CollectionsKt.first((List) splitByPrefix)) == null) {
                            first = countries.getFirst();
                        }
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(first != null ? Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(getReadableAddress.getFlag(first, context))) : null, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    final MutableState mutableState3 = (MutableState) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 290539863, "CC(remember):InputPhone.kt#9igjgp");
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(prefix, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    MutableState mutableState4 = (MutableState) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 290541916, "CC(remember):InputPhone.kt#9igjgp");
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(phoneNumber, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    MutableState mutableState5 = (MutableState) rememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier height = IntrinsicKt.height(modifier3, IntrinsicSize.Max);
                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, height);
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
                    Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1338347991, "C69@2845L464,64@2680L629,89@3561L135,83@3319L501:InputPhone.kt#b118cj");
                    Modifier fillMaxHeight$default = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Illustration InputPhone$lambda$4 = InputPhone$lambda$4(mutableState3);
                    String InputPhone$lambda$7 = InputPhone$lambda$7(mutableState4);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 320271784, "CC(remember):InputPhone.kt#9igjgp");
                    int i7 = i5 & 896;
                    boolean changedInstance = (i7 == 256) | startRestartGroup.changedInstance(context);
                    Object rememberedValue4 = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        mutableState = mutableState4;
                        mutableState2 = mutableState5;
                        obj = null;
                        Function0 function0 = new Function0() { // from class: com.moneyfarm.ui.compose.InputPhoneKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit InputPhone$lambda$18$lambda$15$lambda$14;
                                InputPhone$lambda$18$lambda$15$lambda$14 = InputPhoneKt.InputPhone$lambda$18$lambda$15$lambda$14(context, onInputChanged, mutableState3, mutableState, mutableState2);
                                return InputPhone$lambda$18$lambda$15$lambda$14;
                            }
                        };
                        function1 = onInputChanged;
                        startRestartGroup.updateRememberedValue(function0);
                        rememberedValue4 = function0;
                    } else {
                        function1 = onInputChanged;
                        mutableState = mutableState4;
                        mutableState2 = mutableState5;
                        obj = null;
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier modifier4 = modifier3;
                    final MutableState mutableState6 = mutableState;
                    final MutableState mutableState7 = mutableState2;
                    DropdownKt.Dropdown(InputPhone$lambda$4, InputPhone$lambda$7, false, fillMaxHeight$default, (Function0) rememberedValue4, startRestartGroup, 3456, 0);
                    Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, obj);
                    int m8524getPhonePjHm6EE = KeyboardType.INSTANCE.m8524getPhonePjHm6EE();
                    String InputPhone$lambda$10 = InputPhone$lambda$10(mutableState7);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 320294367, "CC(remember):InputPhone.kt#9igjgp");
                    boolean z = i7 == 256;
                    Object rememberedValue5 = startRestartGroup.rememberedValue();
                    if (z || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new Function1() { // from class: com.moneyfarm.ui.compose.InputPhoneKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                Unit InputPhone$lambda$18$lambda$17$lambda$16;
                                InputPhone$lambda$18$lambda$17$lambda$16 = InputPhoneKt.InputPhone$lambda$18$lambda$17$lambda$16(Function1.this, mutableState6, mutableState7, (String) obj3);
                                return InputPhone$lambda$18$lambda$17$lambda$16;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    String str4 = str3;
                    TextFieldKt.m12200MfTextFieldWwzLCwM(InputPhone$lambda$10, (Function1) rememberedValue5, fillMaxSize$default, 1, m8524getPhonePjHm6EE, 0, null, str4, false, null, null, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ui.compose.InputPhoneKt$InputPhone$1$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer2, Integer num) {
                            return Color.m6094boximpl(m21333invokeWaAFU9c(composer2, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m21333invokeWaAFU9c(Composer composer2, int i8) {
                            composer2.startReplaceGroup(1711912236);
                            ComposerKt.sourceInformation(composer2, "C94@3764L6:InputPhone.kt#b118cj");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1711912236, i8, -1, "com.moneyfarm.ui.compose.InputPhone.<anonymous>.<anonymous> (InputPhone.kt:94)");
                            }
                            long m12585getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer2.endReplaceGroup();
                            return m12585getLight0d7_KjU;
                        }
                    }, null, null, startRestartGroup, ((i5 << 9) & 29360128) | 28032, 0, 14176);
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
                    str2 = str4;
                    modifier2 = modifier4;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    final Function1<? super PhoneData, Unit> function12 = function1;
                    final Modifier modifier5 = modifier2;
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.InputPhoneKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            Unit InputPhone$lambda$19;
                            InputPhone$lambda$19 = InputPhoneKt.InputPhone$lambda$19(prefix, phoneNumber, function12, modifier5, str2, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                            return InputPhone$lambda$19;
                        }
                    });
                    return;
                }
                return;
            }
            i5 = i3;
            if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        i5 = i3;
        if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final Illustration InputPhone$lambda$4(MutableState<Illustration> mutableState) {
        return mutableState.getValue();
    }

    private static final String InputPhone$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InputPhone$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputPhone$lambda$18$lambda$15$lambda$14(Context context, final Function1 function1, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3) {
        onPrefixClick(context, new Function2() { // from class: com.moneyfarm.ui.compose.InputPhoneKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit InputPhone$lambda$18$lambda$15$lambda$14$lambda$13;
                InputPhone$lambda$18$lambda$15$lambda$14$lambda$13 = InputPhoneKt.InputPhone$lambda$18$lambda$15$lambda$14$lambda$13(Function1.this, mutableState, mutableState2, mutableState3, (Context) obj, (Country) obj2);
                return InputPhone$lambda$18$lambda$15$lambda$14$lambda$13;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputPhone$lambda$18$lambda$15$lambda$14$lambda$13(final Function1 function1, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, Context context, Country country) {
        Intrinsics.checkNotNullParameter(context, "context");
        onItemSelected(context, country, new Function2() { // from class: com.moneyfarm.ui.compose.InputPhoneKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit InputPhone$lambda$18$lambda$15$lambda$14$lambda$13$lambda$12;
                InputPhone$lambda$18$lambda$15$lambda$14$lambda$13$lambda$12 = InputPhoneKt.InputPhone$lambda$18$lambda$15$lambda$14$lambda$13$lambda$12(Function1.this, mutableState, mutableState2, mutableState3, (Illustration) obj, (String) obj2);
                return InputPhone$lambda$18$lambda$15$lambda$14$lambda$13$lambda$12;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputPhone$lambda$18$lambda$15$lambda$14$lambda$13$lambda$12(Function1 function1, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, Illustration icon, String value) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(value, "value");
        mutableState.setValue(icon);
        mutableState2.setValue(value);
        function1.invoke(new PhoneData(InputPhone$lambda$7(mutableState2), InputPhone$lambda$10(mutableState3)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputPhone$lambda$18$lambda$17$lambda$16(Function1 function1, MutableState mutableState, MutableState mutableState2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new PhoneData(InputPhone$lambda$7(mutableState), it));
        mutableState2.setValue(it);
        return Unit.INSTANCE;
    }

    private static final void onPrefixClick(Context context, Function2<? super Context, ? super Country, Unit> function2) {
        CommonUtils.INSTANCE.closeKeyboard(null);
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity != null) {
            BottomSheetSearchDialog bottomSheetSearchDialog = new BottomSheetSearchDialog();
            FragmentManager supportFragmentManager = parentFragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            BottomSheetSearchDialog.show$default(bottomSheetSearchDialog, supportFragmentManager, null, null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13244getCommonFieldPhonePrefixPickerHintJxLJQgU(), new MfSParam[0]), getItems(context, function2), new BottomSheetSearchDialog.OnItemSelectedListener() { // from class: com.moneyfarm.ui.compose.InputPhoneKt$onPrefixClick$1$1
                @Override // com.moneyfarm.dialogs.BottomSheetSearchDialog.OnItemSelectedListener
                public void onItemClick(BottomSheetSearchDialog dialog, FormCellSelectionDetailed item) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    Intrinsics.checkNotNullParameter(item, "item");
                    dialog.dismiss();
                }
            }, null, 64, null);
        }
    }

    private static final List<FormCellSelectionDetailed> getItems(Context context, Function2<? super Context, ? super Country, Unit> function2) {
        ArrayList arrayList = new ArrayList();
        Pair<Country, List<Country>> countries = Datamanager.INSTANCE.getCountries(context);
        List<Country> mutableList = CollectionsKt.toMutableList((Collection) countries.getSecond());
        Country first = countries.getFirst();
        if (first != null) {
            mutableList.add(first);
        }
        if (mutableList.size() > 1) {
            CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.moneyfarm.ui.compose.InputPhoneKt$getItems$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((Country) t).getNormalizedLowercaseName(), ((Country) t2).getNormalizedLowercaseName());
                }
            });
        }
        for (Country country : mutableList) {
            List<Country> splitByPrefix = country.splitByPrefix();
            if (country.getName().length() != 0 && !splitByPrefix.isEmpty()) {
                Iterator<T> it = splitByPrefix.iterator();
                while (it.hasNext()) {
                    arrayList.add(new InputPhoneKt$getItems$2$1$1((Country) it.next(), context, function2));
                }
            }
        }
        return arrayList;
    }

    private static final void onItemSelected(Context context, Country country, Function2<? super Illustration, ? super String, Unit> function2) {
        String str;
        List<Country> splitByPrefix;
        if (country == null) {
            Country first = Datamanager.INSTANCE.getCountries(context).getFirst();
            country = (first == null || (splitByPrefix = first.splitByPrefix()) == null) ? null : (Country) CollectionsKt.first((List) splitByPrefix);
            if (country == null) {
                return;
            }
        }
        int m11292constructorimpl = Illustration.Drawable.m11292constructorimpl(getReadableAddress.getFlag(country, context));
        List<String> phonePrefixes = country.getPhonePrefixes();
        if (phonePrefixes == null || (str = (String) CollectionsKt.getOrNull(phonePrefixes, 0)) == null) {
            str = "";
        }
        function2.invoke(Illustration.Drawable.m11291boximpl(m11292constructorimpl), str);
    }

    public static final void InputPhoneContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1982435184);
        ComposerKt.sourceInformation(startRestartGroup, "C(InputPhoneContent)181@6664L2,176@6475L197:InputPhone.kt#b118cj");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1982435184, i, -1, "com.moneyfarm.ui.compose.InputPhoneContent (InputPhone.kt:175)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1845259598, "CC(remember):InputPhone.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ui.compose.InputPhoneKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InputPhoneContent$lambda$27$lambda$26;
                        InputPhoneContent$lambda$27$lambda$26 = InputPhoneKt.InputPhoneContent$lambda$27$lambda$26((PhoneData) obj);
                        return InputPhoneContent$lambda$27$lambda$26;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            InputPhone("+39", "3481234567", (Function1) rememberedValue, m1221padding3ABfNKs, "", startRestartGroup, 25014, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.InputPhoneKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InputPhoneContent$lambda$28;
                    InputPhoneContent$lambda$28 = InputPhoneKt.InputPhoneContent$lambda$28(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InputPhoneContent$lambda$28;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputPhoneContent$lambda$27$lambda$26(PhoneData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void InputPhonePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1962390145);
        ComposerKt.sourceInformation(startRestartGroup, "C(InputPhonePreview)189@6819L82:InputPhone.kt#b118cj");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1962390145, i, -1, "com.moneyfarm.ui.compose.InputPhonePreview (InputPhone.kt:188)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InputPhoneKt.INSTANCE.getLambda$1986005635$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.InputPhoneKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InputPhonePreview$lambda$29;
                    InputPhonePreview$lambda$29 = InputPhoneKt.InputPhonePreview$lambda$29(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InputPhonePreview$lambda$29;
                }
            });
        }
    }
}
