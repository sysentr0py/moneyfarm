package com.moneyfarm.ds.composables;

import android.content.Context;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.delegators.Route;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;

/* compiled from: MarkdownView.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MarkdownViewKt$FakeKoinModule$1 implements Function1<Module, Unit> {
    public static final MarkdownViewKt$FakeKoinModule$1 INSTANCE = new MarkdownViewKt$FakeKoinModule$1();

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Module module) {
        invoke2(module);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        AnonymousClass1 anonymousClass1 = new Function2<Scope, ParametersHolder, AppRouter>() { // from class: com.moneyfarm.ds.composables.MarkdownViewKt$FakeKoinModule$1.1
            @Override // kotlin.jvm.functions.Function2
            public final AppRouter invoke(Scope single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AppRouter() { // from class: com.moneyfarm.ds.composables.MarkdownViewKt.FakeKoinModule.1.1.1
                    @Override // com.moneyfarm.ds.delegators.AppRouter
                    public boolean canHandleDeepLink(String url, boolean fromExternalIntent) {
                        return false;
                    }

                    @Override // com.moneyfarm.ds.delegators.AppRouter
                    public boolean handleUri(FragmentActivity context, Uri uri, boolean fallbackOnExternalBrowser, boolean fromExternalIntent) {
                        return false;
                    }

                    @Override // com.moneyfarm.ds.delegators.AppRouter
                    public void navigateTo(Context context, Route routeTo, boolean fromExternalIntent) {
                        Intrinsics.checkNotNullParameter(routeTo, "routeTo");
                    }
                };
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AppRouter.class), null, anonymousClass1, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
    }
}
