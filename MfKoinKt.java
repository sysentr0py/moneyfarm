package com.moneyfarm;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.di.ApiModuleKt;
import com.moneyfarm.core.di.CommonModuleKt;
import com.moneyfarm.core.di.InteractorModuleKt;
import com.moneyfarm.core.di.MapperModuleKt;
import com.moneyfarm.core.di.StateHolderModuleKt;
import com.moneyfarm.core.di.ViewModelModuleKt;
import com.moneyfarm.core.di.WizardComponentsModuleKt;
import com.moneyfarm.core.di.WizardVMComponentsModuleKt;
import com.moneyfarm.data.KoinDataModulesKt;
import com.moneyfarm.domain.KoinDomainModulesKt;
import com.moneyfarm.tools.DevelopmentToolsKt;
import com.moneyfarm.tools.Flavor;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.koin.android.ext.koin.KoinExtKt;
import org.koin.core.KoinApplication;
import org.koin.core.context.DefaultContextExtKt;
import org.koin.core.module.Module;

/* compiled from: MfKoin.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"initKoin", "", "Lcom/moneyfarm/MfApplication;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public final class MfKoinKt {
    public static final void initKoin(final MfApplication mfApplication) {
        Intrinsics.checkNotNullParameter(mfApplication, "<this>");
        DefaultContextExtKt.startKoin((Function1<? super KoinApplication, Unit>) new Function1() { // from class: com.moneyfarm.MfKoinKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit initKoin$lambda$0;
                initKoin$lambda$0 = MfKoinKt.initKoin$lambda$0(MfApplication.this, (KoinApplication) obj);
                return initKoin$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initKoin$lambda$0(MfApplication mfApplication, KoinApplication startKoin) {
        Intrinsics.checkNotNullParameter(startKoin, "$this$startKoin");
        KoinExtKt.androidContext(startKoin, mfApplication);
        startKoin.modules(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new Module[]{CommonModuleKt.commonModule(mfApplication), MapperModuleKt.mapperModule(), ViewModelModuleKt.viewModelModule(), ApiModuleKt.apiModule(), WizardComponentsModuleKt.wizardComponentsModule(), WizardVMComponentsModuleKt.wizardVMComponentsModule(), InteractorModuleKt.interactorModule(), StateHolderModuleKt.stateHolderModule()}), (Iterable) KoinDataModulesKt.getDataModules()), (Iterable) KoinDomainModulesKt.getKoinDomainModules()));
        startKoin.allowOverride(DevelopmentToolsKt.isFlavor(Flavor.Staging));
        return Unit.INSTANCE;
    }
}
