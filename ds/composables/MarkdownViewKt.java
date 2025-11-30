package com.moneyfarm.ds.composables;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectionModeKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.ds.utils.ViewExtensionsKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.KoinApplication;
import org.koin.core.context.DefaultContextExtKt;
import org.koin.core.module.Module;
import org.koin.dsl.ModuleDSLKt;

/* compiled from: MarkdownView.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ar\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052'\b\u0002\u0010\u0006\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00072\b\b\u0003\u0010\f\u001a\u00020\r2\b\b\u0003\u0010\u000e\u001a\u00020\r2\b\b\u0003\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0019\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0019\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0019\"\u0015\u0010\u0014\u001a\u00020\u00158Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"MarkdownView", "", "markdown", "", "modifier", "Landroidx/compose/ui/Modifier;", "customLinkHandler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "", "textStyle", "", "textColor", "footerNoteTextColor", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "MarkdownView-G_u8Q3M", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;IIIILandroidx/compose/runtime/Composer;II)V", "FakeKoinModule", "Lorg/koin/core/module/Module;", "getFakeKoinModule", "()Lorg/koin/core/module/Module;", "MarkdownViewPreview", "(Landroidx/compose/runtime/Composer;I)V", "MarkdownViewPreview_Centered", "MarkdownViewPreview_End", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MarkdownViewKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownViewPreview$lambda$8(int i, Composer composer, int i2) {
        MarkdownViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownViewPreview_Centered$lambda$9(int i, Composer composer, int i2) {
        MarkdownViewPreview_Centered(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownViewPreview_End$lambda$10(int i, Composer composer, int i2) {
        MarkdownViewPreview_End(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownView_G_u8Q3M$lambda$7(String str, Modifier modifier, Function1 function1, int i, int i2, int i3, int i4, int i5, int i6, Composer composer, int i7) {
        m12080MarkdownViewG_u8Q3M(str, modifier, function1, i, i2, i3, i4, composer, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: MarkdownView-G_u8Q3M, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12080MarkdownViewG_u8Q3M(final String markdown, Modifier modifier, Function1<? super String, Boolean> function1, int i, int i2, int i3, int i4, Composer composer, final int i5, final int i6) {
        int i7;
        Modifier modifier2;
        int i8;
        Function1<? super String, Boolean> function12;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        final Modifier modifier3;
        final int i16;
        final int i17;
        final int i18;
        final int i19;
        final Function1<? super String, Boolean> function13;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier4;
        Function1<? super String, Boolean> function14;
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Composer startRestartGroup = composer.startRestartGroup(1487825444);
        ComposerKt.sourceInformation(startRestartGroup, "C(MarkdownView)N(markdown,modifier,customLinkHandler,textStyle,textColor,footerNoteTextColor,textAlign:c#ui.text.style.TextAlign)48@2021L7,56@2159L20,59@2257L533,55@2128L668:MarkdownView.kt#o4hur0");
        if ((i5 & 6) == 0) {
            i7 = (startRestartGroup.changed(markdown) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        int i20 = i6 & 2;
        if (i20 != 0) {
            i7 |= 48;
        } else if ((i5 & 48) == 0) {
            modifier2 = modifier;
            i7 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i8 = i6 & 4;
            if (i8 == 0) {
                i7 |= 384;
            } else if ((i5 & 384) == 0) {
                function12 = function1;
                i7 |= startRestartGroup.changedInstance(function12) ? 256 : 128;
                i9 = i6 & 8;
                if (i9 != 0) {
                    i7 |= 3072;
                } else if ((i5 & 3072) == 0) {
                    i10 = i;
                    i7 |= startRestartGroup.changed(i10) ? 2048 : 1024;
                    i11 = i6 & 16;
                    if (i11 == 0) {
                        i7 |= 24576;
                    } else if ((i5 & 24576) == 0) {
                        i12 = i2;
                        i7 |= startRestartGroup.changed(i12) ? 16384 : 8192;
                        i13 = i6 & 32;
                        if (i13 != 0) {
                            i7 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            i14 = i3;
                        } else {
                            i14 = i3;
                            if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i7 |= startRestartGroup.changed(i14) ? 131072 : 65536;
                            }
                        }
                        if ((i5 & 1572864) == 0) {
                            i15 = i4;
                            i7 |= ((i6 & 64) == 0 && startRestartGroup.changed(i15)) ? 1048576 : 524288;
                        } else {
                            i15 = i4;
                        }
                        if (startRestartGroup.shouldExecute((i7 & 599187) != 599186, i7 & 1)) {
                            startRestartGroup.startDefaults();
                            if ((i5 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                                startRestartGroup.skipToGroupEnd();
                                if ((i6 & 64) != 0) {
                                    i7 &= -3670017;
                                }
                                modifier4 = modifier2;
                            } else {
                                Modifier.Companion companion = i20 != 0 ? Modifier.INSTANCE : modifier2;
                                if (i8 != 0) {
                                    function12 = null;
                                }
                                if (i9 != 0) {
                                    i10 = MarkdownView.INSTANCE.getDefaultTextStyle();
                                }
                                if (i11 != 0) {
                                    i12 = MarkdownView.INSTANCE.getDefaultTextColor();
                                }
                                if (i13 != 0) {
                                    i14 = MarkdownView.INSTANCE.getDefaultFooterNoteTextColor();
                                }
                                if ((i6 & 64) != 0) {
                                    i15 = TextAlign.INSTANCE.m8709getStarte0LSkKk();
                                    i7 &= -3670017;
                                }
                                modifier4 = companion;
                            }
                            startRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1487825444, i7, -1, "com.moneyfarm.ds.composables.MarkdownView (MarkdownView.kt:47)");
                            }
                            ProvidableCompositionLocal<Boolean> localInspectionMode = InspectionModeKt.getLocalInspectionMode();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object consume = startRestartGroup.consume(localInspectionMode);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            if (!((Boolean) consume).booleanValue()) {
                                startRestartGroup.startReplaceGroup(-256273762);
                            } else {
                                startRestartGroup.startReplaceGroup(-423843808);
                                ComposerKt.sourceInformation(startRestartGroup, "50@2069L47");
                                DefaultContextExtKt.stopKoin();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -423842605, "CC(remember):MarkdownView.kt#9igjgp");
                                Object rememberedValue = startRestartGroup.rememberedValue();
                                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.MarkdownViewKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            Unit MarkdownView_G_u8Q3M$lambda$1$lambda$0;
                                            MarkdownView_G_u8Q3M$lambda$1$lambda$0 = MarkdownViewKt.MarkdownView_G_u8Q3M$lambda$1$lambda$0((KoinApplication) obj);
                                            return MarkdownView_G_u8Q3M$lambda$1$lambda$0;
                                        }
                                    };
                                    startRestartGroup.updateRememberedValue(rememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                DefaultContextExtKt.startKoin((Function1<? super KoinApplication, Unit>) rememberedValue);
                            }
                            startRestartGroup.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -423839752, "CC(remember):MarkdownView.kt#9igjgp");
                            Object rememberedValue2 = startRestartGroup.rememberedValue();
                            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.MarkdownViewKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        MarkdownView MarkdownView_G_u8Q3M$lambda$3$lambda$2;
                                        MarkdownView_G_u8Q3M$lambda$3$lambda$2 = MarkdownViewKt.MarkdownView_G_u8Q3M$lambda$3$lambda$2((Context) obj);
                                        return MarkdownView_G_u8Q3M$lambda$3$lambda$2;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue2);
                            }
                            Function1 function15 = (Function1) rememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            final int i21 = i14;
                            Function1<View, Unit> noOpUpdate = AndroidView_androidKt.getNoOpUpdate();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -423836103, "CC(remember):MarkdownView.kt#9igjgp");
                            boolean z = ((57344 & i7) == 16384) | ((458752 & i7) == 131072) | ((i7 & 7168) == 2048) | ((i7 & 14) == 4) | ((i7 & 896) == 256) | ((((3670016 & i7) ^ 1572864) > 1048576 && startRestartGroup.changed(i15)) || (i7 & 1572864) == 1048576);
                            Object rememberedValue3 = startRestartGroup.rememberedValue();
                            if (z || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                final int i22 = i15;
                                final int i23 = i12;
                                final Function1<? super String, Boolean> function16 = function12;
                                final int i24 = i10;
                                rememberedValue3 = new Function1() { // from class: com.moneyfarm.ds.composables.MarkdownViewKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit MarkdownView_G_u8Q3M$lambda$6$lambda$5;
                                        MarkdownView_G_u8Q3M$lambda$6$lambda$5 = MarkdownViewKt.MarkdownView_G_u8Q3M$lambda$6$lambda$5(i23, i21, i24, markdown, function16, i22, (MarkdownView) obj);
                                        return MarkdownView_G_u8Q3M$lambda$6$lambda$5;
                                    }
                                };
                                i18 = i24;
                                function14 = function16;
                                startRestartGroup.updateRememberedValue(rememberedValue3);
                            } else {
                                function14 = function12;
                                i18 = i10;
                            }
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            AndroidView_androidKt.AndroidView(function15, modifier4, noOpUpdate, null, (Function1) rememberedValue3, startRestartGroup, (i7 & b.p) | 6, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            i17 = i21;
                            i16 = i12;
                            modifier3 = modifier4;
                            i19 = i15;
                            function13 = function14;
                        } else {
                            startRestartGroup.skipToGroupEnd();
                            modifier3 = modifier2;
                            i16 = i12;
                            i17 = i14;
                            i18 = i10;
                            i19 = i15;
                            function13 = function12;
                        }
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MarkdownViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit MarkdownView_G_u8Q3M$lambda$7;
                                    MarkdownView_G_u8Q3M$lambda$7 = MarkdownViewKt.MarkdownView_G_u8Q3M$lambda$7(markdown, modifier3, function13, i18, i16, i17, i19, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                                    return MarkdownView_G_u8Q3M$lambda$7;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 = i2;
                    i13 = i6 & 32;
                    if (i13 != 0) {
                    }
                    if ((i5 & 1572864) == 0) {
                    }
                    if (startRestartGroup.shouldExecute((i7 & 599187) != 599186, i7 & 1)) {
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                i10 = i;
                i11 = i6 & 16;
                if (i11 == 0) {
                }
                i12 = i2;
                i13 = i6 & 32;
                if (i13 != 0) {
                }
                if ((i5 & 1572864) == 0) {
                }
                if (startRestartGroup.shouldExecute((i7 & 599187) != 599186, i7 & 1)) {
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            function12 = function1;
            i9 = i6 & 8;
            if (i9 != 0) {
            }
            i10 = i;
            i11 = i6 & 16;
            if (i11 == 0) {
            }
            i12 = i2;
            i13 = i6 & 32;
            if (i13 != 0) {
            }
            if ((i5 & 1572864) == 0) {
            }
            if (startRestartGroup.shouldExecute((i7 & 599187) != 599186, i7 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        function12 = function1;
        i9 = i6 & 8;
        if (i9 != 0) {
        }
        i10 = i;
        i11 = i6 & 16;
        if (i11 == 0) {
        }
        i12 = i2;
        i13 = i6 & 32;
        if (i13 != 0) {
        }
        if ((i5 & 1572864) == 0) {
        }
        if (startRestartGroup.shouldExecute((i7 & 599187) != 599186, i7 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final MarkdownView MarkdownView_G_u8Q3M$lambda$3$lambda$2(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MarkdownView(it, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownView_G_u8Q3M$lambda$6$lambda$5(int i, int i2, int i3, String str, Function1 function1, final int i4, MarkdownView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setTextColorRes(Integer.valueOf(i), Integer.valueOf(i2));
        it.setTextStyle(Integer.valueOf(i3));
        MarkdownView.setText$default(it, str, null, function1, 2, null);
        ViewExtensionsKt.applyToTextViewsInTree(it, new Function1() { // from class: com.moneyfarm.ds.composables.MarkdownViewKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit MarkdownView_G_u8Q3M$lambda$6$lambda$5$lambda$4;
                MarkdownView_G_u8Q3M$lambda$6$lambda$5$lambda$4 = MarkdownViewKt.MarkdownView_G_u8Q3M$lambda$6$lambda$5$lambda$4(i4, (TextView) obj);
                return MarkdownView_G_u8Q3M$lambda$6$lambda$5$lambda$4;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownView_G_u8Q3M$lambda$6$lambda$5$lambda$4(int i, TextView textView) {
        int i2;
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (TextAlign.m8700equalsimpl0(i, TextAlign.INSTANCE.m8705getEnde0LSkKk())) {
            i2 = GravityCompat.END;
        } else if (TextAlign.m8700equalsimpl0(i, TextAlign.INSTANCE.m8707getLefte0LSkKk())) {
            i2 = 3;
        } else if (TextAlign.m8700equalsimpl0(i, TextAlign.INSTANCE.m8708getRighte0LSkKk())) {
            i2 = 5;
        } else {
            i2 = TextAlign.m8700equalsimpl0(i, TextAlign.INSTANCE.m8704getCentere0LSkKk()) ? 17 : GravityCompat.START;
        }
        textView.setGravity(i2);
        return Unit.INSTANCE;
    }

    private static final Module getFakeKoinModule() {
        return ModuleDSLKt.module$default(false, MarkdownViewKt$FakeKoinModule$1.INSTANCE, 1, null);
    }

    public static final void MarkdownViewPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1301036944);
        ComposerKt.sourceInformation(startRestartGroup, "C(MarkdownViewPreview)91@3375L277:MarkdownView.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1301036944, i, -1, "com.moneyfarm.ds.composables.MarkdownViewPreview (MarkdownView.kt:91)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$MarkdownViewKt.INSTANCE.m11646getLambda$924272492$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MarkdownViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MarkdownViewPreview$lambda$8;
                    MarkdownViewPreview$lambda$8 = MarkdownViewKt.MarkdownViewPreview$lambda$8(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MarkdownViewPreview$lambda$8;
                }
            });
        }
    }

    public static final void MarkdownViewPreview_Centered(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1134510089);
        ComposerKt.sourceInformation(startRestartGroup, "C(MarkdownViewPreview_Centered)104@3721L309:MarkdownView.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1134510089, i, -1, "com.moneyfarm.ds.composables.MarkdownViewPreview_Centered (MarkdownView.kt:104)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$MarkdownViewKt.INSTANCE.m11645getLambda$803067021$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MarkdownViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MarkdownViewPreview_Centered$lambda$9;
                    MarkdownViewPreview_Centered$lambda$9 = MarkdownViewKt.MarkdownViewPreview_Centered$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MarkdownViewPreview_Centered$lambda$9;
                }
            });
        }
    }

    public static final void MarkdownViewPreview_End(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1779124876);
        ComposerKt.sourceInformation(startRestartGroup, "C(MarkdownViewPreview_End)118@4094L306:MarkdownView.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1779124876, i, -1, "com.moneyfarm.ds.composables.MarkdownViewPreview_End (MarkdownView.kt:118)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$MarkdownViewKt.INSTANCE.m11644getLambda$2135187056$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MarkdownViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MarkdownViewPreview_End$lambda$10;
                    MarkdownViewPreview_End$lambda$10 = MarkdownViewKt.MarkdownViewPreview_End$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MarkdownViewPreview_End$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownView_G_u8Q3M$lambda$1$lambda$0(KoinApplication startKoin) {
        Intrinsics.checkNotNullParameter(startKoin, "$this$startKoin");
        startKoin.modules(ModuleDSLKt.module$default(false, MarkdownViewKt$FakeKoinModule$1.INSTANCE, 1, null));
        return Unit.INSTANCE;
    }
}
