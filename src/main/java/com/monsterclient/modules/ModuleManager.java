
package com.monsterclient.modules;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {

    private final List<Module> modules =
            new ArrayList<Module>();

    public void register(Module module) {
        if (module == null || getModule(module.getName()) != null) {
            return;
        }

        modules.add(module);
    }

    public void unregister(String name) {
        Module module = getModule(name);

        if (module == null) {
            return;
        }

        module.setEnabled(false);
        modules.remove(module);
    }

    public Module getModule(String name) {
        if (name == null) {
            return null;
        }

        for (Module module : modules) {
            if (module.getName().equalsIgnoreCase(name)) {
                return module;
            }
        }

        return null;
    }

    public List<Module> getModules() {
        return Collections.unmodifiableList(modules);
    }

    public List<Module> getModulesByCategory(
            Module.Category category
    ) {
        List<Module> result =
                new ArrayList<Module>();

        for (Module module : modules) {
            if (module.getCategory() == category) {
                result.add(module);
            }
        }

        return result;
    }

    public void setAllEnabled(boolean enabled) {
        for (Module module : modules) {
            module.setEnabled(enabled);
        }
    }

    public void onUpdate() {
        for (Module module : modules) {
            if (module.isEnabled()) {
                module.onUpdate();
            }
        }
    }

    public void enableAll() {
        setAllEnabled(true);
    }

    public void disableAll() {
        setAllEnabled(false);
    }
}
